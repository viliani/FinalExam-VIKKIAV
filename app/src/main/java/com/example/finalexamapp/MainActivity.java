package com.example.finalexamapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ProductAdapter adapter;
    private EditText etDate;
    private String activeDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        activeDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());

        etDate = findViewById(R.id.etTransactionDate);
        etDate.setText(activeDate);

        Button btnApply = findViewById(R.id.btnApplyDate);
        Button btnAdd = findViewById(R.id.btnAddProduct);
        RecyclerView rv = findViewById(R.id.rvProducts);

        adapter = new ProductAdapter(new ArrayList<>(), activeDate);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnApply.setOnClickListener(v -> {
            String inputDate = etDate.getText().toString().trim();
            if (!inputDate.isEmpty()) {
                activeDate = inputDate;
                refreshList();
            }
        });

        btnAdd.setOnClickListener(v -> startActivity(new Intent(this, AddProductActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void refreshList() {
        adapter.updateData(dbHelper.getAllProducts(), activeDate);
    }
}
