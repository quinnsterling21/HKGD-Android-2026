package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/**
 * Created by johnkennedy on 6/23/18.
 */

public class BodyMeasurementValidatorSelvedge extends TextValidator implements View.OnFocusChangeListener {
    public BodyMeasurementValidatorSelvedge(TextView textView) {
        super(textView);
    }

    @Override
    public boolean validate(TextView textView) {
        try {
            if (TextUtils.isEmpty(textView.getText().toString())) {
                textView.setError("Measurement is required.");
                return false;
            } else if ((int) (Double.parseDouble(textView.getText().toString())) < 0) {
                textView.setError("Value must not be less than zero.");
                return false;
            } else if ((int) (Double.parseDouble(textView.getText().toString())) > 4) {
                textView.setError("Value must be smaller.");
                return false;
            } else if (((int) (Double.parseDouble(textView.getText().toString())) % 2) != 0) {
                textView.setError("Value must be an even number.");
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
