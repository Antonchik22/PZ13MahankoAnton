package com.example.pz13mahankoanton;

import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {

    private ImageView car1, car2, finishLine;
    private Button btnPlayer1, btnPlayer2, btnStartPause, btnBack;
    private TextView tvResult;
    private boolean isGameStarted = false;
    private boolean isGameFinished = false;
    private int car1Position = 0;
    private int car2Position = 0;
    private int finishLineX = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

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

        btnPlayer1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isGameStarted && !isGameFinished) {
                    moveCar1();
                }
            }
        });

        btnPlayer2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isGameStarted && !isGameFinished) {
                    moveCar2();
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

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initViews() {
        car1 = findViewById(R.id.car1);
        car2 = findViewById(R.id.car2);
        finishLine = findViewById(R.id.finish_line);
        btnPlayer1 = findViewById(R.id.btn_player1);
        btnPlayer2 = findViewById(R.id.btn_player2);
        btnStartPause = findViewById(R.id.btn_start_pause);
        btnBack = findViewById(R.id.btn_back);
        tvResult = findViewById(R.id.tv_result);
    }

    private void startGame() {
        isGameStarted = true;
        isGameFinished = false;
        btnStartPause.setText("ПАУЗА");
        tvResult.setVisibility(View.GONE);
        car1Position = 0;
        car2Position = 0;
        car1.setTranslationX(0);
        car2.setTranslationX(0);
    }

    private void moveCar1() {
        int speed = 15 + (int)(Math.random() * 10);
        car1Position += speed;
        car1.setTranslationX(car1Position);

        int[] carLocation = new int[2];
        car1.getLocationOnScreen(carLocation);
        int carRightEdge = carLocation[0] + car1.getWidth();

        if (carRightEdge >= finishLineX) {
            finishGame("ИГРОК 1 ПОБЕДИЛ!");
        }
    }

    private void moveCar2() {
        int speed = 15 + (int)(Math.random() * 10);
        car2Position += speed;
        car2.setTranslationX(car2Position);

        int[] carLocation = new int[2];
        car2.getLocationOnScreen(carLocation);
        int carRightEdge = carLocation[0] + car2.getWidth();


        if (carRightEdge >= finishLineX) {
            finishGame("ИГРОК 2 ПОБЕДИЛ!");
        }
    }

    private void finishGame(String message) {
        isGameFinished = true;
        isGameStarted = false;
        tvResult.setText(message);
        tvResult.setVisibility(View.VISIBLE);
        btnStartPause.setText("ЗАНОВО");
    }

    private void pauseGame() {
        isGameStarted = false;
        btnStartPause.setText("ПРОДОЛЖИТЬ");
    }

    private void resetGame() {
        startGame();
    }
}