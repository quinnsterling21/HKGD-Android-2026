package com.shirleypaden.android.handknitgarmentdesign;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;
import com.shirleypaden.android.handknitgarmentdesign.domains.SweaterOutline;

/**
 * A placeholder fragment containing a simple view.
 */
public class ImageDisplayActivityFragment extends Fragment {
    private static BodyMeasurement bodyMeasurement;
    private static Swatch swatch;

    public ImageDisplayActivityFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_image_display, container, false);

        SweaterOutline.createGraphicViews("SLEEVECAP", bodyMeasurement, swatch, getActivity(), rootView);

        // TODO - what else here?
        return rootView;

        //return inflater.inflate(R.layout.fragment_image_display, container, false);
    }
}
