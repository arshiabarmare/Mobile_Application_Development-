package com.example.calculator;

import android.os.Bundle;
import android.view.View;

import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText firstnumber, secondnumber;
    Button add, sub, div, mul;
    TextView output;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        firstnumber=findViewById(R.id.firstnumber);
        secondnumber=findViewById(R.id.secondnumber);
        add=findViewById(R.id.add);
        sub=findViewById(R.id.sub);
        div=findViewById(R.id.div);
        mul=findViewById(R.id.mul);
        output=findViewById(R.id.ouput);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a=Double.parseDouble(firstnumber.getText().toString());
                Double b=Double.parseDouble(secondnumber.getText().toString());
                Double sum=a+b;
                String c=Double.toString(sum);
                output.setText(c);
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a=Double.parseDouble(firstnumber.getText().toString());
                Double b=Double.parseDouble(secondnumber.getText().toString());
                Double sum=a-b;
                String c=String.valueOf(sum);
                output.setText(c);
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a = Double.parseDouble(firstnumber.getText().toString());
                Double b = Double.parseDouble(secondnumber.getText().toString());
                if (b == 0) {
                    output.setText("Invalid!! Denominator cannot be zero.");
                }
                else {
                    Double sum=a/b;
                    String c=String.valueOf(sum);
                    output.setText(c);
                }
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double a = Double.parseDouble(firstnumber.getText().toString());
                Double b = Double.parseDouble(secondnumber.getText().toString());
                Double sum=a*b;
                String c=String.valueOf(sum);
                output.setText(c);
            }
        });
    }
}