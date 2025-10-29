package com.example.contactmanager;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.contactmanager.data.ContactStorage;
import com.example.contactmanager.model.Contact;

public class AddContactActivity extends AppCompatActivity {

    private EditText edtName, edtPhone, edtEmail;
    private ContactStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        storage  = new ContactStorage(this);
        edtName  = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);

        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnSave.setOnClickListener(v -> {
            String name  = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                edtName.setError("Nhập tên"); return;
            }
            storage.add(new Contact(name, phone, email));
            Toast.makeText(this, "Đã lưu", Toast.LENGTH_SHORT).show();
            finish(); // quay về MainActivity, onResume sẽ reload
        });

        btnCancel.setOnClickListener(v -> finish());
    }
}
