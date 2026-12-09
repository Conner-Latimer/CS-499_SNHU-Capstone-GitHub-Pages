package com.cs360.mycs360application_connerlatimer.data;

import android.content.Context;
import android.database.Cursor;
import com.cs360.mycs360application_connerlatimer.DatabaseHelper;
import java.util.ArrayList;

public class ItemRepository {
    private final DatabaseHelper dbHelper;

    public ItemRepository(Context context) {
        // this should enforce application context scope to prevent memory leaks
        this.dbHelper = new DatabaseHelper(context.getApplicationContext());
    }

    // insert data into database
    public boolean insertItem(String username, String name, String date, String qty) {
        return dbHelper.insertData(username, name, date, qty);
    }

    // calls items from database to populate item listview
    public ArrayList<String[]> fetchAllItems(String username) {
        ArrayList<String[]> itemList = new ArrayList<>();
        Cursor cursor = dbHelper.getAllData(username);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                // Safely extract schema attributes: Name (Col 2), Date (Col 3), Quantity (Col 4)
                itemList.add(new String[]{cursor.getString(2), cursor.getString(3), cursor.getString(4)});
            }
            cursor.close();
        }
        return itemList;
    }

    // updates items information for the quantity of the item being incremented or decremented
    public boolean updateItemQty(String username, String name, int newQty) {
        return dbHelper.updateQuantity(username, name, String.valueOf(newQty));
    }

    // removes item form listview and database when the 'X' button is pressed
    public boolean removeItem(String username, String name) {
        return dbHelper.deleteData(username, name) > 0;
    }
}
