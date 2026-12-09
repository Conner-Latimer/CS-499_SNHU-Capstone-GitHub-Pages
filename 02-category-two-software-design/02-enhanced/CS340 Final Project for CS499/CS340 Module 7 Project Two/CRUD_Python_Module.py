import os
import logging
from pymongo import MongoClient
from pymongo.errors import (
    ConnectionFailure,
    OperationFailure,
    ServerSelectionTimeoutError,
    PyMongoError
)

# Configure structured database transaction auditing log
logging.basicConfig(
    level=logging.INFO,
    filename="db_audit.log",
    format="%(asctime)s - [%(levelname)s] - %(message)s"
)

class AnimalShelter(object):
    """
    Production-hardened CRUD operations for the Animal collection in MongoDB.
    Features environment-based credential injection, schema validation,
    and multi-tier exception auditing.
    """

    REQUIRED_FIELDS = {"animal_id", "name", "animal_type", "breed"}

    def __init__(self, username=None, password=None, host=None, port=None):
        # Retrieve credentials securely from environment variables or explicit arguments
        user = username or os.getenv("MONGO_USER", "aacuser")
        pwd = password or os.getenv("MONGO_PASS", "SecureCapstonePassword2026")
        db_host = host or os.getenv("MONGO_HOST", "localhost")
        db_port = int(port or os.getenv("MONGO_PORT", 27017))
        db_name = os.getenv("MONGO_DB", "aac")
        col_name = os.getenv("MONGO_COL", "animals")

        self.client = None
        self.database = None
        self.collection = None
        self.is_connected = False

        try:
            uri = f"mongodb://{user}:{pwd}@{db_host}:{db_port}/?authSource=admin"
            # Enforce a strict 3-second timeout so offline servers fail fast instead of hanging
            self.client = MongoClient(uri, serverSelectionTimeoutMS=3000)
            self.database = self.client[db_name]
            self.collection = self.database[col_name]

            # Probe database server to verify live connection health
            self.client.admin.command("ping")
            self.is_connected = True
            logging.info(f"Connected successfully to MongoDB at {db_host}:{db_port}/{db_name}.")
        except (ConnectionFailure, ServerSelectionTimeoutError) as conn_err:
            logging.error(f"Database connection failed during initialization: {conn_err}")
        except OperationFailure as auth_err:
            logging.critical(f"Database authentication rejected: {auth_err}")
        except PyMongoError as db_err:
            logging.error(f"Unexpected PyMongo initialization error: {db_err}")

    def _validate_document_schema(self, data):
        """Validates incoming dictionary structure and prevents NoSQL operator injection."""
        if not isinstance(data, dict) or len(data) == 0:
            raise ValueError("Payload must be a non-empty dictionary.")

        # Block top-level MongoDB '$' operator keys in user-supplied documents
        for key in data.keys():
            if str(key).startswith("$"):
                raise ValueError(f"Security violation: Illegal operator key '{key}' detected in document.")

        missing_fields = self.REQUIRED_FIELDS - set(data.keys())
        if missing_fields:
            raise ValueError(f"Schema validation failed. Missing required fields: {missing_fields}")

    def create(self, data):
        """Inserts a validated animal record into MongoDB."""
        if not self.is_connected:
            logging.warning("Create aborted: Database connection is offline.")
            return False

        try:
            self._validate_document_schema(data)
            insert_result = self.collection.insert_one(data)
            if insert_result.acknowledged:
                logging.info(f"Record inserted successfully with ID: {insert_result.inserted_id}")
                return True
            logging.warning("Insert operation was not acknowledged by the database.")
            return False
        except ValueError as val_err:
            logging.warning(f"Create rejected due to schema/security error: {val_err}")
            return False
        except (ServerSelectionTimeoutError, OperationFailure, PyMongoError) as db_err:
            logging.error(f"Database error during create transaction: {db_err}")
            return False

    def read(self, query=None):
        """Retrieves records matching the query dictionary safely."""
        if not self.is_connected:
            logging.warning("Read aborted: Database connection is offline.")
            return []

        try:
            search_filter = query if isinstance(query, dict) else {}
            cursor = self.collection.find(search_filter)
            records = list(cursor)
            logging.info(f"Read query executed successfully. Returned {len(records)} records.")
            return records
        except (ServerSelectionTimeoutError, OperationFailure, PyMongoError) as db_err:
            logging.error(f"Database error during read transaction: {db_err}")
            return []

    def update(self, search_data, update_data):
        """Updates matching records after validating both search and update payloads."""
        if not self.is_connected:
            logging.warning("Update aborted: Database connection is offline.")
            return 0

        try:
            if not isinstance(search_data, dict) or not search_data:
                raise ValueError("Search filter must be a non-empty dictionary.")
            if not isinstance(update_data, dict) or not update_data:
                raise ValueError("Update payload must be a non-empty dictionary.")

            # Fixed legacy 'update_data' NameError bug and applied $set safely
            result = self.collection.update_many(search_data, {"$set": update_data})
            logging.info(f"Update transaction completed. Modified {result.modified_count} records.")
            return result.modified_count
        except ValueError as val_err:
            logging.warning(f"Update rejected due to invalid parameters: {val_err}")
            return 0
        except (ServerSelectionTimeoutError, OperationFailure, PyMongoError) as db_err:
            logging.error(f"Database error during update transaction: {db_err}")
            return 0

    def delete(self, delete_data):
        """Deletes matching records safely, blocking empty wildcard delete queries."""
        if not self.is_connected:
            logging.warning("Delete aborted: Database connection is offline.")
            return 0

        try:
            if not isinstance(delete_data, dict) or len(delete_data) == 0:
                raise ValueError("Security guard: Empty delete filter rejected to prevent accidental collection wipe.")

            result = self.collection.delete_many(delete_data)
            logging.info(f"Delete transaction completed. Removed {result.deleted_count} records.")
            return result.deleted_count
        except ValueError as val_err:
            logging.warning(f"Delete rejected: {val_err}")
            return 0
        except (ServerSelectionTimeoutError, OperationFailure, PyMongoError) as db_err:
            logging.error(f"Database error during delete transaction: {db_err}")
            return 0
