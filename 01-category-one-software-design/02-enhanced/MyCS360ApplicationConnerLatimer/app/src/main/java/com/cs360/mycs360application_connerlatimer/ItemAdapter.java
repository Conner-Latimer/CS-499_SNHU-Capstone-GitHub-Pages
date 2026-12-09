package com.cs360.mycs360application_connerlatimer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cs360.mycs360application_connerlatimer.viewmodel.ItemViewModel;
import java.util.ArrayList;

public class ItemAdapter extends ArrayAdapter<String[]> {
    private final Context context;
    private final ArrayList<String[]> items;
    private final ItemViewModel itemViewModel;
    private final String username;

    public ItemAdapter(Context context, ArrayList<String[]> items, ItemViewModel viewModel, String username) {
        super(context, R.layout.list_item, items);
        this.context = context;
        this.items = items;
        this.itemViewModel = viewModel;
        this.username = username;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }

        String[] currentItem = items.get(position);
        String name = currentItem[0];
        String date = currentItem[1];
        String qty = currentItem[2];

        TextView nameTxt = convertView.findViewById(R.id.text_name);
        TextView dateTxt = convertView.findViewById(R.id.text_date);
        TextView qtyTxt = convertView.findViewById(R.id.text_qty);
        Button btnPlus = convertView.findViewById(R.id.btn_plus);
        Button btnMinus = convertView.findViewById(R.id.btn_minus);
        Button btnDelete = convertView.findViewById(R.id.btn_delete_item);

        nameTxt.setText(name);
        dateTxt.setText(date);
        qtyTxt.setText(qty);

        // Route clicks cleanly through state ViewModels, completely removing context down-casting hacks
        btnPlus.setOnClickListener(v -> itemViewModel.incrementItem(username, name, qty));
        btnMinus.setOnClickListener(v -> itemViewModel.decrementItem(username, name, qty));
        btnDelete.setOnClickListener(v -> itemViewModel.deleteItem(username, name));

        return convertView;
    }
}
