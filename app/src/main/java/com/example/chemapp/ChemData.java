package com.example.chemapp;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;

public class ChemData {
    private String name, info, properties, firstAid;

    public ChemData(String n, String i, String p, String f) {
        this.name = n; this.info = i; this.properties = p; this.firstAid = f;
    }

    public String getName() { return name; }
    public String getInfo() { return info; }
    public String getProperties() { return properties; }
    public String getFirstAid() { return firstAid; }

    public static ChemData getData(Context ctx, String code) {
        HashMap<String, ChemData> db = new HashMap<>();
        try {
            InputStream is = ctx.getAssets().open("chemdata.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            reader.readLine(); // ข้าม header
            while ((line = reader.readLine()) != null) {
                String[] row = line.split(",");
                if (row.length >= 5) {
                    db.put(row[0], new ChemData(row[1], row[2], row[3], row[4]));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return db.get(code);
    }
}
