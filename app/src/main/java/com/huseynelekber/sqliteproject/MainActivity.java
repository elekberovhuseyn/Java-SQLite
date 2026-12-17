package com.huseynelekber.sqliteproject;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.SQLData;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        try {
            SQLiteDatabase database = this.openOrCreateDatabase("Musicians", MODE_PRIVATE, null);
            database.execSQL("CREATE TABLE IF NOT EXISTS musicians(id INTEGER PRIMARY KEY, name VARCHAR , age INT)");


        database.execSQL("INSERT INTO musicians (name , age) VALUES ('Huseyn' , 20)");
            database.execSQL("INSERT INTO musicians (name , age) VALUES ('Mahir' , 30)");
            database.execSQL("INSERT INTO musicians (name , age) VALUES ('Elnur' , 28)");
            database.execSQL("DELETE FROM musicians WHERE id = 4");
            database.execSQL("DELETE FROM musicians WHERE id = 5");

            database.execSQL("UPDATE  musicians SET name = 'Huseyn Elekberov' WHERE id = 1  ");
            database.execSQL("UPDATE musicians SET name ='Qasim' WHERE id = 2    ");


            //Cursor cursor = database.rawQuery("SELECT * FROM musicians WHERE name = 'Huseyn'", null);
            Cursor cursor = database.rawQuery("SELECT * FROM musicians ", null);
            int nameIx = cursor.getColumnIndex("name");
            int ageIx = cursor.getColumnIndex("age");
            int idIx = cursor.getColumnIndex("id");

            while (cursor.moveToNext()){
                System.out.println("Id:" + cursor.getInt(idIx));
                System.out.println("Name:" + cursor.getString(nameIx));
                System.out.println("Age:" + cursor.getInt(ageIx));

            }

            cursor.close();


        } catch (Exception e){
            e.printStackTrace();
        }

        }

    }
