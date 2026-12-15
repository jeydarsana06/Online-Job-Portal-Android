package com.example.onlinejobportal;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare UI components
    EditText etName, etEmail, etMobile;
    EditText etQualification, etSkills;

    Spinner spExperience;

    Button btnSubmit, btnClear;

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etQualification = findViewById(R.id.etQualification);
        etSkills = findViewById(R.id.etSkills);

        spExperience = findViewById(R.id.spExperience);

        btnSubmit = findViewById(R.id.btnSubmit);
        btnClear = findViewById(R.id.btnClear);

        tvResult = findViewById(R.id.tvResult);

        // Experience level dropdown options
        String[] experienceLevels = {
                "Select Experience Level",
                "Fresher",
                "0-2 Years",
                "2-5 Years",
                "5+ Years"
        };

        // Create ArrayAdapter for Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                experienceLevels
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spExperience.setAdapter(adapter);

        // Submit button click event
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitForm();
            }
        });

        // Clear button click event
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearForm();
            }
        });
    }

    // Method to validate and submit registration
    private void submitForm() {

        // Get values from input fields
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String qualification = etQualification.getText().toString().trim();
        String skills = etSkills.getText().toString().trim();

        String experience = spExperience.getSelectedItem().toString();

        // Validate name
        if (name.isEmpty()) {
            etName.setError("Please enter your name");
            etName.requestFocus();
            return;
        }

        // Validate email
        if (email.isEmpty()) {
            etEmail.setError("Please enter your email");
            etEmail.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email address");
            etEmail.requestFocus();
            return;
        }

        // Validate mobile number
        if (!mobile.matches("[0-9]{10}")) {
            etMobile.setError("Enter a valid 10-digit mobile number");
            etMobile.requestFocus();
            return;
        }

        // Validate educational qualification
        if (qualification.isEmpty()) {
            etQualification.setError("Enter your qualification");
            etQualification.requestFocus();
            return;
        }

        // Validate technical skills
        if (skills.isEmpty()) {
            etSkills.setError("Enter your technical skills");
            etSkills.requestFocus();
            return;
        }

        // Validate experience level
        if (spExperience.getSelectedItemPosition() == 0) {
            Toast.makeText(
                    MainActivity.this,
                    "Please select your experience level",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        // Prepare applicant details
        String result =
                "REGISTRATION SUCCESSFUL!\n\n" +
                        "APPLICANT DETAILS\n\n" +
                        "Name: " + name + "\n\n" +
                        "Email ID: " + email + "\n\n" +
                        "Mobile Number: " + mobile + "\n\n" +
                        "Educational Qualification: " + qualification + "\n\n" +
                        "Technical Skills: " + skills + "\n\n" +
                        "Experience Level: " + experience;

        // Display applicant details
        tvResult.setText(result);
        tvResult.setVisibility(View.VISIBLE);

        // Display success message
        Toast.makeText(
                MainActivity.this,
                "Registration submitted successfully!",
                Toast.LENGTH_LONG
        ).show();
    }

    // Method to clear all input fields
    private void clearForm() {

        etName.setText("");
        etEmail.setText("");
        etMobile.setText("");
        etQualification.setText("");
        etSkills.setText("");

        spExperience.setSelection(0);

        tvResult.setText("");
        tvResult.setVisibility(View.GONE);

        etName.requestFocus();

        Toast.makeText(
                MainActivity.this,
                "Form cleared successfully",
                Toast.LENGTH_SHORT
        ).show();
    }
}
