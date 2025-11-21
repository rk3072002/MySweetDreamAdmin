package com.example.mysweetdream.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.mysweetdream.model.AllMenu;


import java.util.ArrayList;
import java.util.List;

public class FoodDbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "food.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "food_items";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_IMAGE = "image_path";
    private static final String COLUMN_INGREDIENTS = "ingredients";
    public FoodDbHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = " CREATE TABLE " + TABLE_NAME + " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME + " TEXT, " + COLUMN_PRICE + " TEXT, " + COLUMN_DESCRIPTION + " TEXT, " + COLUMN_IMAGE + " TEXT, " + COLUMN_INGREDIENTS + " TEXT)";
        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String dropTableQuery = "DROP TABLE IF EXISTS " + TABLE_NAME;
        db.execSQL(dropTableQuery);
        onCreate(db);

    }

    public long addFoodItem(AllMenu foodItem){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, foodItem.getFoodName());
        values.put(COLUMN_PRICE, foodItem.getFoodPrice());
        values.put(COLUMN_DESCRIPTION, foodItem.getFoodDescription());
        values.put(COLUMN_INGREDIENTS, foodItem.getFoodIngredient());
        values.put(COLUMN_IMAGE, foodItem.getFoodImage());

        long rowId = db.insert(TABLE_NAME, null, values);
        db.close();


        return rowId;

    }

    public List<AllMenu> getAllFoodItems(){
        List<AllMenu> foodItems = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;

        try(Cursor cursor = db.rawQuery(selectQuery, null)){
            while(cursor.moveToNext()){

                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                    String price = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
                    String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                    String ingredients = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INGREDIENTS));
                    String image = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE));

                    AllMenu foodItem = new AllMenu(id, name, price, description, ingredients, image);

                    foodItems.add(foodItem);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            db.close();
        }


        return foodItems;
    }
}
