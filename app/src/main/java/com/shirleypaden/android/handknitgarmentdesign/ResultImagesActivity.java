package com.shirleypaden.android.handknitgarmentdesign;

import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;
import com.shirleypaden.android.handknitgarmentdesign.domains.SweaterOutline;

public class ResultImagesActivity extends AppCompatActivity {
    private static BodyMeasurement bodyMeasurement;
    private static Swatch swatch;

    /**
     * The {@link android.support.v4.view.PagerAdapter} that will provide
     * fragments for each of the sections. We use a
     * {@link FragmentPagerAdapter} derivative, which will keep every
     * loaded fragment in memory. If this becomes too memory intensive, it
     * may be best to switch to a
     * {@link android.support.v4.app.FragmentStatePagerAdapter}.
     */
    private SectionsPagerAdapter mSectionsPagerAdapter;

    /**
     * The {@link ViewPager} that will host the section contents.
     */
    private ViewPager mViewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_images);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Create the adapter that will return a fragment for each of the three
        // primary sections of the activity.
        mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        // Set up the ViewPager with the sections adapter.
        mViewPager = (ViewPager) findViewById(R.id.container);
        mViewPager.setAdapter(mSectionsPagerAdapter);


        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });

        Bundle data = getIntent().getExtras();
        bodyMeasurement = (BodyMeasurement) data.getParcelable("BODYMEASUREMENT");
        swatch = (Swatch) data.getParcelable("SWATCH");

        Toast.makeText(this, "BodyMeasurement Shoulder Width: " + bodyMeasurement.getBodyShoulderWidth(),
                Toast.LENGTH_LONG).show();


    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_result_images, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    /**
     * A placeholder fragment containing a simple view.
     */
    public static class PlaceholderFragment extends Fragment {
        /**
         * The fragment argument representing the section number for this
         * fragment.
         */
        private static final String ARG_SECTION_NUMBER = "section_number";

        public PlaceholderFragment() {
        }

        /**
         * Returns a new instance of this fragment for the given section
         * number.
         */
        public static PlaceholderFragment newInstance(int sectionNumber) {
            PlaceholderFragment fragment = new PlaceholderFragment();
            Bundle args = new Bundle();
            args.putInt(ARG_SECTION_NUMBER, sectionNumber);
            fragment.setArguments(args);
            return fragment;
        }

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {
            int pageNumber = getArguments().getInt(ARG_SECTION_NUMBER);
            View rootView = inflater.inflate(R.layout.fragment_result_images, container, false);
            TextView textView = (TextView) rootView.findViewById(R.id.section_label);
            textView.setText(getString(R.string.section_format, pageNumber));
            Toast.makeText(getActivity(), "Page: " + pageNumber, Toast.LENGTH_SHORT).show();

            // TODO - should we hide unused linear layouts in each case?
            switch (pageNumber) {
                case 1:
                    // Neck and shoulders
                    LinearLayout leftShoulder_ll = (LinearLayout) rootView.findViewById(R.id.leftShoulder_ll);
                    LinearLayout frontNeck_ll = (LinearLayout) rootView.findViewById(R.id.frontNeck_ll);
                    LinearLayout rightShoulder_ll = (LinearLayout) rootView.findViewById(R.id.rightShoulder_ll);

                    SweaterOutline.frontNeckAndShoulders(getActivity(), leftShoulder_ll, frontNeck_ll,
                            rightShoulder_ll, bodyMeasurement, swatch);

                    /* OLD
                    SweaterOutline.leftShoulderSection(getActivity(), leftShoulder_ll, 6, 18, 27);
                    SweaterOutline.rightShoulderSection(getActivity(), rightShoulder_ll, 6, 18, 27);
                    SweaterOutline.neckSection(getActivity(), neck_ll, 34, 16, 27);*/
                    break;
                case 2:
                    // Armhole
                    LinearLayout armhole_ll = (LinearLayout) rootView.findViewById(R.id.armhole_ll);

                    // TODO - initiate calc using passed in values instead of hardcoded numbers below
                    SweaterOutline.armholeDecrease(getActivity(), armhole_ll, 10, 5, 6);
                    //SweaterOutline.armholeDecrease(getActivity(), armhole_ll, 10, 5, 2);
                    break;
                case 3:
                    // back neck
                    break;
                default:
                    break;
            }

            return rootView;
        }
    }

    /**
     * A {@link FragmentPagerAdapter} that returns a fragment corresponding to
     * one of the sections/tabs/pages.
     */
    public class SectionsPagerAdapter extends FragmentPagerAdapter {

        public SectionsPagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            // getItem is called to instantiate the fragment for the given page.
            // Return a PlaceholderFragment (defined as a static inner class below).
            return PlaceholderFragment.newInstance(position + 1);
        }

        @Override
        public int getCount() {
            // Show 3 total pages.
            return 3;
        }

        @Override
        public CharSequence getPageTitle(int position) {
            switch (position) {
                case 0:
                    return "SECTION 1";
                case 1:
                    return "SECTION 2";
                case 2:
                    return "SECTION 3";
            }
            return null;
        }
    }
}
