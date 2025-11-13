package com.example.ozzo

import android.widget.EditText

fun EditText.isTextEmpty(): Boolean {
    return if (this.text.toString().isEmpty()) {
        this.error = "This place needs to be filled up"
        true
    } else {
        this.error = null
        false
    }
}
