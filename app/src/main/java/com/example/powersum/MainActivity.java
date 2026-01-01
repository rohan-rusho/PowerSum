package com.example.powersum;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNumber, editTextExponent;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumber = findViewById(R.id.editTextNumber);
        editTextExponent = findViewById(R.id.editTextExponent);
        btnCalculate = findViewById(R.id.btnCalculatePowerSum);
        btnCopy = findViewById(R.id.btnCopyPowerSum);
        btnShare = findViewById(R.id.btnSharePowerSum);
        btnReset = findViewById(R.id.btnResetPowerSum);
        resultCard = findViewById(R.id.resultCardPowerSum);
        textResult = findViewById(R.id.textPowerSumResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Results will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculatePowerSum());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculatePowerSum() {
        String numStr = editTextNumber.getText().toString().trim();
        String expStr = editTextExponent.getText().toString().trim();

        if (numStr.isEmpty() || expStr.isEmpty()) {
            Toast.makeText(this, "Enter both number and exponent.", Toast.LENGTH_SHORT).show();
            return;
        }

        int num, exp;
        try {
            num = Integer.parseInt(numStr.replaceAll("[^0-9\\-]", ""));
            exp = Integer.parseInt(expStr.replaceAll("[^0-9\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid whole numbers.", Toast.LENGTH_SHORT).show();
            return;
        }
        if(exp < 0) {
            Toast.makeText(this, "Exponent must be non-negative.", Toast.LENGTH_SHORT).show();
            return;
        }

        BigInteger powerVal = BigInteger.valueOf(num).pow(exp);
        String powerStr = powerVal.toString();

        int sumDigits = 0;
        for (char ch : powerStr.replace("-", "").toCharArray()) {
            sumDigits += Character.getNumericValue(ch);
        }

        resultText = "Power value = " + powerStr + "\nDigit sum = " + sumDigits;
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PowerSum Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextNumber.setText("");
        editTextExponent.setText("");
        resultText = "";
        textResult.setText("Results will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}