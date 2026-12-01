package com.example.sharedprefapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtPhone;
    CheckBox chkRemember;
    Button btnSave, btnLoad, btnClear;
    TextView txtResult;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        chkRemember = findViewById(R.id.chkRemember);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);
        btnClear = findViewById(R.id.btnClear);
        txtResult = findViewById(R.id.txtResult);

        sharedPreferences = getSharedPreferences("user_data", MODE_PRIVATE);

        showSavedData();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();
                String phone = edtPhone.getText().toString().trim();
                boolean remember = chkRemember.isChecked();

                if (name.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(MainActivity.this, "لطفا نام و شماره را وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("name", name);
                editor.putString("phone", phone);
                editor.putBoolean("remember", remember);
                editor.apply();

                Toast.makeText(MainActivity.this, "اطلاعات با موفقیت ذخیره شد", Toast.LENGTH_SHORT).show();
                showSavedData();
            }
        });

        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSavedData();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                edtName.setText("");
                edtPhone.setText("");
                chkRemember.setChecked(false);
                txtResult.setText("اطلاعات پاک شد");
                Toast.makeText(MainActivity.this, "همه اطلاعات حذف شدند", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSavedData() {
        String name = sharedPreferences.getString("name", "");
        String phone = sharedPreferences.getString("phone", "");
        boolean remember = sharedPreferences.getBoolean("remember", false);

        if (name.isEmpty() && phone.isEmpty()) {
            txtResult.setText("اطلاعاتی ذخیره نشده است");
        } else {
            String status = remember ? "بله" : "خیر";
            txtResult.setText("نام: " + name + "\nشماره: " + phone + "\nبه خاطر سپرده شود: " + status);
            if (remember) {
                edtName.setText(name);
                edtPhone.setText(phone);
                chkRemember.setChecked(true);
            }
        }
    }
}
