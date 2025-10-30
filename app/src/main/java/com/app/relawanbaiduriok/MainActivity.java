package com.app.relawanbaiduriok;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText inputRadius, inputDiameter;
    private AppCompatButton btnCalculateCircle, btnCopyCircle, btnShareCircle, btnResetCircumCalc;
    private CardView resultCardCircumCalc;
    private TextView textCircleResult;
    private String circleResultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputRadius = findViewById(R.id.inputRadius);
        inputDiameter = findViewById(R.id.inputDiameter);
        btnCalculateCircle = findViewById(R.id.btnCalculateCircle);
        btnCopyCircle = findViewById(R.id.btnCopyCircle);
        btnShareCircle = findViewById(R.id.btnShareCircle);
        btnResetCircumCalc = findViewById(R.id.btnResetCircumCalc);
        resultCardCircumCalc = findViewById(R.id.resultCardCircumCalc);
        textCircleResult = findViewById(R.id.textCircleResult);

        btnCalculateCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCircle();
            }
        });

        btnCopyCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyCircleResult();
            }
        });

        btnShareCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareCircleResult();
            }
        });

        btnResetCircumCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateCircle() {
        String radiusStr = inputRadius.getText().toString().trim();
        String diameterStr = inputDiameter.getText().toString().trim();

        double radius = -1;
        double diameter = -1;

        if (!TextUtils.isEmpty(radiusStr)) {
            radius = Double.parseDouble(radiusStr);
        }
        if (!TextUtils.isEmpty(diameterStr)) {
            diameter = Double.parseDouble(diameterStr);
        }

        if (radius <= 0 && diameter <= 0) {
            Toast.makeText(this, "Please enter a valid radius or diameter.", Toast.LENGTH_SHORT).show();
            return;
        }

        // If only diameter is entered, calculate radius
        if (radius <= 0) {
            radius = diameter / 2.0;
        }
        // If only radius is entered, calculate diameter
        if (diameter <= 0) {
            diameter = radius * 2.0;
        }

        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;

        circleResultText = String.format(
                "Radius: %.3f\nDiameter: %.3f\nArea: %.3f\nCircumference: %.3f",
                radius, diameter, area, circumference
        );

        textCircleResult.setText(circleResultText);
        resultCardCircumCalc.setVisibility(View.VISIBLE);
        btnCopyCircle.setVisibility(View.VISIBLE);
        btnShareCircle.setVisibility(View.VISIBLE);
    }

    private void copyCircleResult() {
        if (!TextUtils.isEmpty(circleResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Circle Result", circleResultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareCircleResult() {
        if (!TextUtils.isEmpty(circleResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, circleResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Circle Result"));
        }
    }

    private void resetAll() {
        inputRadius.setText("");
        inputDiameter.setText("");
        resultCardCircumCalc.setVisibility(View.GONE);
        btnCopyCircle.setVisibility(View.GONE);
        btnShareCircle.setVisibility(View.GONE);
        circleResultText = "";
    }
}