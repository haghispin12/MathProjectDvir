package com.example.mathprojectdvir;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "Lifecycle";
    private ActivityResultLauncher<Intent> rateLauncher;
    private Button btn_my_game;
    private Button btn_my_profile;
    private TextView tv_hello_user;
    private TextView tv_my_score;
    private Button btn_rating;
    private Button btn_multiplication_table;
    private Button btn_multiple_until_20;
    private Button btn_challenge;
    private TextView tv_first_random_number;
    private TextView tv_multiply;
    private TextView tv_second_random_number;
    private EditText et_input_answer_of_exercise;
    private Button btn_check_answer;
    private User user;
    private Exercise exercise;
    private ProfileFragment myProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        exercise = new Exercise();

        // initializing part
        initViews();

        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        user = new User(username);
        tv_hello_user.setText("שלום" + " " + user.getUsername());

        // if the phone is after rotation
        if (savedInstanceState != null) {

            // the saved score
            int savedScore = savedInstanceState.getInt("score");

            user.setScore(savedScore);
            tv_my_score.setText("הציון שלי:" + user.getScore());
            Log.d(TAG, "restored score=" + savedScore);
        }

        initOnClicks();

        // MainActivity onCreate log
        Log.d(TAG, "Main: onCreate");

    }

    void showViews(int firstNum, int secondNum){

        // converting the numbers to strings
        String firstNumStr = String.valueOf(firstNum);
        String secondNumStr = String.valueOf(secondNum);

        // setting the strings to the corresponding text views.
        tv_first_random_number.setText(firstNumStr);
        tv_second_random_number.setText(secondNumStr);

    }

    void initViews(){

        btn_my_game = findViewById(R.id.btn_my_game);
        btn_my_profile = findViewById(R.id.btn_my_profile);
        tv_hello_user = findViewById(R.id.tv_hello_user);
        tv_my_score = findViewById(R.id.tv_my_score);
        btn_rating = findViewById(R.id.btn_rating);
        btn_multiplication_table = findViewById(R.id.btn_multiplication_table);
        btn_multiple_until_20 = findViewById(R.id.btn_multiple_until_20);
        btn_challenge = findViewById(R.id.btn_challenge);
        tv_first_random_number = findViewById(R.id.tv_first_random_number);
        tv_multiply = findViewById(R.id.tv_multiply);
        tv_second_random_number = findViewById(R.id.tv_second_random_number);
        et_input_answer_of_exercise = findViewById(R.id.et_input_answer_of_exercise);
        btn_check_answer = findViewById(R.id.btn_check_answer);

    }

    public void initOnClicks(){

        // האזנה לסגירת RateActivity
        rateLauncher = registerForActivityResult(

                // first parameter. it clarifies that we want to open a new activity, and get the result from
                // him as it closes.
            new ActivityResultContracts.StartActivityForResult(),

                // second parameter. this is an anonymous class.
            new ActivityResultCallback<ActivityResult>() {

            // happens as the rate activity closes.
            // result is the object that we got from rate activity.
            @Override
            public void onActivityResult(ActivityResult result) {

                // MainActivity onStart log
                Log.d(TAG, "Main: got result, code=" + result.getResultCode());

                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();
                    int rate = data.getIntExtra("rate", 0);
                    user.setRate(rate); // שומרים את הדירוג בשחקן
                    btn_rating.setText("הדירוג שלך: " + String.valueOf(rate));

                }
            }
        });

        btn_my_game.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                getSupportFragmentManager().beginTransaction()
                        .remove(myProfile)
                        .commit();

                Fragment f = getSupportFragmentManager().findFragmentByTag("anyTagName");
                if (f != null)
                    getSupportFragmentManager().beginTransaction().remove(f).commit();
            }
        });

        btn_my_profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // converting the user object to user
                Gson gson = new Gson();
                String json = gson.toJson(user);

                // getting the bundle ready by adding the key value (the key is "user" and the value is json)
                Bundle bundle = new Bundle();
                bundle.putString("myUser", json);

                // creating the object of the java of the fragment
                myProfile = new ProfileFragment();
                myProfile.setArguments(bundle);

                // moving from the mainActivity to the fragment
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.containFragment, myProfile, "anyTagName")
                        .commit();
            }
        });

        btn_rating.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RateActivity.class);
                rateLauncher.launch(intent); // טעינת RateActivity
            }
        });

        btn_multiplication_table.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                exercise.generateMulti();
                showViews(exercise.getNum1(), exercise.getNum2());

            }
        });

        btn_multiple_until_20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                exercise.generateTill20();
                showViews(exercise.getNum1(), exercise.getNum2());

            }
        });

        btn_challenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                exercise.generateChallengeNumbers();
                showViews(exercise.getNum1(), exercise.getNum2());

            }
        });

        et_input_answer_of_exercise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        btn_check_answer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int userAnswer = Integer.parseInt(et_input_answer_of_exercise.getText().toString());

                // if the user answer was right
                if (exercise.checkAnswer(userAnswer)){

                    if (exercise.isMulti()) {
                        user.setScore(user.getScore() + 5);
                    } else if (exercise.isTill20()) {
                        user.setScore(user.getScore() + 10);
                    }
                    // if the user succeeded in challenge
                    else {
                        user.setScore(user.getScore() + 20);
                    }

                    Toast.makeText(MainActivity.this, "Succeeded!", Toast.LENGTH_LONG).show();
                    tv_first_random_number.setText("");
                    tv_second_random_number.setText("");

                }else{

                    Toast.makeText(MainActivity.this, "failed", Toast.LENGTH_LONG).show();

                }

                et_input_answer_of_exercise.setText("");
                tv_my_score.setText(String.valueOf(user.getScore()));

                // setting them all to false because a user can do one type of exercise at a time.
                exercise.setMulti(false);
                exercise.setTill20(false);
                exercise.setChallenge(false);

            }

        });

    }

    @Override
    protected void onStart() {
        super.onStart();

        // MainActivity onStart log
        Log.d(TAG, "MainActivity: onStart");

    }

    @Override
    protected void onPause() {
        super.onPause();

        // MainActivity onPause log
        Log.d(TAG, "MainActivity: onPause");

    }

    @Override
    protected void onStop() {
        super.onStop();

        // MainActivity onStop log
        Log.d(TAG, "MainActivity: onStop");
    }

    @Override
    protected void onResume() {
        super.onResume();

        // MainActivity onResume log
        Log.d(TAG, "MainActivity: onResume");
    }

    @Override
    protected void onRestart() {
        super.onRestart();

        // MainActivity onRestart log
        Log.d(TAG, "MainActivity: onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // MainActivity onDestroy log
        Log.d(TAG, "MainActivity: onDestroy");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        // keeping the score before the "destroy" happens when we rotate the phone.
        outState.putInt("score", user.getScore());
        Log.d(TAG, "saved score=" + user.getScore());
    }

}
