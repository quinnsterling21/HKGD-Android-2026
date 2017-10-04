package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;
import com.shirleypaden.android.handknitgarmentdesign.domains.SweaterOutline;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
 * {@link ImageFragment.OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link ImageFragment#getImageFragmentInstance} factory method to
 * create an instance of this fragment.
 */
public class ImageFragment extends Fragment {
    private static final String IMAGE_TYPE = "IMAGETYPE";
    private static final String BODY_MEASUREMENT = "BODYMEASUREMENT";
    private static final String SWATCH = "SWATCH";
    private String imageType;
    private static BodyMeasurement bodyMeasurement;
    private static Swatch swatch;

    private OnFragmentInteractionListener mListener;

    public ImageFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param imageType Which image are we going to show.
     * @param bodyMeasurement The measurements object for this design.
     * @param swatch The swatch for this design.
     * @return A new instance of fragment ImageFragment.
     */
    public static ImageFragment getImageFragmentInstance(String imageType,
                                                         BodyMeasurement bodyMeasurement,
                                                         Swatch swatch) {
        ImageFragment fragment = new ImageFragment();
        Bundle bundle = new Bundle();
        bundle.putString(IMAGE_TYPE, imageType);
        bundle.putParcelable(BODY_MEASUREMENT, bodyMeasurement);
        bundle.putParcelable(SWATCH, swatch);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            imageType = getArguments().getString(IMAGE_TYPE);
            bodyMeasurement = getArguments().getParcelable(BODY_MEASUREMENT);
            swatch = getArguments().getParcelable(SWATCH);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        //int pageNumber = getArguments().getInt(ARG_SECTION_NUMBER);

        // TODO - can we change fragment_result_images (and delete it) to content_image_display?
        View rootView = inflater.inflate(R.layout.activity_image_display, container, false);
        //TextView textView = (TextView) rootView.findViewById(R.id.section_label);
        //textView.setText(getString(R.string.section_format, pageNumber));
        //Toast.makeText(getActivity(), "Page: " + pageNumber, Toast.LENGTH_SHORT).show();

        // TODO - should we hide unused linear layouts in each case?
        switch (imageType) {
            case "CAP":
                // Cap shaping
                SweaterOutline.createGraphicViews("SLEEVECAP", bodyMeasurement, swatch, getActivity(), rootView);
                break;
            case "ARMHOLE":
                // Armhole
                SweaterOutline.createGraphicViews("ARMHOLE", bodyMeasurement, swatch, getActivity(), rootView);
                break;
            case "NECK_BACK":
                // back neck
                SweaterOutline.createGraphicViews("BACKNECK", bodyMeasurement, swatch, getActivity(), rootView);
                break;
            case "NECK_FRONT":
                // Neck and shoulders
                SweaterOutline.createGraphicViews("FRONTNECK", bodyMeasurement, swatch, getActivity(), rootView);
                break;
            default:
                break;
        }

        return rootView;
    }

    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }

    /**
     * This interface must be implemented by activities that contain this
     * fragment to allow an interaction in this fragment to be communicated
     * to the activity and potentially other fragments contained in that
     * activity.
     * <p>
     * See the Android Training lesson <a href=
     * "http://developer.android.com/training/basics/fragments/communicating.html"
     * >Communicating with Other Fragments</a> for more information.
     */
    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }
}