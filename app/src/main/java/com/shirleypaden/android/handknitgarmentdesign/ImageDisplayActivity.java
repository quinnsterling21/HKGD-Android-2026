package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.NavUtils;
import android.support.v4.print.PrintHelper;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shirleypaden.android.handknitgarmentdesign.domains.BodyMeasurement;
import com.shirleypaden.android.handknitgarmentdesign.domains.Swatch;

import java.io.ByteArrayOutputStream;

public class ImageDisplayActivity extends AppCompatActivity
        implements ImageFragment.OnFragmentInteractionListener {
    private static BodyMeasurement bodyMeasurement;
    private static Swatch swatch;
    private static String imageType;
    private float mx, my;
    private float curX, curY;
    private int fragContainer;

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
            fragContainer = R.id.ll_image_display;
            getSupportFragmentManager().beginTransaction().add(fragContainer, frag).commit();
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
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.image_display, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            // Respond to the action bar's Up/Home button
            case android.R.id.home:
                NavUtils.navigateUpFromSameTask(this);
                return true;
            case R.id.action_print:
                View ll_view = findViewById(R.id.ll_image_display);
                clickPrint(ll_view);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onFragmentInteraction(Uri uri){
        // Let's leave this empty for now since we don't need to pass touch events from the
        // fragment to the activity
    }

    private View getPrintView() {
        /*// Inflate the print view
        LayoutInflater inflater = LayoutInflater.from(this);
        //View printView = inflater.inflate(R.layout.print_image_display, null, false);
        View printView = inflater.inflate(R.layout.print_image_display, null, false);
        printView.setLayoutParams(new ViewGroup.LayoutParams(500, 500));
        ImageFragment frag = ImageFragment.getImageFragmentInstance(imageType,
                bodyMeasurement, swatch);

        // Add the fragment to the 'll_image_display' LinearLayout
        fragContainer = R.id.ll_print_image_display;
        getSupportFragmentManager().beginTransaction().add(fragContainer, frag).commit();

        return printView;*/

        // draw something on the page
        LayoutInflater inflater = (LayoutInflater)getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View content = inflater.inflate(R.layout.print_image_display, null);

        content.measure(2250, 1400);
        content.layout(0,0, 2250, 1400);

        TextView tvName = (TextView)content.findViewById(R.id.tv_print_image_display);
        tvName.setText("Test test test");
        Log.i("content Dimens", "" + content.getMeasuredHeight() + "|" + content.getHeight());
        return content;
    }

    public void clickPrint(View view) {
        View ll_view = findViewById(R.id.ll_image_display);
        ll_view = findViewById(android.R.id.content);

        //ll_view = findViewById(fragContainer);
        //ll_view = getPrintView();
        if (ll_view != null) {
            //viewPhotoPrint(ll_view);
        }
        anotherTest();
    }

    private Bitmap captureScreenshot(View view)  {
        int[] colorArray = new int[1];
        colorArray[0] = Color.TRANSPARENT;
        Bitmap.Config config = Bitmap.Config.valueOf("ARGB_8888");
        Bitmap bitmap = Bitmap.createBitmap(colorArray, 1, 1, config);
        try {
            // create bitmap screen capture
            view.setDrawingCacheEnabled(true);
            bitmap = Bitmap.createBitmap(view.getDrawingCache());
            view.setDrawingCacheEnabled(false);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            Bitmap.CompressFormat compressionFormat;

            //Little bit of compression. JPG if too big, PNG if all good
            if (bitmap.getAllocationByteCount() > 750000) {
                compressionFormat = Bitmap.CompressFormat.JPEG;
            } else {
                compressionFormat = Bitmap.CompressFormat.PNG;
            }

            bitmap.compress(compressionFormat, 60, outputStream);

        } catch (Exception e) {
            Log.i("Error creating Bitmap", e.toString());
        }

        return bitmap;
    }

    private void viewPhotoPrint(View view) {
        PrintHelper photoPrinter = new PrintHelper(this);
        //photoPrinter.setScaleMode(PrintHelper.SCALE_MODE_FIT);
        photoPrinter.setScaleMode(PrintHelper.SCALE_MODE_FILL);
        //Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.droids);
        photoPrinter.printBitmap("Shirley Paden Print", captureScreenshot(view));
    }

    private void anotherTest() {
        View content = findViewById(R.id.ll_image_display);
        Log.i("LL NULL", "" + (content == null));

        //content.setDrawingCacheEnabled(true);
        //Bitmap bitmap = content.getDrawingCache();

        Bitmap bitmap = loadBitmapFromView(content);

        Log.i("Bitmap size", "" + bitmap.getByteCount());
        testViewPhotoPrint(bitmap);
    }

    private void testViewPhotoPrint(Bitmap bitmap) {
        PrintHelper photoPrinter = new PrintHelper(this);
        photoPrinter.setScaleMode(PrintHelper.SCALE_MODE_FIT);
        //photoPrinter.setScaleMode(PrintHelper.SCALE_MODE_FILL);
        photoPrinter.printBitmap("Shirley Paden Print", bitmap);
    }

    public static Bitmap loadBitmapFromView(View v)
    {
        Bitmap b = Bitmap.createBitmap(v.getWidth(), v.getHeight(), Bitmap.Config.ARGB_8888);

        Canvas c = new Canvas(b);
        v.layout(0, 0, v.getLayoutParams().width, v.getLayoutParams().height);
        v.draw(c);
        return b;
    }

}
