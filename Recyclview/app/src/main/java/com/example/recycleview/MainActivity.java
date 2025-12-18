package com.example.recycleview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView contactsRecView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        contactsRecView = findViewById(R.id.listView);

        // sample data
        ArrayList<Contatc> contacts = new ArrayList<>();
        contacts.add(new Contatc("Cillian Murphy", "cillian@gmail.com",
                "https://images.pexels.com/photos/220453/pexels-photo-220453.jpeg"));
        contacts.add(new Contatc("Saoirse Ronan", "saoirse@gmail.com",
                "https://images.pexels.com/photos/415829/pexels-photo-415829.jpeg"));
        contacts.add(new Contatc("Emma Watson", "emma@gmail.com",
                "https://images.pexels.com/photos/415829/pexels-photo-415829.jpeg"));

        ContactRecViewAdapter adapter = new ContactRecViewAdapter();
        adapter.setContacts(contacts);

        contactsRecView.setAdapter(adapter);
        contactsRecView.setLayoutManager(new LinearLayoutManager(this));
        contactsRecView.setHasFixedSize(true);

        // optional: add top/bottom padding so first/last card are not stuck to edges
        contactsRecView.setPadding(0, 16, 0, 16);
        contactsRecView.setClipToPadding(false);
    }
}
