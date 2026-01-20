package com.example.madprog1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText num1,num2,num3;
        TextView total,percentage;
        Button btnTotal,btnPer;
        num1=findViewById(R.id.num1);
        num2=findViewById(R.id.num2);
        num3=findViewById(R.id.num3);

        total=findViewById(R.id.totalDisplay);
        percentage=findViewById(R.id.perDisplay);

        btnTotal=findViewById(R.id.total);
        btnPer=findViewById(R.id.percentage);

        btnTotal.setOnClickListener(new View.OnClickListener(){
            int a,b,c,sum=0;
            @Override
            public void onClick(View view){
                a=Integer.parseInt(num1.getText().toString());
                b=Integer.parseInt(num2.getText().toString());
                c=Integer.parseInt(num3.getText().toString());
                sum=a+b+c;
                total.setText(""+sum);
            }
        });

        btnPer.setOnClickListener(new View.OnClickListener(){
            int a,b,c;
            double per=0.0;
            @Override
            public void onClick(View view){
                a=Integer.parseInt(num1.getText().toString());
                b=Integer.parseInt(num2.getText().toString());
                c=Integer.parseInt(num3.getText().toString());
                per=(a+b+c)/3.0;
                percentage.setText(per+" %");

            }
        });


    }
}