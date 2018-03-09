package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/**
 * Created by johnkennedy on 12/19/17.
 */

public class BodyMeasurementValidatorEase extends TextValidator implements View.OnFocusChangeListener {
    public BodyMeasurementValidatorEase(TextView textView) {
        super(textView);
    }

    @Override
    public boolean validate(TextView textView) {
        if (TextUtils.isEmpty(textView.getText().toString())) {
            // Set a default value of 0 if the user leave the Ease measurement blank
            //textView.setText("0");
            textView.setError("Measurement is required.");
            return false;
        } else if (Double.parseDouble(textView.getText().toString()) < 0d) {
            textView.setError("Measurement must be greater than or equal to zero.");
            return false;
        } else {
            textView.setError(null);
            return true;
        }
    }

    public void onFocusChange(View textView, boolean hasFocus) {
        if (!hasFocus) {
            validate((TextView) textView);
        }
    }
}
