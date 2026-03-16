package com.example.niket.grocerystore.Activities;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.example.niket.grocerystore.POJO_Class.MyPojo;
import com.example.niket.grocerystore.R;
import com.example.niket.grocerystore.databinding.ActivityLoginBinding;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Login extends AppCompatActivity {

    ActivityLoginBinding activityLoginBinding;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;
    SharedPreferences sharedPreferences;

    MyPojo myPojo;
    ProgressDialog dialog;

    String mobilePattern, passwordPattern;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        activityLoginBinding = DataBindingUtil.setContentView(this, R.layout.activity_login);

        mobilePattern = "^([0-9]{10,10})$";
        passwordPattern = "^([a-zA-Z0-9@#$%^&+=]{6,15})$";

        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference("data").child("users");
        
        dialog = new ProgressDialog(this);
        dialog.setTitle("Please wait....");
        dialog.setMessage("Verifying user");
        dialog.setCanceledOnTouchOutside(false);

        sharedPreferences = getSharedPreferences("save", 0);

        if (sharedPreferences.getBoolean("status", false)) {
            Intent intent = new Intent(Login.this, HomePage.class);
            startActivity(intent);
            finish();
        }

        activityLoginBinding.Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Login.this, Register.class);
                startActivity(intent);
            }
        });

        activityLoginBinding.login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final String mobile = activityLoginBinding.Mobile.getText().toString();
                final String password = activityLoginBinding.editTextPassword.getText().toString();

                if (TextUtils.isEmpty(mobile) || TextUtils.isEmpty(password)) {
                    Toast.makeText(Login.this, "Both fields are mandatory", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!mobile.matches(mobilePattern)) {
                    activityLoginBinding.Mobile.setError("Mobile must be 10 digits");
                    return;
                }

                dialog.show();

                // Use single value event for login to avoid unnecessary background updates
                databaseReference.child(mobile).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        if (dataSnapshot.exists()) {
                            myPojo = dataSnapshot.getValue(MyPojo.class);
                            
                            if (myPojo != null && password.equals(myPojo.getPassword())) {
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putBoolean("status", true);
                                editor.putString("senderID", myPojo.getID());
                                editor.putString("senderName", myPojo.getName());
                                editor.putString("userMobile", myPojo.getMobile());
                                editor.putString("userEmail", myPojo.getEmail());
                                editor.apply();

                                dialog.dismiss();
                                Intent intent = new Intent(Login.this, HomePage.class);
                                startActivity(intent);
                                finish();
                            } else {
                                dialog.dismiss();
                                Toast.makeText(Login.this, "Invalid Password", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            dialog.dismiss();
                            Toast.makeText(Login.this, "User not registered", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError databaseError) {
                        dialog.dismiss();
                        Log.e("Login", "Database Error: " + databaseError.getMessage());
                        Toast.makeText(Login.this, "Database Error: " + databaseError.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
            }
        });
    }

    public static boolean isConnectingToInternet(Context context) {
        ConnectivityManager connectivity = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivity != null) {
            NetworkInfo info = connectivity.getActiveNetworkInfo();
            return info != null && info.isConnected();
        }
        return false;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
