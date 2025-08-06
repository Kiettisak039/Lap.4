package com.example.lap4;

import android.os.Bundle;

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
    }

    public static <textNote> void main(String[] args){
        /*Note noteA = new Note();
        noteA.title="OOP class";
        //noteA.createdDate=17768;
        //noteA.content="Coding OOP class and object";
        //noteA.getSummary();*/

        User user1 = new TextUser();
        user1.username = "Kiettisak";
        user1.password = "050949";
        //user1.take_note();
        user1.getSummary();

        textNote textNote ;
        TextNote textNote1 = new TextNote();
        textNote1.title = "";
        //textNote1.textContent="Coding OOP class and object";
        textNote1.setTextContent("Coding OOP class and object");
        textNote1.createdDate = "";
    }
}