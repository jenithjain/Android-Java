package com.example.challengefinal;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private ImageView imgAvatar;
    private Button btnPickImage;
    private EditText edtName, edtEmail, edtPassword, edtRePassword;
    private CheckBox chkAgree;
    private Button btnRegister;
    private Uri pickedImageUri;

    // Activity result launcher for picking image from gallery
    private final ActivityResultLauncher<Intent> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult result) {
                            if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                                Uri uri = result.getData().getData();
                                pickedImageUri = uri;
                                // Set image into ImageView (handle potential IO exceptions)
                                try {
                                    Bitmap bm = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                                    imgAvatar.setImageBitmap(bm);
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // find views
        imgAvatar = findViewById(R.id.imgAvatar);
        btnPickImage = findViewById(R.id.btnPickImage);
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        edtRePassword = findViewById(R.id.edtRePassword);
        chkAgree = findViewById(R.id.chkAgree);
        btnRegister = findViewById(R.id.btnRegister);

        // PICK IMAGE button opens gallery
        btnPickImage.setOnClickListener(v -> {
            Intent pick = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            pick.setType("image/*");
            pickImageLauncher.launch(pick);
        });

        // Only enable Register when checkbox is checked
        chkAgree.setOnCheckedChangeListener((buttonView, isChecked) -> {
            btnRegister.setEnabled(isChecked);
        });

        // Register button click: validate fields
        btnRegister.setOnClickListener(v -> {
            // Clear previous errors
            edtName.setError(null);
            edtEmail.setError(null);
            edtPassword.setError(null);
            edtRePassword.setError(null);

            boolean ok = true;

            String name = edtName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String rePass = edtRePassword.getText().toString();

            if (name.isEmpty()) {
                edtName.setError("Please enter name");
                ok = false;
            }

            if (email.isEmpty()) {
                edtEmail.setError("Please enter email");
                ok = false;
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Enter a valid email");
                ok = false;
            }

            if (password.isEmpty()) {
                edtPassword.setError("Please enter password");
                ok = false;
            } else if (password.length() < 6) {
                edtPassword.setError("Password too short (min 6)");
                ok = false;
            }

            if (rePass.isEmpty()) {
                edtRePassword.setError("Please re-enter password");
                ok = false;
            } else if (!rePass.equals(password)) {
                edtRePassword.setError("Passwords do not match");
                ok = false;
            }

            // ensure checkbox is checked (button disabled otherwise, but double-check)
            if (!chkAgree.isChecked()) {
                // show snackbar warning
                Snackbar.make(findViewById(android.R.id.content), "You must accept the license agreement", Snackbar.LENGTH_SHORT).show();
                ok = false;
            }

            if (!ok) {
                Snackbar.make(findViewById(android.R.id.content), "Please correct the highlighted fields", Snackbar.LENGTH_SHORT).show();
                return;
            }

            Snackbar.make(findViewById(android.R.id.content), "Registration successful", Snackbar.LENGTH_LONG).show();

            edtName.setText("");
            edtEmail.setText("");
            edtPassword.setText("");
            edtRePassword.setText("");
            chkAgree.setChecked(false);
            imgAvatar.setImageResource(R.drawable.ic_person_placeholder); // reset to placeholder
            pickedImageUri = null;
        });
    }
}
