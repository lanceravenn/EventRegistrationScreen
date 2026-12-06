package com.example.eventregistrationscreen2;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Ramos";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_STATUS = "status";
    private static final String KEY_RELATIVE = "relative";

    private boolean useRelative = false;
    private EditText edit_txt;
    private TextView status_msg;
    private Bundle outState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        WindowCompat.enableEdgeToEdge(getWindow());

        String email = "";
        String status = "Click Register to see status";
        if (savedInstanceState != null) {
            useRelative = savedInstanceState.getBoolean(KEY_RELATIVE, false);
            email = savedInstanceState.getString(KEY_EMAIL, "");
            status = savedInstanceState.getString(KEY_STATUS, "Click Register to see status");
        }
        setContentView(useRelative
                ? R.layout.activity_main_relative
                : R.layout.activity_main);

        edit_txt = findViewById(R.id.edit_txt);
        status_msg = findViewById(R.id.status_msg);
        Button reg_btn = findViewById(R.id.reg_btn);
        TextView switch_layout = findViewById(R.id.switch_layout);

        edit_txt.setText(email);
        status_msg.setText(status);

        reg_btn.setOnClickListener(v -> {
            String emailTyped = edit_txt.getText().toString().trim();
            if (emailTyped.isEmpty()) {
                status_msg.setText("Enter your student email first.");
            } else {
                status_msg.setText("Registered: " + emailTyped);
            }
        });

        switch_layout.setText(useRelative
                ? "Switch to LinearLayout"
                : "Switch to RelativeLayout");

        switch_layout.setOnClickListener(v -> {
            useRelative = !useRelative;
            recreate();
        });
    }
}