package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.NavUtils;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;

public class ImageDisplayActivity extends AppCompatActivity
        implements ImageFragment.OnFragmentInteractionListener {
    private static BodyMeasurement bodyMeasurement;
    private static Swatch swatch;
    private static String imageType;
    private float mx, my;
    private float curX, curY;

    private ScrollView vScroll;
    private HorizontalScrollView hScroll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_display);

        vScroll = (ScrollView) findViewById(R.id.vScroll);
        hScroll = (HorizontalScrollView) findViewById(R.id.hScroll);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_activity_image_display);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Get the Intent that started this activity and extract the string
        Intent intent = getIntent();
        imageType = intent.getStringExtra(ImageSelectActivity.IMAGE_TYPE);

        Bundle data = getIntent().getExtras();
        bodyMeasurement = (BodyMeasurement) data.getParcelable("BODYMEASUREMENT");
        swatch = (Swatch) data.getParcelable("SWATCH");

        // Check that the activity is using the layout version with
        // the ll_image_display LinearLayout
        if (findViewById(R.id.ll_image_display) != null) {

            // However, if we're being restored from a previous state,
            // then we don't need to do anything and should return or else
            // we could end up with overlapping fragments.
            if (savedInstanceState != null) {
                return;
            }

            // Create a new Fragment to be placed in the activity layout
            ImageFragment frag = ImageFragment.getImageFragmentInstance(imageType,
                    bodyMeasurement, swatch);

            // Add the fragment to the 'll_image_display' LinearLayout
            getSupportFragmentManager().beginTransaction().add(R.id.ll_image_display, frag).commit();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float curX, curY;
        // TODO - should we use smoothScrollBy instead of scrollBy?
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                mx = event.getX();
                my = event.getY();
                break;
            case MotionEvent.ACTION_MOVE:
                curX = event.getX();
                curY = event.getY();
                vScroll.scrollBy((int) (mx - curX), (int) (my - curY));
                hScroll.scrollBy((int) (mx - curX), (int) (my - curY));
                mx = curX;
                my = curY;
                break;
            case MotionEvent.ACTION_UP:
                curX = event.getX();
                curY = event.getY();
                vScroll.scrollBy((int) (mx - curX), (int) (my - curY));
                hScroll.scrollBy((int) (mx - curX), (int) (my - curY));
                break;
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            // Respond to the action bar's Up/Home button
            case android.R.id.home:
                NavUtils.navigateUpFromSameTask(this);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onFragmentInteraction(Uri uri){
        // Let's leave this empty for now since we don't need to pass touch events from the
        // fragment to the activity
    }

}
