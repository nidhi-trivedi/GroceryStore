package com.example.niket.grocerystore.Activities;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;

import com.example.niket.grocerystore.Commons;
import com.example.niket.grocerystore.ItemsPOJO.Categories_POJO;
import com.example.niket.grocerystore.ItemsPOJO.Category_Items_POJO;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import com.example.niket.grocerystore.HelperClass.SelectImageHelper;
import com.example.niket.grocerystore.POJO_Class.MyPojo;
import com.example.niket.grocerystore.R;
import com.example.niket.grocerystore.databinding.ActivityRegisterBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

public class Register extends AppCompatActivity {

    ActivityRegisterBinding activityRegisterBinding;
    ProgressDialog dialog;
    SelectImageHelper helper;

    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference, databaseReferenceForBanner, databaseReferenceForCartStatus;

    StorageReference storageReference;

    MyPojo myPojo;

    String emailPattern, mobilePattern, passwordPattern;
    private final String DEFAULT_IMAGE_URL = "https://firebasestorage.googleapis.com/v0/b/grocerystore-7a9a1.appspot.com/o/ProfileImages%2Fdefault_user.png?alt=media";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        emailPattern = "^([_A-Za-z0-9-.]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,4})$";

        mobilePattern = "^([0-9]{10})$";
        passwordPattern = "^([a-zA-Z0-9@#$%^&+=]{6,15})$";

        activityRegisterBinding = DataBindingUtil.setContentView(this, R.layout.activity_register);
        
        firebaseDatabase = FirebaseDatabase.getInstance();
        helper = new SelectImageHelper(this, activityRegisterBinding.circular);

        FirebaseStorage storage = FirebaseStorage.getInstance();
        storageReference = storage.getReference();

        dialog = new ProgressDialog(this);
        dialog.setTitle("Please wait.....");
        dialog.setMessage("Registering data...");
        dialog.setCanceledOnTouchOutside(false);

