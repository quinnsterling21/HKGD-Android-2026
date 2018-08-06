package com.shirleypaden.android.handknitgarmentdesign.customclasses;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/**
 * Created by johnkennedy on 12/19/17.
 */

public class BodyMeasurementValidatorEase extends TextValidator implements View.OnFocusChangeListener {
    TextView etMain;

    public BodyMeasurementValidatorEase(TextView textViewEase, TextView textViewMain) {
        super(textViewEase);
        this.etMain = textViewMain;
    }

    @Override
    public boolean validate(TextView textViewEase) {
        try {
            if (TextUtils.isEmpty(textViewEase.getText().toString()) ||
                    textViewEase.getText().toString().equals("-") ||
                    textViewEase.getText().toString().equals(".") ||
                    textViewEase.getText().toString().equals(",")) {
                // If the edittext is blank or just has a negative sign or just has a decimal
                textViewEase.setError("Measurement is required.");
                return false;
            } else if ((Double.parseDouble(etMain.getText().toString()) + Double.parseDouble(textViewEase.getText().toString())) <= 0.001d) {
                // This checks that the negative ease is not bigger than the measurement, thus making the garment overall measurement negative
                textViewEase.setError("Overall measurement must be greater than zero.");
                return false;
            } else {
                // Removes the error message when everything is fine
                textViewEase.setError(null);
                return true;
            }
        } catch (NumberFormatException nfe) {
            textViewEase.setError("Value must be a number.");
            return false;
        }
    }

    public void onFocusChange(View textViewEase, boolean hasFocus) {
        if (!hasFocus) {
            validate((TextView) textViewEase);
        }
    }
}
