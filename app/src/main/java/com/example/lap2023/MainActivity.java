package com.example.lap2023;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
  int numMessage;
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
        numMessage = 10;
        Log.i("numMessage",""+numMessage);

        numMessage++;
        numMessage = numMessage+1;
        Log.i("num of Message=",""+numMessage);

        boolean IsFriend = true;
        Log.i("This is friend =",""+IsFriend);

        String contact = " Woraphon ";
        String Message = "RACHA VALORANT";

        Toast.makeText(this,"Message fromm "+contact,Toast.LENGTH_SHORT).show();
        Toast.makeText(this,"Message fromm "+Message,Toast.LENGTH_SHORT).show();

        Log.i("message :","In countUp mathod");
        int x = 0;
        while(true){
            x++;
            Log.i("x =",""+x);
            if(x == 3) {
                break;
            }
        }
        String mess = joinThese("Method ","are","cool");
        Log.i("message=",mess);
        float area = getAreaCircle(5f);
        Log.i("area= ",""+area);
    }

    String joinThese (String a,String b,String c){
        return a+b+c;
    }
    float getAreaCircle(float radius){
        return 3.14f*radius*radius;
    }
}