        activityRegisterBinding.circular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                helper.selectImageOption();
            }
        });

        activityRegisterBinding.editTextDOB.setFocusable(false);
        activityRegisterBinding.editTextDOB.setClickable(true);
        activityRegisterBinding.editTextDOB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar cal = Calendar.getInstance();
                int day = cal.get(Calendar.DAY_OF_MONTH);
                int month = cal.get(Calendar.MONTH);
                int year = cal.get(Calendar.YEAR);

                DatePickerDialog datePickerDialog = new DatePickerDialog(Register.this, 
                    android.R.style.Theme_DeviceDefault_Dialog_Alert, (datePicker, year1, month1, day1) -> {
                        String dob = day1 + "/" + (month1 + 1) + "/" + year1;
                        activityRegisterBinding.editTextDOB.setText(dob);
                    }, year, month, day);
                datePickerDialog.show();
            }
        });

        activityRegisterBinding.register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Uri file = helper.getURI_FOR_SELECTED_IMAGE();

                if (validateForm()) {
                    dialog.show();
                    final String mobile = activityRegisterBinding.editTextMobile.getText().toString().trim();
                    databaseReference = firebaseDatabase.getReference("data").child("users");
                    databaseReferenceForCartStatus = databaseReference.child(mobile).child("cartStatus").child("totalCount");

                    if (file == null) {
                        // No image selected, use default
                        saveUserToDatabase(mobile, DEFAULT_IMAGE_URL);
                        return;
                    }

                    final StorageReference photoRef = storageReference.child("ProfileImages/" + mobile + ".jpg");

                    UploadTask uploadTask = photoRef.putFile(file);
                    uploadTask.continueWithTask(task -> {
                        if (!task.isSuccessful()) {
                            throw Objects.requireNonNull(task.getException());
                        }
                        return photoRef.getDownloadUrl();
                    }).addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            String downloadUrl = task.getResult().toString();
                            saveUserToDatabase(mobile, downloadUrl);
                        } else {
                            // If upload fails (e.g. 404/Upgrade issue), don't block the user
                            // Just use the default image and proceed
                            Log.e("Register", "Upload failed, using default image. Error: " + task.getException().getMessage());
                            Toast.makeText(Register.this, "Image upload skipped (Storage not ready).", Toast.LENGTH_SHORT).show();
                            saveUserToDatabase(mobile, DEFAULT_IMAGE_URL);
                        }
                    });
                }
            }
        });
    }

    private boolean validateForm() {
        boolean valid = true;
        if (!activityRegisterBinding.editTextEmail.getText().toString().matches(emailPattern)) {
            activityRegisterBinding.editTextEmail.setError("Invalid email");
            valid = false;
        }
        if (!activityRegisterBinding.editTextMobile.getText().toString().matches(mobilePattern)) {
            activityRegisterBinding.editTextMobile.setError("Mobile must be 10 digits");
            valid = false;
        }
        if (TextUtils.isEmpty(activityRegisterBinding.editTextPassword.getText().toString()) || 
            activityRegisterBinding.editTextPassword.length() < 6) {
            activityRegisterBinding.editTextPassword.setError("Minimum 6 characters");
            valid = false;
        }
        if (!activityRegisterBinding.cpassword.getText().toString().equals(activityRegisterBinding.editTextPassword.getText().toString())) {
            activityRegisterBinding.cpassword.setError("Passwords do not match");
            valid = false;
        }
        return valid;
    }

    private void saveUserToDatabase(String mobile, String imageUrl) {
        myPojo = new MyPojo();
        myPojo.setID(databaseReference.push().getKey());
        myPojo.setImage_URL(imageUrl);
        myPojo.setName(activityRegisterBinding.editTextName.getText().toString());
        myPojo.setDOB(activityRegisterBinding.editTextDOB.getText().toString());
        myPojo.setMobile(mobile);
        myPojo.setEmail(activityRegisterBinding.editTextEmail.getText().toString());
        myPojo.setPassword(activityRegisterBinding.editTextPassword.getText().toString());

        databaseReference.child(mobile).setValue(myPojo).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                databaseReferenceForCartStatus.setValue(0);
                insertHomePageData();
                insertCategoryWiseData();
                insertSearchData();
                dialog.dismiss();
                Toast.makeText(Register.this, "Register Successful", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Register.this, Login.class));
                finish();
            } else {
                dialog.dismiss();
                Toast.makeText(Register.this, "Database Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent result) {
        super.onActivityResult(requestCode, resultCode, result);
        helper.handleResult(requestCode, resultCode, result);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        helper.handleGrantedPermisson(requestCode, grantResults);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    private void insertHomePageData() {
        Commons commons = new Commons();
        writeItemsToDb(commons.getAtaAndOtherFlours());
        writeItemsToDb(commons.getDryFruitsDetails());
        writeItemsToDb(commons.getPulses());
        writeItemsToDb(commons.getRiceAndGrains());
        writeItemsToDb(commons.getSpices());
    }

    private void writeItemsToDb(ArrayList<Category_Items_POJO> list) {
        for (Category_Items_POJO item : list) {
            databaseReference.child(myPojo.getMobile()).child("items").child(item.getCategoryName()).child(item.getItemName()).setValue(item);
        }
    }

    private void insertSearchData() {
        ArrayList<Category_Items_POJO> list = new Commons().getSearchData();
        for (Category_Items_POJO item : list) {
            databaseReference.child(myPojo.getMobile()).child("search").child("products").child(item.getItemName()).setValue(item);
        }
    }

    private void insertCategoryWiseData() {
        Commons commons = new Commons();
        writeCategoryData(commons.getAtaAndOtherFlours());
        writeCategoryData(commons.getDryFruitsDetails());
        writeCategoryData(commons.getPulses());
        writeCategoryData(commons.getRiceAndGrains());
        writeCategoryData(commons.getSpices());
    }

    private void writeCategoryData(ArrayList<Category_Items_POJO> list) {
        for (Category_Items_POJO item : list) {
            databaseReference.child(myPojo.getMobile()).child("products").child(item.getCategoryName()).child(item.getItemCatName()).child(item.getItemName()).setValue(item);
        }
    }
}
