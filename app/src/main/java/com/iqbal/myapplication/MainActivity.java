package com.iqbal.myapplication;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button bangladeshButton, indiaButton, pakistanButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        bangladeshButton = findViewById(R.id.bangladesh_button_Id);
        indiaButton = findViewById(R.id.india_button_Id);
        pakistanButton = findViewById(R.id.pakistan_button_Id);

        bangladeshButton.setOnClickListener(this);
        indiaButton.setOnClickListener(this);
        pakistanButton.setOnClickListener(this);

        // new on backpressed method
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showExitDialog();
            }
        });
    }

    // this is the option menu method ...this method is menu XML file convert to java
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu_layout,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.settingId){
            Toast.makeText(MainActivity.this,"setting sellecte tools",Toast.LENGTH_SHORT).show();

        }        if (item.getItemId()==R.id.shareId){
            Toast.makeText(MainActivity.this,"share sellecte tools",Toast.LENGTH_SHORT).show();

        }        if (item.getItemId()==R.id.feedbackId){
            Toast.makeText(MainActivity.this,"Feedback sellecte tools",Toast.LENGTH_SHORT).show();

        }        if (item.getItemId()==R.id.aboutusId){
            Toast.makeText(MainActivity.this,"about sellecte tools",Toast.LENGTH_SHORT).show();

        }
        return super.onOptionsItemSelected(item);
    }


// this is the option menu method ...this method is menu XML file convert to java end


    @Override
    public void onClick(View v) {
        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
        if (v.getId() == R.id.bangladesh_button_Id) {
            intent.putExtra("name", "bangladesh");
            startActivity(intent);

        } else if (v.getId() == R.id.india_button_Id) {
            intent.putExtra("name", "india");
            startActivity(intent);

        } else if (v.getId() == R.id.pakistan_button_Id) {
            intent.putExtra("name", "pakistan");
            startActivity(intent);
        }
    }



    private void showExitDialog() {
        AlertDialog.Builder alertdialogbuilder;
        alertdialogbuilder = new AlertDialog.Builder(MainActivity.this);
        alertdialogbuilder.setIcon(R.drawable.question);
        alertdialogbuilder.setTitle(R.string.title_text);
        alertdialogbuilder.setMessage(R.string.message_text);
        alertdialogbuilder.setCancelable(false);
        alertdialogbuilder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });

        alertdialogbuilder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        AlertDialog alertDialog = alertdialogbuilder.create();
        alertDialog.show();
    }
}
