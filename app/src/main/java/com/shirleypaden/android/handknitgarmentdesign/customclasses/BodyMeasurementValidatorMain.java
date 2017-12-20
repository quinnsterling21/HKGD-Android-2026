package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/**
 * Created by johnkennedy on 12/19/17.
 */

public class BodyMeasurementValidatorMain extends TextValidator implements View.OnFocusChangeListener {
    public BodyMeasurementValidatorMain(TextView textView) {
        super(textView);
    }

    @Override
    public boolean validate(TextView textView) {
        if (TextUtils.isEmpty(textView.getText().toString())) {
            textView.setError("Measurement is required.");
            return false;
        } else if (Double.parseDouble(textView.getText().toString()) <= 0d) {
            textView.setError("Measurement must be greater than zero.");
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
