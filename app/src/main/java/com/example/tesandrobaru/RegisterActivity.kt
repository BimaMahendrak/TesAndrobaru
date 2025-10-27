package com.example.tesandrobaru

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.inputmethod.InputBinding
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tesandrobaru.databinding.ActivityRegisterBinding
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        auth = FirebaseAuth.getInstance()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        btnback()
        btnlogin()
        btnregister()
    }
    fun btnback(){
        val btnback = findViewById<ImageView>(R.id.btn_back)
        btnback.setOnClickListener{
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
    fun btnlogin(){
        val btnlogin = findViewById<TextView>(R.id.btn_login)
        btnlogin.setOnClickListener{
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
    fun btnregister(){
        binding.btnRegister.setOnClickListener {
            var email = binding.email.text.toString()
            var password = binding.password.text.toString()
            var confirm = binding.confirmPassword.text.toString()

            if (email.isEmpty()){
                binding.email.error = "Email Harus Diisi"
                binding.email.requestFocus()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.email.error = "Email Tidak Valid"
                binding.email.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty()){
                binding.password.error = "Password Harus Diisi"
                binding.password.requestFocus()
                return@setOnClickListener
            }

            if (password.length <6){
                binding.password.error = "Password Minimal 6 Karakter"
                binding.password.requestFocus()
                return@setOnClickListener
            }

            if (password != confirm){
                binding.confirmPassword.error = "Password Tidak Sama"
                binding.confirmPassword.requestFocus()
                return@setOnClickListener
            }

            createDataUser(email, password)
        }
    }

    private fun createDataUser(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) {
                if (it.isSuccessful) {
                    Toast.makeText(this, "Register Berhasil", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "${it.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}




