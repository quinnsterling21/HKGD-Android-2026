package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/**
 * Created by johnkennedy on 12/19/17.
 */

public class BodyMeasurementValidatorEase extends TextValidator implements View.OnFocusChangeListener {
    public BodyMeasurementValidatorEase(TextView textViewEase, TextView textViewMain) {
        super(textViewEase);
    }

    @Override
    public boolean validate(TextView textViewEase) {
        if (TextUtils.isEmpty(textViewEase.getText().toString())) {
            // Set a default value of 0 if the user leave the Ease measurement blank
            //textView.setText("0");
            textViewEase.setError("Measurement is required.");
            return false;
        } else if (Double.parseDouble(textViewEase.getText().toString()) < 0d) {
            textViewEase.setError("Measurement must be greater than or equal to zero.");
            return false;
        } else {
            textViewEase.setError(null);
            return true;
        }
    }

    public void onFocusChange(View textViewEase, boolean hasFocus) {
        if (!hasFocus) {
            validate((TextView) textViewEase);
        }
    }
}
