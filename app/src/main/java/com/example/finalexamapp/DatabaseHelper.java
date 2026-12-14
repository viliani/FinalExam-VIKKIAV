package com.example.finalexamapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "FinalExamDb.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, password TEXT)");
        db.execSQL("CREATE TABLE products (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, product_type TEXT, quantity INTEGER, normal_price REAL, image_res_id INTEGER, discount_percent INTEGER, discount_date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS products");
        onCreate(db);
    }

    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username.trim());
        values.put("password", password);
        return db.insert("users", null, values) != -1L;
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE username = ? AND password = ?",
                new String[]{username.trim(), password}
        );
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    public long insertProduct(String name, String productType, int quantity, double normalPrice,
                              int imageResId, int discountPercent, String discountDate) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name.trim());
        values.put("product_type", productType.trim());
        values.put("quantity", quantity);
        values.put("normal_price", normalPrice);
        values.put("image_res_id", imageResId);
        values.put("discount_percent", discountPercent);
        values.put("discount_date", discountDate.trim());
        return db.insert("products", null, values);
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM products ORDER BY id DESC", null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String productType = cursor.getString(cursor.getColumnIndexOrThrow("product_type"));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
                double normalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow("normal_price"));
                int imageResId = cursor.getInt(cursor.getColumnIndexOrThrow("image_res_id"));
                int discountPercent = cursor.getInt(cursor.getColumnIndexOrThrow("discount_percent"));
                String discountDate = cursor.getString(cursor.getColumnIndexOrThrow("discount_date"));
                list.add(new Product(
                        id,
                        name != null ? name : "",
                        productType != null ? productType : "",
                        quantity,
                        normalPrice,
                        imageResId,
                        discountPercent,
                        discountDate != null ? discountDate : ""
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
