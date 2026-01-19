package com.example.pz13mahankoanton;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity3 extends AppCompatActivity {

    private ImageView carPlayer, carAi, finishLine;
    private Button btnAccelerate, btnStartPause, btnBack;
    private TextView tvResult, tvSpeedInfo;
    private boolean isGameStarted = false;
    private boolean isGameFinished = false;
    private int playerPosition = 0;
    private int aiPosition = 0;
    private int aiSpeed = 8;
    private int finishLineX = 0;
    private final Handler handler = new Handler();
    private final Runnable aiRunnable = new Runnable() {
        @Override
        public void run() {
            if (isGameStarted && !isGameFinished) {
                aiPosition += aiSpeed + (int)(Math.random() * 6);
                carAi.setTranslationX(aiPosition);

                int[] carLocation = new int[2];
                carAi.getLocationOnScreen(carLocation);
                int carRightEdge = carLocation[0] + carAi.getWidth();

                if (carRightEdge >= finishLineX) {
                    finishGame("ИИ ПОБЕДИЛ!");
                } else {
                    handler.postDelayed(this, 100);
                }
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_3);

        initViews();

        finishLine.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {

                int[] location = new int[2];
                finishLine.getLocationOnScreen(location);
                finishLineX = location[0];
                finishLine.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

        btnAccelerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isGameStarted && !isGameFinished) {
                    movePlayer();
                }
            }
        });

        btnStartPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isGameStarted) {
                    startGame();
                } else if (!isGameFinished) {
                    pauseGame();
                } else {
                    resetGame();
                }
            }
        });

        tvSpeedInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                aiSpeed = (aiSpeed % 12) + 1;
                tvSpeedInfo.setText("Скорость ИИ: " + aiSpeed);
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initViews() {
        carPlayer = findViewById(R.id.car_player);
        carAi = findViewById(R.id.car_ai);
        finishLine = findViewById(R.id.finish_line);
        btnAccelerate = findViewById(R.id.btn_accelerate);
        btnStartPause = findViewById(R.id.btn_start_pause);
        btnBack = findViewById(R.id.btn_back);
        tvResult = findViewById(R.id.tv_result);
        tvSpeedInfo = findViewById(R.id.tv_speed_info);
    }

    private void startGame() {
        isGameStarted = true;
        isGameFinished = false;
        btnStartPause.setText("ПАУЗА");
        tvResult.setVisibility(View.GONE);

        playerPosition = 0;
        aiPosition = 0;
        carPlayer.setTranslationX(0);
        carAi.setTranslationX(0);

        handler.postDelayed(aiRunnable, 100);
    }

    private void movePlayer() {
        playerPosition += 20 + (int)(Math.random() * 5);
        carPlayer.setTranslationX(playerPosition);


        int[] carLocation = new int[2];
        carPlayer.getLocationOnScreen(carLocation);
        int carRightEdge = carLocation[0] + carPlayer.getWidth();

        if (carRightEdge >= finishLineX) {
            finishGame("ВЫ ПОБЕДИЛИ!");
        }
    }

    private void finishGame(String message) {
        isGameFinished = true;
        isGameStarted = false;
        handler.removeCallbacks(aiRunnable);

        tvResult.setText(message);
        tvResult.setVisibility(View.VISIBLE);
        btnStartPause.setText("ЗАНОВО");
    }

    private void pauseGame() {
        isGameStarted = false;
        handler.removeCallbacks(aiRunnable);
        btnStartPause.setText("ПРОДОЛЖИТЬ");
    }

    private void resetGame() {
        startGame();
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(aiRunnable);
    }
}