package com.example.roomdb.utils

import android.content.Context
import android.text.TextUtils
import android.util.Patterns
import android.widget.Toast
import org.intellij.lang.annotations.Pattern

fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

fun Any?.checkNullEmptyString(): Boolean {
    return if (this == null)
        true
    else
        TextUtils.isEmpty(this.toString().trim()) || this.equals(null)
}

fun Any?.checkEmailPatten(): Boolean {
    return !Patterns.EMAIL_ADDRESS.matcher(this.toString().trim()).matches()
}