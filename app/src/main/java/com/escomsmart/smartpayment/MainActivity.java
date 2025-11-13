package com.escomsmart.smartpayment;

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

    private EditText inputConsumption, inputRate;
    private AppCompatButton btnCalculateWaterCalc, btnCopyWaterCalc, btnShareWaterCalc, btnResetWaterCalc;
    private CardView resultCardWaterCalc;
    private TextView textWaterCalcResult;
    private String waterCalcResultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputConsumption = findViewById(R.id.inputConsumption);
        inputRate = findViewById(R.id.inputRate);
        btnCalculateWaterCalc = findViewById(R.id.btnCalculateWaterCalc);
        btnCopyWaterCalc = findViewById(R.id.btnCopyWaterCalc);
        btnShareWaterCalc = findViewById(R.id.btnShareWaterCalc);
        btnResetWaterCalc = findViewById(R.id.btnResetWaterCalc);
        resultCardWaterCalc = findViewById(R.id.resultCardWaterCalc);
        textWaterCalcResult = findViewById(R.id.textWaterCalcResult);

        btnCalculateWaterCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateWaterBill();
            }
        });

        btnCopyWaterCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyWaterCalcResult();
            }
        });

        btnShareWaterCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareWaterCalcResult();
            }
        });

        btnResetWaterCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateWaterBill() {
        String consStr = inputConsumption.getText().toString().trim();
        String rateStr = inputRate.getText().toString().trim();

        if (TextUtils.isEmpty(consStr) || TextUtils.isEmpty(rateStr)) {
            Toast.makeText(this, "Enter consumption and rate.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double consumption = Double.parseDouble(consStr);
            double rate = Double.parseDouble(rateStr);

            double bill = consumption * rate;
            waterCalcResultText = String.format("Water Bill: ₹%.2f\n(Consumption: %.2f units × Rate: ₹%.2f/unit)", bill, consumption, rate);
            textWaterCalcResult.setText(waterCalcResultText);

            resultCardWaterCalc.setVisibility(View.VISIBLE);
            btnCopyWaterCalc.setVisibility(View.VISIBLE);
            btnShareWaterCalc.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid value entered.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyWaterCalcResult() {
        if (!TextUtils.isEmpty(waterCalcResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("WaterCalc Result", waterCalcResultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareWaterCalcResult() {
        if (!TextUtils.isEmpty(waterCalcResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, waterCalcResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Water Bill"));
        }
    }

    private void resetAll() {
        inputConsumption.setText("");
        inputRate.setText("");
        resultCardWaterCalc.setVisibility(View.GONE);
        btnCopyWaterCalc.setVisibility(View.GONE);
        btnShareWaterCalc.setVisibility(View.GONE);
        waterCalcResultText = "";
    }
}