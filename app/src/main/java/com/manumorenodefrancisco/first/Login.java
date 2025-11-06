package com.manumorenodefrancisco.first;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

public class Login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button loginButton = findViewById(R.id.loginButton);
        TextView loginTVRegister = findViewById(R.id.loginTVRegister);
        TextInputLayout loginUserNameTIL = findViewById(R.id.loginTILuserName);
        TextInputLayout loginPasswordTIL = findViewById(R.id.loginTILpassword);
        FormUtils formUtils = new FormUtils();

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(this);
        String hashedPassword = sharedPref.getString("password", "");
        String savedUsername = sharedPref.getString("username", ""); // 🟢 añadido
        Log.d("hashedPassword", hashedPassword);

        if (savedUsername.isEmpty() || hashedPassword.isEmpty()) {
            Intent intentRegister = new Intent(Login.this, Register.class);
            startActivity(intentRegister);
            finish();
            return;
        }

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean canContinue = true;
                if (formUtils.isTILEmpty(loginUserNameTIL)) {
                    loginUserNameTIL.setErrorEnabled(true);
                    loginUserNameTIL.setError("Necesitas acceder con un nombre de usuario.");
                    canContinue = false;
                }
                if (formUtils.isTILEmpty(loginPasswordTIL)) {
                    loginPasswordTIL.setErrorEnabled(true);
                    loginPasswordTIL.setError("La contraseña está vacía.");
                    canContinue = false;
                }
                else if (!formUtils.getTILText(loginUserNameTIL).equals(savedUsername)) { // 🟢 añadido
                    loginUserNameTIL.setErrorEnabled(true);
                    loginUserNameTIL.setError("Usuario no encontrado.");
                    canContinue = false;
                }
                else if (!formUtils.checkPassword(formUtils.getTILText(loginPasswordTIL), hashedPassword)) { // 🟢 añadido
                    loginPasswordTIL.setErrorEnabled(true);
                    loginPasswordTIL.setError("La contraseña es incorrecta.");
                    canContinue = false;
                }

                if (canContinue) {
                    // bundle
                    Intent intentMain = new Intent(Login.this, MainActivity.class);
                    intentMain.putExtra("username", formUtils.getTILText(loginUserNameTIL));
                    startActivity(intentMain);
                    finish();
                }
            }
        });
        /* public boolean isUserNameEmpty(TextInputLayout TILuserName) {
        String username = String.valueOf(TILuserName.getEditText().getText());
        if (username.isEmpty()) {
            return true;
        }
        return false;*/

        loginTVRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentRegister = new Intent(Login.this, Register.class);
                startActivity(intentRegister);
            }
        });

    }
}


/*Tarea: hacer una actividad para registrarse y poder llegar a ella desde el loginTVRegister*/
/*1. Montar el registro como layout
2. Lógica básica ->
- nombre no vacío
- contraseñas coinciden
- email validable
--> SACAR TOAST: "REGISTRADO" */
