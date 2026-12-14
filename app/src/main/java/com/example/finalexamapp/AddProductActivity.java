package com.example.finalexamapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.List;

public class AddProductActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        dbHelper = new DatabaseHelper(this);

        EditText etName = findViewById(R.id.etProductName);
        EditText etType = findViewById(R.id.etProductType);
        EditText etQty = findViewById(R.id.etQuantity);
        EditText etPrice = findViewById(R.id.etNormalPrice);
        EditText etDiscount = findViewById(R.id.etDiscountPercent);
        EditText etDate = findViewById(R.id.etDiscountDate);
        Spinner spImage = findViewById(R.id.spProductImage);
        Button btnSave = findViewById(R.id.btnSaveProduct);

        List<String> labels = Arrays.asList("Default Item", "Oranges", "Apple", "Drink");
        int[] drawables = {
                R.drawable.ic_launcher_foreground,
                R.drawable.ic_launcher_foreground,
                R.drawable.ic_launcher_foreground,
                R.drawable.ic_launcher_foreground
        };
        spImage.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, labels));

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String type = etType.getText().toString().trim();
            String qtyStr = etQty.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String discStr = etDiscount.getText().toString().trim();
            String discDate = etDate.getText().toString().trim();

            if (name.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill name, quantity, and price", Toast.LENGTH_SHORT).show();
                return;
            }

            int qty;
            double price;
            int discount;
            try {
                qty = Integer.parseInt(qtyStr);
                price = Double.parseDouble(priceStr);
                discount = discStr.isEmpty() ? 0 : Integer.parseInt(discStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Enter valid numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            if (qty < 0 || price <= 0.0 || discount < 0 || discount > 100) {
                Toast.makeText(this, "Invalid quantity, price, or discount (0-100)", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedRes = drawables[spImage.getSelectedItemPosition()];
            long rowId = dbHelper.insertProduct(
                    name,
                    type.isEmpty() ? "General" : type,
                    qty,
                    price,
                    selectedRes,
                    discount,
                    discDate
            );

            if (rowId != -1L) {
                Toast.makeText(this, "Product saved", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to save product", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
