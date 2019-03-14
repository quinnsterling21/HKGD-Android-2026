package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Bundle;
import android.support.v4.app.NavUtils;
import android.support.v4.print.PrintHelper;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Display;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.crashlytics.android.Crashlytics;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.ScrollablePatternViewGroup;
import com.shirleypaden.android.handknitgarmentdesign.domains.Armhole;
import com.shirleypaden.android.handknitgarmentdesign.domains.BackNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.DoubleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeckVneck;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.ProjectJson;
import com.shirleypaden.android.handknitgarmentdesign.domains.SingleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.SleeveCap;

public class ImageDisplayActivity extends AppCompatActivity
        implements ImageFragment.OnFragmentInteractionListener {
    private static Project project;
    private static String imageType;
    private int sqSizeInPixels;
    private float mx, my;
    private RelativeLayout graphicRelativeLayout;
    private ScrollablePatternViewGroup scrollablePatternViewGroup;

    private ScrollView vScroll;
    private HorizontalScrollView hScroll;

    private Armhole armhole;
    private BackNeck backNeck;
    private DoubleTaperLowerBody doubleTaperLowerBody;
    private FrontNeck frontNeck;
    private FrontNeckVneck frontNeckVneck;
    private SingleTaperLowerBody singleTaperLowerBody;
    private SleeveCap sleeveCap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_display);

        //vScroll = findViewById(R.id.vScroll);
        //hScroll = findViewById(R.id.hScroll);
        graphicRelativeLayout = findViewById(R.id.rl_image_display);

        // Set size of scrolling viewgroup
        scrollablePatternViewGroup = findViewById(R.id.spvg);

        Toolbar toolbar = findViewById(R.id.toolbar_activity_image_display);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Figure out how big the squares will be in pixels
        sqSizeInPixels = (int) getResources().getDimensionPixelSize(R.dimen.image_square_size_half);
        sqSizeInPixels = 2 * sqSizeInPixels; // Double it since single is only half of the square size

        // Get the Intent that started this activity and extract the string
        Intent intent = getIntent();
        if (intent == null) {
            Log.d("DISPLAY ISSUE", "Going back to MainActivity 1.");
            goBackToMainActivity();
        }
        imageType = intent.getStringExtra(ImageSelectActivity.IMAGE_TYPE);
        if (imageType == null) {
            Log.d("DISPLAY ISSUE", "Going back to MainActivity 2.");
            goBackToMainActivity();
        }

        Bundle data = intent.getExtras();
        if (data == null) {
            Log.d("DISPLAY ISSUE", "Going back to MainActivity 3.");
            goBackToMainActivity();
        }
        project = data.getParcelable("PROJECT");
        if (project == null) {
            Log.d("DISPLAY ISSUE", "Going back to MainActivity 4.");
            goBackToMainActivity();
        }

        try {
            armhole = data.getParcelable("ARMHOLE");
            backNeck = data.getParcelable("NECK_BACK");
            doubleTaperLowerBody = data.getParcelable("DTLOWERBODY");
            frontNeck = data.getParcelable("NECK_FRONT");
            frontNeckVneck = data.getParcelable("V_NECK_FRONT");
            singleTaperLowerBody = data.getParcelable("STLOWERBODY");
            sleeveCap = data.getParcelable("CAP");
        } catch (Exception e) {
            // Get our shared pref so we know if we are using metric
            Context context = this;
            SharedPreferences metricPref = context.getSharedPreferences(
                    getString(R.string.metric_preference_file_key), Context.MODE_PRIVATE);
            boolean show_metric = metricPref.getBoolean(getString(R.string.saved_metric_pref_key), false);

            Crashlytics.log("Android ImageDisplayActivity: There was a problem extracting the different Parcelables.");
            Crashlytics.log("Android Project JSON: " + ProjectJson.getProjectJson(project, show_metric));

            Log.d("DISPLAY ISSUE", "Going back to MainActivity 5.");
            goBackToMainActivity();
        }
    }

    @Override
    public void onRestart() {
        super.onRestart();

        if ((project == null || imageType == null) ||
                (armhole == null && imageType.equals("ARMHOLE")) ||
                (backNeck == null && imageType.equals("NECK_BACK")) ||
                (doubleTaperLowerBody == null && imageType.equals("DTLOWERBODY")) ||
                (frontNeck == null && imageType.equals("NECK_FRONT")) ||
                (frontNeckVneck == null && imageType.equals("V_NECK_FRONT")) ||
                (singleTaperLowerBody == null && imageType.equals("STLOWERBODY")) ||
                (sleeveCap == null && imageType.equals("CAP"))) {
            Log.d("DISPLAY ISSUE", "Going back to MainActivity 6.");
            goBackToMainActivity();
        }
    }

    private void goBackToMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    public void onResume() {
        super.onResume(); // Always call the superclass method first
        if (graphicRelativeLayout != null) {
            // Get the ids of the containers for the fragments
            //graphicContainer = R.id.rl_image_display;

            showGraphic(graphicRelativeLayout);
        }
    }

    private void showGraphic(RelativeLayout graphicRelativeLayout) {
        //graphicRelativeLayout.setBackgroundColor(Color.YELLOW);
        //scrollablePatternViewGroup.setBackgroundColor(Color.RED);
        int squaresWide = 0;
        int squaresTall = 0;

        switch (imageType) {
            case "CAP":
                // Cap shaping
                squaresWide = sleeveCap.getWidth();
                squaresTall = sleeveCap.getHeight();
                sleeveCap.outputGraphicToLogcat();
                sleeveCap.createGraphics(sqSizeInPixels, this);
                for (View item : sleeveCap.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : sleeveCap.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : sleeveCap.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "ARMHOLE":
                // Armhole
                squaresWide = armhole.getWidth();
                squaresTall = armhole.getHeight();
                armhole.outputGraphicToLogcat();
                armhole.createGraphics(sqSizeInPixels, this);
                for (View item : armhole.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : armhole.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : armhole.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "NECK_BACK":
                // Back neck and shoulders
                squaresWide = backNeck.getWidth();
                squaresTall = backNeck.getHeight();
                backNeck.outputGraphicToLogcat();
                backNeck.createGraphics(sqSizeInPixels, this);
                for (View item : backNeck.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : backNeck.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : backNeck.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "NECK_FRONT":
                // Front neck and shoulders
                squaresWide = frontNeck.getWidth();
                squaresTall = frontNeck.getHeight();
                frontNeck.outputGraphicToLogcat();
                frontNeck.createGraphics(sqSizeInPixels, this);
                for (View item : frontNeck.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : frontNeck.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : frontNeck.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "V_NECK_FRONT":
                // Front V-neck and shoulders
                squaresWide = frontNeckVneck.getWidth();
                squaresTall = frontNeckVneck.getHeight();
                frontNeckVneck.outputGraphicToLogcat();
                frontNeckVneck.createGraphics(sqSizeInPixels, this);
                for (View item : frontNeckVneck.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : frontNeckVneck.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : frontNeckVneck.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "DTLOWERBODY":
                // Double taper lower body
                squaresWide = doubleTaperLowerBody.getWidth();
                squaresTall = doubleTaperLowerBody.getHeight();
                doubleTaperLowerBody.outputGraphicToLogcat();
                doubleTaperLowerBody.createGraphics(sqSizeInPixels, this);
                for (View item : doubleTaperLowerBody.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : doubleTaperLowerBody.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : doubleTaperLowerBody.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "STLOWERBODY":
                // Double taper lower body
                squaresWide = singleTaperLowerBody.getWidth();
                squaresTall = singleTaperLowerBody.getHeight();
                singleTaperLowerBody.outputGraphicToLogcat();
                singleTaperLowerBody.createGraphics(sqSizeInPixels, this);
                for (View item : singleTaperLowerBody.visibleGraphicSquares) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : singleTaperLowerBody.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : singleTaperLowerBody.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            default:
                break;
        }

        // Set the size of the container
        ViewGroup.LayoutParams params = scrollablePatternViewGroup.getLayoutParams();
        //params.height = 1000;
        //params.width = 5000;

        Display display = getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        int width = size.x;
        int height = size.y;
        Log.d("SIZE", width + "|" + height);

        params.width = Math.max((int) (1.2 * (squaresWide * sqSizeInPixels)), width);
        params.height = Math.max((int) (1.2 * (squaresTall * sqSizeInPixels)), height);

        scrollablePatternViewGroup.setLayoutParams(params);


        //graphicRelativeLayout.getParent().requestLayout();
        //graphicRelativeLayout.invalidate();
        //Log.d("RL CHILDREN", "" + graphicRelativeLayout.getChildCount());
        //reLayoutChildren(graphicRelativeLayout);
    }

    private void reLayoutChildren(View view) {
        view.measure(
                View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), View.MeasureSpec.EXACTLY));
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    @Override
    public void onPause() {
        super.onPause(); // Always call the superclass method first

        // Remove the views
        graphicRelativeLayout.removeAllViews();
    }

    /*@Override
    public boolean onTouchEvent(MotionEvent event) {
        float curX, curY;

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
    } */

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_image_display, menu);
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
                View ll_view = findViewById(R.id.rl_image_display);
                clickPrint(ll_view);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onFragmentCalcProblem() {
        // Since there was a problem with the measurement inputs, send the user back to the
        // MeasurementActivity to fix them
        goToMeasurementActivity(false, project.getProjId());
    }

    public void clickPrint(View view) {
        View content = findViewById(R.id.rl_image_display);
        if (content != null) {
            Bitmap bitmap = loadBitmapFromView(content);
            if (bitmap != null) {
                printBitmap(bitmap);
            }
        }
    }

    private void printBitmap(Bitmap bitmap) {
        PrintHelper photoPrinter = new PrintHelper(this);
        if (photoPrinter.systemSupportsPrint()) {
            photoPrinter.setScaleMode(PrintHelper.SCALE_MODE_FIT);
            photoPrinter.printBitmap("Shirley Paden Designs", bitmap);
        }
    }

    private Bitmap loadBitmapFromView(View view) {
        // This padding gives us approximately 0.5"
        int paddingToAdd_x = 100;
        int paddingToAdd_y = 100;
        try {
            Bitmap bitmap = Bitmap.createBitmap(
                    view.getWidth(),
                    view.getHeight(),
                    Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);

            view.layout(
                    0,
                    0,
                    view.getLayoutParams().width,
                    view.getLayoutParams().height);
            view.draw(canvas);

            // Now pad our bitmap and return it
            return padBitmap(bitmap, paddingToAdd_x, paddingToAdd_y);
        } catch (OutOfMemoryError e) {
            return null;
        }
    }

    public Bitmap padBitmap(Bitmap src, int padding_x, int padding_y) {
        Bitmap workingImage = src;
        if (src.getByteCount() > 100000000) {
            // If the image is large, we decrease its width and height by half, thus reducing its
            // size in memory to a quarter of where we started.
            workingImage = Bitmap.createScaledBitmap(
                    src,
                    src.getWidth() / 2,
                    src.getHeight() / 2,
                    true);
        }

        // Now let's pad the bitmap
        Bitmap outputImage = Bitmap.createBitmap(
                workingImage.getWidth() + (2 * padding_x),
                workingImage.getHeight() + (2 * padding_y),
                Bitmap.Config.ARGB_8888);

        Canvas can = new Canvas(outputImage);
        can.drawARGB(0, 0, 0, 0); //This represents "drawing" a clear background
        can.drawBitmap(workingImage, padding_x, padding_y, null); // This will offset the image by x, y

        return outputImage;
    }

    public void goToMeasurementActivity(boolean newProject, Long projId) {
        Intent intent = new Intent(this, BodyMeasurementActivity.class);
        intent.putExtra("newProject", newProject);
        intent.putExtra("projId", projId);
        startActivity(intent);
    }
}


