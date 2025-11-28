package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText loanAmount;
    private EditText interest;
    private EditText year;
    private EditText month;
    private TextView lEmi;
    private TextView lTenure;
    private TextView lLoanAmount;
    private TextView lInterestPayble;
    private TextView lTotalPayment;

    //Clear button field
    EditText loanAmountEditText;
    EditText interestEditText;
    EditText yearEditText;
    EditText monthEditText;

    //Load Summary field
    Button btnsum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loanAmount = (EditText) findViewById(R.id.loanAmount);
        interest = (EditText) findViewById(R.id.interest);
        year = (EditText) findViewById(R.id.year);
        month = (EditText) findViewById(R.id.month);
        lEmi = (TextView) findViewById(R.id.lEmi);
        lTenure = (TextView) findViewById(R.id.lTenure);
        lLoanAmount = (TextView) findViewById(R.id.lLoanAmount);
        lInterestPayble = (TextView) findViewById(R.id.lInterestPayble);
        lTotalPayment = (TextView) findViewById(R.id.lTotalPayment);

        //ClearButton data
        loanAmountEditText = findViewById(R.id.loanAmount);
        interestEditText = findViewById(R.id.interest);
        yearEditText = findViewById(R.id.year);
        monthEditText = findViewById(R.id.month);



        Button clearButton = findViewById(R.id.btnClear);
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Field that need to be clear
                loanAmountEditText.setText("");
                interestEditText.setText("");
                yearEditText.setText("");
                monthEditText.setText("");
                //FocusTextBox
                loanAmountEditText.requestFocus();
            }
        });

    }
    public void btnsum(View view){


        // Get the values from the EditText fields
        String loanAmountText = loanAmount.getText().toString().trim();
        String interestText = interest.getText().toString().trim();
        String monthText = month.getText().toString().trim();
        String yearText = year.getText().toString().trim();

        // Check if any of the fields are empty, and set default values if they are
        if (TextUtils.isEmpty(loanAmountText)) {
            loanAmountText = "0";
        }

        if (TextUtils.isEmpty(interestText)) {
            interestText = "0";
        }

        if (TextUtils.isEmpty(monthText)) {
            monthText = "0";
        }

        if (TextUtils.isEmpty(yearText)) {
            yearText = "0";
        }

        // Parse the values to double and integers
        double loanAmount1 = Double.parseDouble(loanAmountText);
        double interest1 = Double.parseDouble(interestText);
        int month1 = Integer.parseInt(monthText);
        int year2 = Integer.parseInt(yearText);



//Tenure
            int yearExchange = (year2 * 12) + month1;
//EMI
        double monthlyInterestRate = (interest1 / 100) / 12;
        double power = Math.pow(1 + monthlyInterestRate, yearExchange);
        double emi = (loanAmount1 * monthlyInterestRate * power) / (power - 1);

        // Calculate Total Interest
        double totalInterest = (emi * yearExchange) - loanAmount1;
        double totalPayment2 = loanAmount1 + totalInterest;

        // Display results with proper formatting
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en","IN"));
        String emiText = currencyFormat.format(emi);

        lEmi.setText(emiText);
        lTenure.setText(String.valueOf(yearExchange) + " Months");
        lLoanAmount.setText(currencyFormat.format(loanAmount1));
        lInterestPayble.setText(currencyFormat.format(totalInterest));
        lTotalPayment.setText(currencyFormat.format(totalPayment2));
        }

    }


