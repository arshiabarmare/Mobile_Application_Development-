package com.example.practicalq1;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nameTextbox, firstword, secondword;
    Button ShowName, Compare;
    TextView Name, labelFirst, labelSecond, output;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        nameTextbox=findViewById(R.id.nameTextbox);
        firstword=findViewById(R.id.firstword);
        secondword=findViewById(R.id.secondword);
        Name=findViewById(R.id.Name);
        labelFirst=findViewById(R.id.labelFirst);
        labelSecond=findViewById(R.id.labelSecond);
        ShowName=findViewById(R.id.ShowName);
        Compare=findViewById(R.id.Compare);
        output=findViewById(R.id.output);

        ShowName.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String text=nameTextbox.getText().toString();
                output.setText(text);
            }
        });
        Compare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt1=firstword.getText().toString();
                String txt2=secondword.getText().toString();
                if(txt1.equalsIgnoreCase(txt2)){
                   output.setText("Name: "+ nameTextbox.getText().toString()+"\nContent is same!");
                }
                else{
                    output.setText("Name: "+ nameTextbox.getText().toString()+"\nContent is not same!");
                }

            }
        });
    }
}