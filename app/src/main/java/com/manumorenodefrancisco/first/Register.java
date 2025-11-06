package com.manumorenodefrancisco.first;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import org.mindrot.jbcrypt.BCrypt;

import com.google.android.material.textfield.TextInputLayout;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Register extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextInputLayout registerTILuserName = findViewById(R.id.registerTILuserName);
        TextInputLayout registerTILemail = findViewById(R.id.registerTILemail);
        TextInputLayout registerTILpassword = findViewById(R.id.registerTILpassword);
        TextInputLayout registerTILpasswordDoubleCheck = findViewById(R.id.registerTILconfirmation);

        SharedPreferences sharedPref = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = sharedPref.edit();
        FormUtils formUtils = new FormUtils();

        /*String username = String.valueOf(findViewById(R.id.registerTILuserName));
        validarUsername(username);
*/
        Button registerButton = findViewById(R.id.registerButton);
        TextView registerTVRegister = findViewById(R.id.registerTVRegister);
        //TextInputLayout registerTIL = findViewById(R.id.registerTILuserName);
        //EditText username = findViewById(R.id.registerETuserName);
        //String username = String.valueOf(userName.getText());


        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean canContinue = true;
                //Toast toast = Toast.makeText(Register.this, "", Toast.LENGTH_SHORT);
                //Intent intentMain = new Intent(Register.this, MainActivity.class);
                //startActivity(intentMain);

                /*if (isUserNameEmpty(registerTILuserName)) {
                    Toast.makeText(Register.this, "Nombre vacío", Toast.LENGTH_SHORT).show();
                    registerTILuserName.setErrorEnabled(true);
                    registerTILuserName.setError("Nombre vacío");*/
                if (formUtils.isTILEmpty(registerTILuserName)){
                    //Toast.makeText(Register.this, "Nombre vacío", Toast.LENGTH_SHORT).show();
                    registerTILuserName.setErrorEnabled(true);
                    registerTILuserName.setError("Nombre vacío");
                    canContinue = false;
                }
                if (!isEmailCorrect(registerTILemail)) {
                    Toast.makeText(Register.this, "Email incorrecto", Toast.LENGTH_SHORT).show();
                    registerTILemail.setErrorEnabled(true);
                    registerTILemail.setError("Tu email está mal escrito");
                    canContinue=false;
                }
                if (!arePasswordstheSame(registerTILpassword, registerTILpasswordDoubleCheck)) {
                    Toast.makeText(Register.this, "", Toast.LENGTH_SHORT).show();
                    registerTILpasswordDoubleCheck.setErrorEnabled(true);
                    registerTILpasswordDoubleCheck.setError("Las contraseñas no coinciden");
                    canContinue = false;
                }

                if (canContinue) {
                    editor.putString("username", formUtils.getTILText(registerTILuserName));
                    editor.putString("email", formUtils.getTILText(registerTILemail));
                    editor.putString("password", formUtils.generateHashedPassword(formUtils.getTILText(registerTILpassword)));
                    editor.apply();

                    Toast.makeText(Register.this, "REGISTRADO", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Register.this, Login.class);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
    /*¡Tarea: hacer una actividad para registrarse y poder llegar a ella desde el loginTVRegister*/
/*1. Montar el registro como layout
2. Lógica básica ->
- nombre no vacío
- contraseñas coinciden
- email validable
--> SACAR TOAST: "REGISTRADO" */
    public boolean isEmailCorrect(TextInputLayout emailTIL){
        /*if (!correo.endsWith("@gmail.com")){
            System.out.println();
        }*/
        String emailPattern="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern p = Pattern.compile(emailPattern);
        String email = String.valueOf(emailTIL.getEditText().getText());
        Matcher m = p.matcher(email);
        return m.find();
    }

    public boolean arePasswordstheSame(TextInputLayout passwordTIL, TextInputLayout passwordConfirmationTIL){
        String password = String.valueOf(passwordTIL.getEditText().getText());
        String confirmation = String.valueOf(passwordConfirmationTIL.getEditText().getText());
        /*if (password==confirmation){
            return true;}
            return false;*/
        return password.equals(confirmation) && !password.isEmpty();
    }
    /*public boolean isUserNameEmpty(TextInputLayout TILuserName) {
        String username = String.valueOf(TILuserName.getEditText().getText());
        if (username.isEmpty()) {
            return true;
        }
        return false;
    }*/
}
