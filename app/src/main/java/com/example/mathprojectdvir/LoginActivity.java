package com.example.mathprojectdvir;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private EditText et_user_name;
    private Button btn_submit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        init_views();
        init_on_clicks();

        // open the "MySharedPref" file and save it to the sp object
        SharedPreferences sp = getSharedPreferences("MySharedPref", MODE_PRIVATE);
        // getting the username which was saved on the "MySharedPref" file
        String savedName = sp.getString("username", "");
        // displaying the username in the edit text
        et_user_name.setText(savedName);
    }

    // initialize the different views
    public void init_views(){
        et_user_name = findViewById(R.id.et_user_name);
        btn_submit = findViewById(R.id.btn_submit);
    }

    // initialize the different on_clicks
    public void init_on_clicks(){

        et_user_name.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // getting the user input for the username
                String username = et_user_name.getText().toString();

                // open the "MySharedPref" file or create it if it doesn't exist
                SharedPreferences sp = getSharedPreferences("MySharedPref", MODE_PRIVATE);
                // declaring an editor for the "MySharedPref" file
                SharedPreferences.Editor editor = sp.edit();
                // writing the username to the "MySharedPref" file
                editor.putString("username", username);
                // apply for saving the changes to the "MySharedPref" file.
                editor.apply();

                // if the input was ""
                if (username.equals("")){
                    Toast.makeText(LoginActivity.this, "you didn't enter your username", Toast.LENGTH_LONG).show();
                }else {
                    // creating the intent that looks on the MainActivity
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    // send the username to the MainActivity, which will be able to get it with the string "username".
                    intent.putExtra("username", et_user_name.getText().toString());
                    // now moving to MainActivity.
                    startActivity(intent);
                }
            }
        });

    }

}