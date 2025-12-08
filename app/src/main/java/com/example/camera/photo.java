package com.example.camera;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class photo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo);

        ImageView imageView = findViewById(R.id.resultPic);
        TextView nameView = findViewById(R.id.nameView);
        TextView addressView = findViewById(R.id.addressView);
        TextView ageView = findViewById(R.id.ageView);
        TextView genderView = findViewById(R.id.genderView);
        Button backBtn = findViewById(R.id.backBtn);

        String name = getIntent().getStringExtra("name");
        String address = getIntent().getStringExtra("address");
        String age = getIntent().getStringExtra("age");
        String gender = getIntent().getStringExtra("gender");
        byte[] imageBytes = getIntent().getByteArrayExtra("image");

        nameView.setText("Name: " + name);
        addressView.setText("Address: " + address);
        ageView.setText("Age: " + age);
        genderView.setText("Gender: " + gender);

        if (imageBytes != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            imageView.setImageBitmap(bitmap);
        }

        backBtn.setOnClickListener(v -> {
            Intent intent = new Intent(photo.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
