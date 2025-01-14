package com.dailylife.bhojan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private DatabaseReference mDatabase;
    private ListView listView;
    private List<String> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mDatabase = FirebaseDatabase.getInstance().getReference();
        listView = findViewById(R.id.listView);
        itemList = new ArrayList<>();
        final ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);

        mDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                itemList.clear();
                // Define the order of Marathi days
                String[] marathiDays = {"सोमवार", "मंगळवार", "बुधवार", "गुरुवार", "शुक्रवार", "शनिवार", "रविवार"};

                // Iterate over the predefined Marathi days and add items to itemList
                for (String marathiDay : marathiDays) {
                    DataSnapshot daySnapshot = dataSnapshot.child(marathiDay);
                    StringBuilder dayItems = new StringBuilder();
                    DataSnapshot lunchSnapshot = daySnapshot.child("Lunch");
                    DataSnapshot dinnerSnapshot = daySnapshot.child("Dinner");
                    if (lunchSnapshot.exists()) {
                        String lunchItem = lunchSnapshot.getValue(String.class);
                        dayItems.append("दुपारी: ").append(lunchItem).append("\n");
                    }
                    if (dinnerSnapshot.exists()) {
                        String dinnerItem = dinnerSnapshot.getValue(String.class);
                        dayItems.append("रात्री: ").append(dinnerItem).append("\n");
                    }
                    itemList.add(marathiDay + "\n" + dayItems.toString());
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // Error handling
            }
        });


    }
    public void redirect(View v){
        startActivity(new Intent(getApplicationContext(), AddUpdateActivity.class));
    }

}

