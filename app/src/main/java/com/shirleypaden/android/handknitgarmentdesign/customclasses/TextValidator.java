package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/**
 * Created by johnkennedy on 12/19/17.
 */

public abstract class TextValidator implements TextWatcher {
    private final TextView textView;

    public TextValidator(TextView textView) {
        this.textView = textView;
    }

    public abstract boolean validate(TextView textView);

    @Override
    public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
        /* Don't need this one */
    }

    @Override
    public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
        /* Don't need this one */
    }

    @Override
    public void afterTextChanged(Editable editable) {
        //String text = textView.getText().toString();
        validate(textView);
    }
}
