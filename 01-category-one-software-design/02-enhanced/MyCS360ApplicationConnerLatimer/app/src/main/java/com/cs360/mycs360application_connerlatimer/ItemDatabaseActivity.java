package com.cs360.mycs360application_connerlatimer;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.cs360.mycs360application_connerlatimer.viewmodel.ItemViewModel;
// Main screen for viewing, adding, and managing a users inventory items
public class ItemDatabaseActivity extends AppCompatActivity {
    private EditText editItemName, editDate, editQuantity;
    private ItemViewModel itemViewModel;
    private ListView itemList;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_database);
        // Retrieves logged-in username passed from the login screen
        currentUsername = getIntent().getStringExtra("LOGGED_IN_USER");
        // Bind UI input fields, buttons, and list view
        editItemName = findViewById(R.id.edit_text_item);
        editDate = findViewById(R.id.edit_text_date);
        editQuantity = findViewById(R.id.edit_text_quantity);
        Button btnAdd = findViewById(R.id.button_add);
        Button btnSettings = findViewById(R.id.button_settings);
        itemList = findViewById(R.id.item_list);

        // Instantiate lifecycle-aware architecture provider
        itemViewModel = new ViewModelProvider(this).get(ItemViewModel.class);

        // Register reactive LiveData observers to handle UI refreshes automatically
        itemViewModel.inventoryList.observe(this, items -> {
            ItemAdapter adapter = new ItemAdapter(this, items, itemViewModel, currentUsername);
            itemList.setAdapter(adapter);
        });
        // Display status and validation messages as Toast popups
        itemViewModel.toastNotification.observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        );
        // Triggers SMS alert when an items quantity reaches zero
        itemViewModel.smsAlertTrigger.observe(this, this::dispatchLowStockSms);

        // Execute initialization data payload fetch
        itemViewModel.loadUserInventory(currentUsername);

        // Submit new item details to ViewModel and clear form inputs
        btnAdd.setOnClickListener(v -> {
            itemViewModel.addNewItem(
                    currentUsername,
                    editItemName.getText().toString(),
                    editDate.getText().toString(),
                    editQuantity.getText().toString()
            );
            editItemName.setText("");
            editDate.setText("");
            editQuantity.setText("");
        });

        // Navigate to the SMS alert settings screen
        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsSms.class))
        );
    }

    // Checks user preferences and sends an SMS alert if notifications are enabled
    private void dispatchLowStockSms(String itemName) {
        SharedPreferences prefs = getSharedPreferences("AppSettings", Context.MODE_PRIVATE);
        if (prefs.getBoolean("sms_enabled", false)) {
            String phoneNumber = prefs.getString("alert_phone", "");
            if (!phoneNumber.isEmpty()) {
                try {
                    SmsManager smsManager = getSystemService(SmsManager.class);
                    smsManager.sendTextMessage(phoneNumber, null, "Alert: " + itemName + " is now out of stock!", null, null);
                } catch (Exception e) {
                    Toast.makeText(this, "SMS Transmit Defect: Check hardware deployment rights.", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
