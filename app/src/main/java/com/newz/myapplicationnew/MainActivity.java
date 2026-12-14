package com.newz.myapplicationnew;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //1. Create object
        Button btnMultiply;
        Button addBtn;
        EditText num1, num2;
        TextView output;
        Button websiteBtn;

        //2. BindUI with Java Object
        btnMultiply=findViewById(R.id.button4);
        addBtn=findViewById(R.id.button5);
        num1 = findViewById(R.id.editTextNumber4);
        num2 = findViewById(R.id.editTextNumber5);

        output = findViewById(R.id.textView3);

        websiteBtn = findViewById(R.id.button6);
        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, myMultiply.class);
                startActivity(i);
            }
        });

        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value1 = num1.getText().toString();
                String value2 = num2.getText().toString();
                // Check empty fields
                if (value1.isEmpty()) {
                    num1.setError("Enter first number");
                    return;
                }

                if (value2.isEmpty()) {
                    num2.setError("Enter second number");
                    return;
                }

                // Convert String to Integer
                int a = Integer.parseInt(value1);
                int b = Integer.parseInt(value2);

                // Add two numbers
                int sum = a + b;

                // Display output
                output.setText("Output: " + sum);
            }
        });

        websiteBtn.setOnClickListener(v -> {
            Intent browserIntent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://paudelamit.com.np/")
            );

            startActivity(browserIntent);
        });
    }
}