package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.shirleypaden.android.handknitgarmentdesign.domains.Armhole;
import com.shirleypaden.android.handknitgarmentdesign.domains.BackNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.DoubleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeckVneck;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.SingleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.SleeveCap;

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
    private static final String PROJECT = "PROJECT";
    private static final String SQ_SIZE = "SQUARESIZE";
    private String imageType;
    private static Project project;
    private int sqSizeInPixels;

    private OnFragmentInteractionListener mListener;

    public ImageFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param imageType Which image are we going to show.
     * @param project The project object for this design.
     * @return A new instance of fragment ImageFragment.
     */
    public static ImageFragment getImageFragmentInstance(String imageType, Project project, int sqSizeInPixels) {
        ImageFragment fragment = new ImageFragment();
        Bundle bundle = new Bundle();
        bundle.putString(IMAGE_TYPE, imageType);
        bundle.putParcelable(PROJECT, project);
        bundle.putInt(SQ_SIZE, sqSizeInPixels);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            imageType = getArguments().getString(IMAGE_TYPE);
            project = getArguments().getParcelable(PROJECT);
            sqSizeInPixels = getArguments().getInt(SQ_SIZE);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        //int pageNumber = getArguments().getInt(ARG_SECTION_NUMBER);

        //View rootView = inflater.inflate(R.layout.activity_image_display, container, false);
        View rootView = inflater.inflate(R.layout.content_image_display, container, false);
        //TextView textView = (TextView) rootView.findViewById(R.id.section_label);
        //textView.setText(getString(R.string.section_format, pageNumber));
        //Toast.makeText(getActivity(), "Page: " + pageNumber, Toast.LENGTH_SHORT).show();

        try {
            switch (imageType) {
                case "CAP":
                    // Cap shaping
                    new SleeveCap(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                case "ARMHOLE":
                    // Armhole
                    new Armhole(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                case "NECK_BACK":
                    // Back neck and shoulders
                    new BackNeck(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                case "NECK_FRONT":
                    // Front neck and shoulders
                    new FrontNeck(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                case "V_NECK_FRONT":
                    // Front V-neck and shoulders
                    new FrontNeckVneck(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                case "DTLOWERBODY":
                    // Double taper lower body
                    new DoubleTaperLowerBody(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                case "STLOWERBODY":
                    // Double taper lower body
                    new SingleTaperLowerBody(project, sqSizeInPixels, getActivity(), rootView);
                    break;
                default:
                    break;
            }
        } catch (ArithmeticException ae) {
            Toast.makeText(getActivity(), "There is a problem with your measurements. Please go back and double check that they are correct.",
                    Toast.LENGTH_LONG).show();
            fixCalculationProblem();
        }

        return rootView;
    }

    public void fixCalculationProblem() {
        if (mListener != null) {
            mListener.onFragmentCalcProblem();
        }
    }

    // TODO: Rename method, update argument and hook method into UI event
    /*public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }*/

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
        // Update argument type and name
        //void onFragmentInteraction(Uri uri);

        void onFragmentCalcProblem();
    }
}