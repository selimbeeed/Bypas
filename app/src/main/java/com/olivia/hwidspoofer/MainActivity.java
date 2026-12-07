package com.olivia.hwidspoofer;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView textView = new TextView(this);
        textView.setText("HWID Spoofer Aktif!\nLSPosed uzerinden kapsami secmeyi unutma.");
        textView.setTextSize(20);
        setContentView(textView);
    }
}
