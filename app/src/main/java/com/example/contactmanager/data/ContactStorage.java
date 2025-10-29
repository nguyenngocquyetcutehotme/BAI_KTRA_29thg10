package com.example.contactmanager.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.contactmanager.model.Contact;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class ContactStorage {
    private static final String PREF_NAME = "contacts_pref";
    private static final String KEY_CONTACTS = "contacts_json";

    private final SharedPreferences prefs;

    public ContactStorage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public ArrayList<Contact> getAll() {
        ArrayList<Contact> list = new ArrayList<>();
        String raw = prefs.getString(KEY_CONTACTS, "[]");
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                list.add(new Contact(
                        o.optString("name",""),
                        o.optString("phone",""),
                        o.optString("email","")
                ));
            }
        } catch (JSONException ignored) {}
        return list;
    }

    public void saveAll(ArrayList<Contact> list) {
        JSONArray arr = new JSONArray();
        for (Contact c : list) {
            JSONObject o = new JSONObject();
            try {
                o.put("name", c.getName());
                o.put("phone", c.getPhone());
                o.put("email", c.getEmail());
                arr.put(o);
            } catch (JSONException ignored) {}
        }
        prefs.edit().putString(KEY_CONTACTS, arr.toString()).apply();
    }

    public void add(Contact c) {
        ArrayList<Contact> list = getAll();
        list.add(c);
        saveAll(list);
    }
}
