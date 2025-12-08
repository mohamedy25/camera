package com.example.camera;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Button btnTake, btnGo;
    private EditText nameTxt, addressTxt;
    private Spinner ageSpinner;
    private RadioGroup genderGroup;
    private RadioButton male, female;
    private Bitmap capturedImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnTake = findViewById(R.id.button);
        btnGo = findViewById(R.id.button3);
        nameTxt = findViewById(R.id.editTextText);
        addressTxt = findViewById(R.id.editTextText2);
        ageSpinner = findViewById(R.id.spinner2);
        genderGroup = findViewById(R.id.genderGroup);
        male = findViewById(R.id.male);
        female = findViewById(R.id.female);

        ArrayList<String> ages = new ArrayList<>();
        for (int i = 1; i <= 35; i++) {
            ages.add(String.valueOf(i));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ages);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ageSpinner.setAdapter(adapter);

        btnTake.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, 0);
        });

        btnGo.setOnClickListener(v -> {
            String name = nameTxt.getText().toString();
            String address = addressTxt.getText().toString();
            String age = ageSpinner.getSelectedItem().toString();
            String gender = male.isChecked() ? "Male" : "Female";

            Intent intent = new Intent(MainActivity.this, photo.class);
            intent.putExtra("name", name);
            intent.putExtra("address", address);
            intent.putExtra("age", age);
            intent.putExtra("gender", gender);

            if (capturedImage != null) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                capturedImage.compress(Bitmap.CompressFormat.PNG, 100, stream);
                byte[] imageBytes = stream.toByteArray();
                intent.putExtra("image", imageBytes);
            }

            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 0 && resultCode == RESULT_OK && data != null) {
            capturedImage = (Bitmap) data.getExtras().get("data");
        }
    }
}
