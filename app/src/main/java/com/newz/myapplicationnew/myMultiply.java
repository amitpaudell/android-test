package com.newz.myapplicationnew;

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

public class myMultiply extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_multiply);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //1 Create object
        Button btnCount;
        EditText editNumber;
        TextView txtOutput;

        //2 Bind UI with Java Object
        btnCount = findViewById(R.id.button3);
        editNumber = findViewById(R.id.editTextNumber2);
        txtOutput = findViewById(R.id.textView6);

        //3 onClickListner
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editNumber.getText().toString();
                if (input.isEmpty()) {
                    editNumber.setError("Please enter a number");
                    return;
                }
                int number = Integer.parseInt(input);
                StringBuilder result = new StringBuilder();
                for (int i = 1; i <= 10; i++) {

                    result.append(number)
                            .append(" x ")
                            .append(i)
                            .append(" = ")
                            .append(number * i)
                            .append("\n");
                }
                txtOutput.setText("Multiplication Table:\n\n" + result);
            }
        });
    }
}