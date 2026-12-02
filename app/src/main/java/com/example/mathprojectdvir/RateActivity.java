package com.example.mathprojectdvir;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RateActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle";
    private SeekBar seekBar;
    private Button btn_save;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rate);
        init_views();
        init_on_clicks();
        Log.d(TAG, "RateActivity: onCreate");
    }

    public void init_views(){
        seekBar = findViewById(R.id.seekBar);
        btn_save = findViewById(R.id.btn_save);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                seekBar.setProgress(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    public void init_on_clicks(){

        seekBar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int rate = seekBar.getProgress();
                Intent intent = new Intent();
                intent.putExtra("rate", rate);
                setResult(RESULT_OK, intent);
                finish();
            }
        });

    }

    @Override
    protected void onPause() {
        super.onPause();

        // RateActivity onPause log
        Log.d(TAG, "RateActivity: onPause");

    }

    @Override
    protected void onStop() {
        super.onStop();

        // RateActivity onStop log
        Log.d(TAG, "RateActivity: onStop");
    }

    @Override
    protected void onResume() {
        super.onResume();

        // RateActivity onResume log
        Log.d(TAG, "RateActivity: onResume");
    }

    @Override
    protected void onRestart() {
        super.onRestart();

        // RateActivity onRestart log
        Log.d(TAG, "RateActivity: onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // RateActivity onDestroy log
        Log.d(TAG, "RateActivity: onDestroy");
    }

}