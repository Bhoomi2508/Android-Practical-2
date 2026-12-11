
package com.example.prac2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText num1 = findViewById(R.id.text1);
        EditText num2 = findViewById(R.id.text2);

        Button add = findViewById(R.id.add);
        Button sub = findViewById(R.id.sub);
        Button mul = findViewById(R.id.mul);
        Button div = findViewById(R.id.div);
        Button clear=findViewById(R.id.clear);

        TextView output = findViewById(R.id.txtview);


        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String numb1 = num1.getText().toString();
                String numb2 = num2.getText().toString();

                int n1 = Integer.parseInt(numb1);
                int n2 = Integer.parseInt(numb2);

                int result = n1 + n2;

                output.setText(String.valueOf(result));
            }
        });


        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String numb1 = num1.getText().toString();
                String numb2 = num2.getText().toString();

                int n1 = Integer.parseInt(numb1);
                int n2 = Integer.parseInt(numb2);

                int result = n1 - n2;

                output.setText(String.valueOf(result));
            }
        });


        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String numb1 = num1.getText().toString();
                String numb2 = num2.getText().toString();

                int n1 = Integer.parseInt(numb1);
                int n2 = Integer.parseInt(numb2);

                int result = n1 * n2;

                output.setText(String.valueOf(result));
            }
        });


        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String numb1 = num1.getText().toString();
                String numb2 = num2.getText().toString();

                int n1 = Integer.parseInt(numb1);
                int n2 = Integer.parseInt(numb2);

                if (n2 == 0) {
                    output.setText("Cannot divide by zero");
                    return;
                }

                double result = (double) n1 / n2;

                output.setText(String.valueOf(result));
            }
        });
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                num1.setText("");
                num2.setText("");

                output.setText("");
            }
        });

    }
}
