package com.example.myapplication

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class make_call_activity : AppCompatActivity() {

    lateinit var phoneEdt: EditText
    lateinit var callBtn: Button
    val Call_PERMISSION_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_make_call)
        phoneEdt = findViewById(R.id.idEdtPhone)
        callBtn = findViewById(R.id.idBtnCall)
        callBtn.setOnClickListener {
            if (checkPermission()) {
                makeCall()
            } else {
                requestPermission()
            }
        }
    }

    fun checkPermission(): Boolean {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CALL_PHONE),
            Call_PERMISSION_CODE
        )
    }

    private fun makeCall() {
        val phoneNumber = phoneEdt.text.toString()
        val intent = Intent(Intent.ACTION_CALL)

        // Set the phone number to the intent data
        intent.data = Uri.parse("tel:$phoneNumber")

        // Start the activity to make the call
        startActivity(intent)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == Call_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                makeCall()
            }
        }
    }
}
