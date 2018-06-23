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
        if (TextUtils.isEmpty(textView.getText().toString())) {
            textView.setError("Measurement is required.");
            return false;
        } else if ((int) (Double.parseDouble(textView.getText().toString())) < 0) {
            textView.setError("Value must be positive.");
            return false;
        } else if ((int) (Double.parseDouble(textView.getText().toString())) > 10) {
            textView.setError("Value must be smaller.");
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
