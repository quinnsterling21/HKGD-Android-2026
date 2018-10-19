package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/**
 * Created by johnkennedy on 10/18/18.
 */

public class BodyMeasurementValidatorHipHeight extends TextValidator implements View.OnFocusChangeListener {
    public BodyMeasurementValidatorHipHeight(TextView textView) {
        super(textView);
    }

    @Override
    public boolean validate(TextView textView) {
        try {
            if (TextUtils.isEmpty(textView.getText().toString()) ||
                    textView.getText().toString().equals(".") ||
                    textView.getText().toString().equals(",")) {
                textView.setError("Measurement is required.");
                return false;
            } else if ((Double.parseDouble(textView.getText().toString())) < 1.0d) {
                textView.setError("Value must be greater than 1.");
                return false;
            } else if ((Double.parseDouble(textView.getText().toString())) > 36.0) {
                textView.setError("Value must be smaller.");
                return false;
            } else {
                textView.setError(null);
                return true;
            }
        } catch (NumberFormatException nfe) {
            textView.setError("Value must be a number.");
            return false;
        }
    }

    public void onFocusChange(View textView, boolean hasFocus) {
        if (!hasFocus) {
            validate((TextView) textView);
        }
    }
}
