package com.example.styczen2024zp1;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;

import java.io.IOException;
import java.io.InputStream;

public class MainActivity extends Activity {

    private EditText numberInput;
    private EditText firstNameInput;
    private EditText lastNameInput;
    private RadioGroup eyeColorGroup;
    private ImageView personImage;
    private ImageView fingerprintImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_main);

        numberInput = findViewById(R.id.numberInput);
        firstNameInput = findViewById(R.id.firstNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        eyeColorGroup = findViewById(R.id.eyeColorGroup);
        personImage = findViewById(R.id.personImage);
        fingerprintImage = findViewById(R.id.fingerprintImage);

        Button okButton = findViewById(R.id.okButton);

        numberInput.setOnFocusChangeListener((view, hasFocus) -> {
            if (!hasFocus) {
                updateImages();
            }
        });

        okButton.setOnClickListener(view -> showData());
    }

    private void updateImages() {
        String number = numberInput.getText().toString().trim();

        showImage(number + "-zdjecie.jpg", personImage);
        showImage(number + "-odcisk.jpg", fingerprintImage);
    }

    private void showImage(String fileName, ImageView imageView) {
        imageView.setImageDrawable(null);

        if (fileName.equals("-zdjecie.jpg") ||
                fileName.equals("-odcisk.jpg")) {
            return;
        }

        try (InputStream stream = getAssets().open(fileName)) {
            imageView.setImageBitmap(BitmapFactory.decodeStream(stream));
        } catch (IOException e) {
            imageView.setImageDrawable(null);
        }
    }

    private void showData() {
        String firstName = firstNameInput.getText().toString().trim();
        String lastName = lastNameInput.getText().toString().trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setMessage("Wprowadź dane")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        int selectedId = eyeColorGroup.getCheckedRadioButtonId();

        String eyeColor;

        if (selectedId == R.id.greenOption) {
            eyeColor = "zielone";
        } else if (selectedId == R.id.hazelOption) {
            eyeColor = "piwne";
        } else {
            eyeColor = "niebieskie";
        }

        String message = firstName + " " + lastName
                + " kolor oczu " + eyeColor;

        new AlertDialog.Builder(this)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
