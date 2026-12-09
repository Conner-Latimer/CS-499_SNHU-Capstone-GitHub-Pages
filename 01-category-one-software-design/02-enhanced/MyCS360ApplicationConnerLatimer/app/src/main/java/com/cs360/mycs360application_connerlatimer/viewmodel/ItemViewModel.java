package com.cs360.mycs360application_connerlatimer.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cs360.mycs360application_connerlatimer.data.ItemRepository;
import java.util.ArrayList;

/**
 * ViewModel responsible for managing UI related inventory data in a life-cycle
 * Also acts as a decoupled intermediary between the UI Activity/Fragment and the ItemRepository
 */
public class ItemViewModel extends AndroidViewModel {
    // Repository instance that handles underlying SQLite database operations
    private final ItemRepository repository;

    // Encapsulate mutable state streams behind public read-only LiveData accessors
    private final MutableLiveData<ArrayList<String[]>> _inventoryList = new MutableLiveData<>(new ArrayList<>());
    public final LiveData<ArrayList<String[]>> inventoryList = _inventoryList;

    // Broadcasts one-time status or error messages to be displayed as Toast notifications in the UI
    private final MutableLiveData<String> _toastNotification = new MutableLiveData<>();
    public final LiveData<String> toastNotification = _toastNotification;

    // Emits the item name when stock hits zero, signaling the UI to send an out-of-stock SMS alert
    private final MutableLiveData<String> _smsAlertTrigger = new MutableLiveData<>();
    public final LiveData<String> smsAlertTrigger = _smsAlertTrigger;

    // Constructor initializes the AndroidViewModel with the Application contex and instantiates the ItemRepository.
    public ItemViewModel(@NonNull Application application) {
        super(application);
        this.repository = new ItemRepository(application);
    }

    // Retrieves all inventory records belonging to the specified user from the repository and updates the observable inventoryList LiveData.
    public void loadUserInventory(String username) {
        _inventoryList.setValue(repository.fetchAllItems(username));
    }

    // Validates user input before inserting a new inventory item into the database Emits descriptive error messages via toastNotification if any validation rule fails.
    public void addNewItem(String username, String name, String date, String qtyStr) {
        String cleanName = name.trim();

        // Defensive Validation Rule 1: Blank Field Inspection
        if (cleanName.isEmpty()) {
            _toastNotification.setValue("Error: Inventory item name cannot be blank.");
            return;
        }

        // Defensive Validation Rule 2: Length Guard Boundary Check
        if (cleanName.length() > 50) {
            _toastNotification.setValue("Error: Item name exceeds maximum limit of 50 characters.");
            return;
        }

        // Defensive Validation Rule 3: Format Type Exception Guard Checking
        try {
            int quantity = Integer.parseInt(qtyStr);
            if (quantity < 0) {
                _toastNotification.setValue("Error: Stock volume levels cannot be negative.");
                return;
            }
            if (quantity > 99999) {
                _toastNotification.setValue("Error: Quantity exceeds warehouse container capacity limits.");
                return;
            }

            if (repository.insertItem(username, cleanName, date, String.valueOf(quantity))) {
                _toastNotification.setValue("Item successfully saved.");
                loadUserInventory(username);
            } else {
                _toastNotification.setValue("Database transaction execution error.");
            }
        } catch (NumberFormatException e) {
            _toastNotification.setValue("Error: Quantity must be configured as a valid, non-decimal integer.");
        }
    }

    // Increases an existing item's stock quantity by 1 and refreshes the inventory list.
    public void incrementItem(String username, String name, String currentQtyStr) {
        int newQty = Integer.parseInt(currentQtyStr) + 1;
        if (repository.updateItemQty(username, name, newQty)) {
            loadUserInventory(username);
        }
    }

    // Decreases an existing item's stock quantity by 1 (down to a minimum of 0).
    // Triggers an SMS alert event if the quantity reaches zero.
    public void decrementItem(String username, String name, String currentQtyStr) {
        int currentQty = Integer.parseInt(currentQtyStr);
        if (currentQty > 0) {
            int newQty = currentQty - 1;
            if (repository.updateItemQty(username, name, newQty)) {
                if (newQty == 0) {
                    _smsAlertTrigger.setValue(name); // Fire localized automated event broadcast
                }
                loadUserInventory(username);
            }
        }
    }

    // Permanently removes an item from the user's inventory in the database and refreshes the UI list upon success.
    public void deleteItem(String username, String name) {
        if (repository.removeItem(username, name)) {
            _toastNotification.setValue("Item purged from records.");
            loadUserInventory(username);
        }
    }
}
