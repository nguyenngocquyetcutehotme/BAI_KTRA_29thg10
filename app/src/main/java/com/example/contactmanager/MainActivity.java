package com.example.contactmanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contactmanager.adapter.ContactAdapter;
import com.example.contactmanager.data.ContactStorage;
import com.example.contactmanager.model.Contact;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ContactStorage storage;
    private ContactAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        storage = new ContactStorage(this);

        RecyclerView rv = findViewById(R.id.recyclerContacts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContactAdapter(new ArrayList<Contact>());
        rv.setAdapter(adapter);

        // search realtime
        EditText edtSearch = findViewById(R.id.edtSearch);
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddContactActivity.class))
        );

        // dữ liệu mẫu nếu rỗng (cho tiện test)
        if (storage.getAll().isEmpty()) {
            ArrayList<Contact> demo = new ArrayList<>();
            demo.add(new Contact("An", "0123456789", "an@gmail.com"));
            demo.add(new Contact("Bình", "0987654321", "binh@gmail.com"));
            storage.saveAll(demo);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.replaceAll(storage.getAll()); // reload khi trở lại từ màn hình thêm
    }
}
