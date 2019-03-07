package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.NavUtils;
import android.support.v4.print.PrintHelper;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shirleypaden.android.handknitgarmentdesign.domains.Armhole;
import com.shirleypaden.android.handknitgarmentdesign.domains.BackNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.DoubleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeckVneck;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.SingleTaperLowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.SleeveCap;
import com.shirleypaden.android.handknitgarmentdesign.domains.Square;

public class ImageDisplayActivity extends AppCompatActivity
        implements ImageFragment.OnFragmentInteractionListener {
    private static Project project;
    private static String imageType;
    private int sqSizeInPixels;
    private float mx, my;
    private float curX, curY;
    private int fragContainer;
    private RelativeLayout imageRelativeLayout;

    private ScrollView vScroll;
    private HorizontalScrollView hScroll;

    private Armhole armhole;
    private BackNeck backNeck;
    private DoubleTaperLowerBody doubleTaperLowerBody;
    private FrontNeck frontNeck;
    private FrontNeckVneck frontNeckVneck;
    private SingleTaperLowerBody singleTaperLowerBody;
    private SleeveCap sleeveCap;

    private float displayDensity;
    //private int sqSize;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_display);

        vScroll = findViewById(R.id.vScroll);
        hScroll = findViewById(R.id.hScroll);
        imageRelativeLayout = findViewById(R.id.rl_image_display);

        Toolbar toolbar = findViewById(R.id.toolbar_activity_image_display);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        displayDensity = this.getResources().getDisplayMetrics().density;
        //sqSize = 20 * (int) displayDensity;

        // Figure out how big the squares will be in pixels
        sqSizeInPixels = (int) getResources().getDimensionPixelSize(R.dimen.image_square_size_half);
        sqSizeInPixels = 2 * sqSizeInPixels; // Double it since single is only half of the square size
        //Log.d("SQUARE size", "" + (20 * (int) displayDensity) + "|" + sqSizeInPixels);

        // Get the Intent that started this activity and extract the string
        Intent intent = getIntent();
        if (intent == null) {
            goBackToMainActivity();
        }
        imageType = intent.getStringExtra(ImageSelectActivity.IMAGE_TYPE);
        if (imageType == null) {
            goBackToMainActivity();
        }

        Bundle data = intent.getExtras();
        if (data == null) {
            goBackToMainActivity();
        }
        project = data.getParcelable("PROJECT");
        if (project == null) {
            goBackToMainActivity();
        }

        armhole = data.getParcelable("ARMHOLE");
        backNeck = data.getParcelable("NECK_BACK");
        doubleTaperLowerBody = data.getParcelable("DTLOWERBODY");
        frontNeck = data.getParcelable("NECK_FRONT");
        frontNeckVneck = data.getParcelable("V_NECK_FRONT");
        singleTaperLowerBody = data.getParcelable("STLOWERBODY");
        sleeveCap = data.getParcelable("CAP");
    }

    @Override
    public void onRestart() {
        super.onRestart();
        goBackToMainActivity();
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
        if (imageRelativeLayout != null) {

            // Create a new Fragment to be placed in the activity layout
            //ImageFragment frag = ImageFragment.getImageFragmentInstance(imageType, project, sqSizeInPixels);

            // Get the ids of the containers for the fragments
            fragContainer = R.id.rl_image_display;

            //getSupportFragmentManager().beginTransaction().add(fragContainer, frag).commit();

            // Wrap in try/catch to prevent app crash when app is in background and Android kills the app and we try to reload this activity.
            try {
                // Call asynctask
                //new CreateImageTask().execute();
            } catch (Exception exception) {
                goToPrevDesignsActivity();
            }

            testDrawing();

            showGraphic(fragContainer);
            //armhole.outputGraphicToLogcat();
        }
    }

    private void showGraphic(int fragContainer) {
        //Log.d("visibleGraphicSquares", "" + sleeveCap.visibleGraphicSquares.size());
        //Log.d("rowLabels", "" + sleeveCap.rowLabels.size());
        //Log.d("columnLabels", "" + sleeveCap.columnLabels.size());

        RelativeLayout rl = findViewById(fragContainer);

        switch (imageType) {
            case "CAP":
                // Cap shaping
                sleeveCap.outputGraphicToLogcat();
                sleeveCap.createGraphics(sqSizeInPixels, this);
                for (View item : sleeveCap.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : sleeveCap.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : sleeveCap.columnLabels) {
                    rl.addView(item);
                }
                break;
            case "ARMHOLE":
                // Armhole
                armhole.outputGraphicToLogcat();
                armhole.createGraphics(sqSizeInPixels, this);
                for (View item : armhole.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : armhole.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : armhole.columnLabels) {
                    rl.addView(item);
                }
                break;
            case "NECK_BACK":
                // Back neck and shoulders
                backNeck.outputGraphicToLogcat();
                backNeck.createGraphics(sqSizeInPixels, this);
                for (View item : backNeck.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : backNeck.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : backNeck.columnLabels) {
                    rl.addView(item);
                }
                break;
            case "NECK_FRONT":
                // Front neck and shoulders
                frontNeck.outputGraphicToLogcat();
                frontNeck.createGraphics(sqSizeInPixels, this);
                for (View item : frontNeck.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : frontNeck.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : frontNeck.columnLabels) {
                    rl.addView(item);
                }
                break;
            case "V_NECK_FRONT":
                // Front V-neck and shoulders
                frontNeckVneck.outputGraphicToLogcat();
                frontNeckVneck.createGraphics(sqSizeInPixels, this);
                for (View item : frontNeckVneck.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : frontNeckVneck.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : frontNeckVneck.columnLabels) {
                    rl.addView(item);
                }
                break;
            case "DTLOWERBODY":
                // Double taper lower body
                doubleTaperLowerBody.outputGraphicToLogcat();
                doubleTaperLowerBody.createGraphics(sqSizeInPixels, this);
                for (View item : doubleTaperLowerBody.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : doubleTaperLowerBody.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : doubleTaperLowerBody.columnLabels) {
                    rl.addView(item);
                }
                break;
            case "STLOWERBODY":
                // Double taper lower body
                singleTaperLowerBody.outputGraphicToLogcat();
                singleTaperLowerBody.createGraphics(sqSizeInPixels, this);
                for (View item : singleTaperLowerBody.visibleGraphicSquares) {
                    rl.addView(item);
                }
                for (TextView item : singleTaperLowerBody.rowLabels) {
                    rl.addView(item);
                }
                for (TextView item : singleTaperLowerBody.columnLabels) {
                    rl.addView(item);
                }
                break;
            default:
                break;
        }
    }

    private void testDrawing() {
        int loops = 1;
        //float displayDensity = this.getResources().getDisplayMetrics().density;
        //int sqSize = 20 * (int) displayDensity;

        // Create the Paint and set its options
        // Thin black line
        Paint paintBlack = new Paint();
        paintBlack.setColor(Color.BLACK);
        paintBlack.setStyle(Paint.Style.STROKE);
        paintBlack.setStrokeWidth(displayDensity);
        // Thin red line
        Paint paintRed = new Paint();
        paintRed.setColor(Color.RED);
        paintRed.setStyle(Paint.Style.STROKE);
        paintRed.setStrokeWidth(displayDensity);
        // Thick black line
        Paint paintBlackThick = new Paint();
        paintBlackThick.setColor(Color.BLACK);
        paintBlackThick.setStyle(Paint.Style.STROKE);
        paintBlackThick.setStrokeWidth(displayDensity * 2);

        for (int i = 0; i < loops; i++) {
            for (int j = 0; j < loops; j++) {
                Square newsquare = new Square(this, sqSizeInPixels, paintBlack, paintRed, paintBlackThick, null);

                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT);
                layoutParams.setMargins(i * sqSizeInPixels, j * sqSizeInPixels, 0, 0);

                newsquare.setLayoutParams(layoutParams);

                newsquare.getLayoutParams().height = sqSizeInPixels * 4;
                newsquare.getLayoutParams().width = sqSizeInPixels * 4;

                RelativeLayout rl = findViewById(fragContainer);
                rl.addView(newsquare);
            }
        }
    }

    @Override
    public void onPause() {
        super.onPause(); // Always call the superclass method first

        // TODO - do we need to handle this: If the Asynctask is running, cancel it

        // Remove the views
        imageRelativeLayout.removeAllViews();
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

    public void goToPrevDesignsActivity() {
        Intent intent = new Intent(this, PreviousDesignsActivity.class);
        startActivity(intent);
    }

    private class CreateImageTask extends AsyncTask<Void, Void, ImageFragment> {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(fragContainer);
        ProgressBar progressBar = new ProgressBar(ImageDisplayActivity.this,null, android.R.attr.progressBarStyle);
        //ProgressBar pb = (ProgressBar) findViewById(R.id.progressbar);

        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            //RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(100,100);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT,
                    RelativeLayout.LayoutParams.MATCH_PARENT);
            //params.addRule(RelativeLayout.CENTER_IN_PARENT);

            progressBar.setProgressTintList(ColorStateList.valueOf(getResources().getColor(R.color.sp_font)));

            relativeLayout.addView(progressBar, params);
            progressBar.setVisibility(View.VISIBLE);  //To show ProgressBar
        }

        @Override
        protected ImageFragment doInBackground(Void... params) {
            ImageFragment frag = ImageFragment.getImageFragmentInstance(imageType, project, sqSizeInPixels);
            return frag;
        }

        @Override
        protected void onPostExecute(ImageFragment frag) {
            getSupportFragmentManager().beginTransaction().add(fragContainer, frag).commit();

            progressBar.setVisibility(View.GONE);     // To Hide ProgressBar
        }
    }
}


