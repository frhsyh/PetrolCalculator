package com.example.petrolcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerPetrolType;
    private TextInputEditText etPricePerLiter;
    private TextInputEditText etFuelUsage;
    private RadioGroup rgBudiMadani;
    private RadioButton rbYes, rbNo;
    private Button btnCalculate, btnReset;

    private CardView cardResult;
    private TextView tvTotalCost;
    private TextView tvBudiRebate;
    private TextView tvTotalSaving;
    private TextView tvFinalPayable;

    private View tvRebateLabel;
    private View tvSavingLabel;
    private View tvFinalLabel;
    private View layoutFinalPayable;

    private static final double subsidyAmount = 1.99;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        initViews();
        setupSpinner();
        setupButtons();
        setupBottomNavigation();
    }

    private void initViews() {
        spinnerPetrolType = findViewById(R.id.spinnerPetrolType);
        etPricePerLiter = findViewById(R.id.etPricePerLiter);
        etFuelUsage = findViewById(R.id.etFuelUsage);
        rgBudiMadani = findViewById(R.id.rgBudiMadani);
        rbYes = findViewById(R.id.rbYes);
        rbNo = findViewById(R.id.rbNo);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);

        cardResult = findViewById(R.id.cardResult);
        tvTotalCost = findViewById(R.id.tvTotalCost);
        tvBudiRebate = findViewById(R.id.tvBudiRebate);
        tvTotalSaving = findViewById(R.id.tvTotalSaving);
        tvFinalPayable = findViewById(R.id.tvFinalPayable);

        tvRebateLabel = findViewById(R.id.tvRebateLabel);
        tvSavingLabel = findViewById(R.id.tvSavingLabel);
        tvFinalLabel = findViewById(R.id.tvFinalLabel);
        layoutFinalPayable = findViewById(R.id.layoutFinalPayable);

        cardResult.setVisibility(View.GONE);
    }

    private void setupSpinner() {
        String[] petrolTypes = {"RON95", "RON97", "Diesel"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, petrolTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPetrolType.setAdapter(adapter);
    }

    private void setupButtons() {
        btnCalculate.setOnClickListener(v -> calculateCost());
        btnReset.setOnClickListener(v -> resetForm());
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                // Already on home
                return true;
            } else if (id == R.id.nav_about) {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }

    private void calculateCost() {
        String petrolType = spinnerPetrolType.getSelectedItem().toString();
        String priceStr = etPricePerLiter.getText() != null
                ? etPricePerLiter.getText().toString().trim() : "";
        String usageStr = etFuelUsage.getText() != null
                ? etFuelUsage.getText().toString().trim() : "";

        if (priceStr.isEmpty()) {
            etPricePerLiter.setError("Please enter petrol price per liter");
            etPricePerLiter.requestFocus();
            return;
        }
        if (usageStr.isEmpty()) {
            etFuelUsage.setError("Please enter fuel usage in liters");
            etFuelUsage.requestFocus();
            return;
        }
        if (rgBudiMadani.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select BUDI MADANI eligibility", Toast.LENGTH_SHORT).show();
            return;
        }

        double pricePerLiter, fuelUsage;
        try {
            pricePerLiter = Double.parseDouble(priceStr);
            fuelUsage = Double.parseDouble(usageStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (pricePerLiter <= 0) {
            etPricePerLiter.setError("Price must be greater than 0");
            return;
        }
        if (fuelUsage <= 0) {
            etFuelUsage.setError("Fuel usage must be greater than 0");
            return;
        }

        boolean isBudiEligible = rbYes.isChecked();
        boolean isRON95 = petrolType.equals("RON95");

        double totalPetrolCost = fuelUsage * pricePerLiter;


        double budiRebate = 0;
        double totalSaving = 0;
        double finalPayable = totalPetrolCost;

        if (isBudiEligible && isRON95) {
            budiRebate = fuelUsage * subsidyAmount;
            if (budiRebate > totalPetrolCost) budiRebate = totalPetrolCost;
            totalSaving = totalPetrolCost - budiRebate;
            finalPayable = totalPetrolCost - totalSaving;
        }

        displayResults(totalPetrolCost, budiRebate, totalSaving, finalPayable,
                isBudiEligible, isRON95);
    }

    private void displayResults(double totalCost, double budiRebate, double totalSaving,
                                double finalPayable, boolean isBudiEligible, boolean isRON95) {
        cardResult.setVisibility(View.VISIBLE);
        tvTotalCost.setText(String.format(Locale.getDefault(), "RM %.2f", totalCost));

        if (isBudiEligible && isRON95) {
            tvRebateLabel.setVisibility(View.VISIBLE);
            tvBudiRebate.setVisibility(View.VISIBLE);
            tvSavingLabel.setVisibility(View.VISIBLE);
            tvFinalLabel.setVisibility(View.VISIBLE);
            layoutFinalPayable.setVisibility(View.VISIBLE);

            tvBudiRebate.setText(String.format(Locale.getDefault(), "- RM %.2f", budiRebate));
            tvTotalSaving.setText(String.format(Locale.getDefault(), "RM %.2f", totalSaving));
            tvFinalPayable.setText(String.format(Locale.getDefault(), "RM %.2f", finalPayable));
        } else {
            tvRebateLabel.setVisibility(View.GONE);
            tvSavingLabel.setVisibility(View.GONE);
            tvFinalLabel.setVisibility(View.GONE);
            layoutFinalPayable.setVisibility(View.GONE);

            if (isBudiEligible && !isRON95) {
                Toast.makeText(this,
                        "BUDI MADANI rebate applies to RON95 only.",
                        Toast.LENGTH_LONG).show();
            }
        }

        cardResult.post(() -> cardResult.requestFocus());
    }

    private void resetForm() {
        spinnerPetrolType.setSelection(0);
        etPricePerLiter.setText("");
        etFuelUsage.setText("");
        rgBudiMadani.clearCheck();
        cardResult.setVisibility(View.GONE);
    }

}
