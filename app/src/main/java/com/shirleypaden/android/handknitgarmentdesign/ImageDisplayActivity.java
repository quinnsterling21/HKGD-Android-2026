package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.os.AsyncTask;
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
import android.widget.Toast;

import com.crashlytics.android.Crashlytics;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.ScrollablePatternViewGroup;
import com.shirleypaden.android.handknitgarmentdesign.domains.Armhole;
import com.shirleypaden.android.handknitgarmentdesign.domains.BackNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeck;
import com.shirleypaden.android.handknitgarmentdesign.domains.FrontNeckVneck;
import com.shirleypaden.android.handknitgarmentdesign.domains.LowerBody;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;
import com.shirleypaden.android.handknitgarmentdesign.domains.ProjectJson;
import com.shirleypaden.android.handknitgarmentdesign.domains.Sleeve;
import com.shirleypaden.android.handknitgarmentdesign.domains.SquaresView;

import java.io.ByteArrayOutputStream;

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
    private LowerBody doubleTaperLowerBody;
    private FrontNeck frontNeck;
    private FrontNeckVneck frontNeckVneck;
    private LowerBody singleTaperLowerBody;
    private LowerBody lowerBody;
    private Sleeve sleeveCap;
    private Bitmap patternBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_display);

        //vScroll = findViewById(R.id.vScroll);
        //hScroll = findViewById(R.id.hScroll);
        graphicRelativeLayout = findViewById(R.id.rl_image_display);
        scrollablePatternViewGroup = findViewById(R.id.spvg);

        // Add proper padding to the graphicRelativeLayout
        graphicRelativeLayout.setPadding(0, 0, 0, 0);
        //graphicRelativeLayout.setBackgroundColor(Color.BLUE);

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
            lowerBody = data.getParcelable("PLAINLOWERBODY");
        } catch (Exception e) {
            Crashlytics.log("Android ImageDisplayActivity: There was a problem extracting the different Parcelables.");
            Crashlytics.log("Android Project JSON: " + ProjectJson.getProjectJson(project));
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
                (lowerBody == null && imageType.equals("PLAINLOWERBODY")) ||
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

        // Create bitmap for printing in the background
        //new CreateBitmap(this, graphicRelativeLayout).execute();
    }

    private void showGraphic(RelativeLayout graphicRelativeLayout) {
        int squaresWide = 0;
        int squaresTall = 0;
        float displayDensity = this.getResources().getDisplayMetrics().density;
        View squaresView;

        // Set up our LayoutParams
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(0, 0, 0, 0);

        switch (imageType) {
            case "CAP":
                // Cap shaping
                squaresWide = sleeveCap.getWidth();
                squaresTall = sleeveCap.getHeight();
                //sleeveCap.outputGraphicToLogcat();
                sleeveCap.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, sleeveCap.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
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
                //armhole.outputGraphicToLogcat();
                armhole.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, armhole.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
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
                //backNeck.outputGraphicToLogcat();
                backNeck.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, backNeck.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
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
                //frontNeck.outputGraphicToLogcat();
                frontNeck.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, frontNeck.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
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
                //frontNeckVneck.outputGraphicToLogcat();
                frontNeckVneck.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, frontNeckVneck.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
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
                //doubleTaperLowerBody.outputGraphicToLogcat();
                doubleTaperLowerBody.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, doubleTaperLowerBody.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
                for (TextView item : doubleTaperLowerBody.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : doubleTaperLowerBody.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "STLOWERBODY":
                // Single taper lower body
                squaresWide = singleTaperLowerBody.getWidth();
                squaresTall = singleTaperLowerBody.getHeight();
                //singleTaperLowerBody.outputGraphicToLogcat();
                singleTaperLowerBody.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, singleTaperLowerBody.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
                for (TextView item : singleTaperLowerBody.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : singleTaperLowerBody.columnLabels) {
                    graphicRelativeLayout.addView(item);
                }
                break;
            case "PLAINLOWERBODY":
                // No taper lower body
                squaresWide = lowerBody.getWidth();
                squaresTall = lowerBody.getHeight();
                //lowerBody.outputGraphicToLogcat();
                lowerBody.createGraphics(sqSizeInPixels, this);

                // This is a single View with all of the squares
                squaresView = new SquaresView(this, sqSizeInPixels, displayDensity, lowerBody.visibleGraphicSquares);
                squaresView.setLayoutParams(layoutParams);
                graphicRelativeLayout.addView(squaresView);

                // Now add all of the labels
                for (TextView item : lowerBody.rowLabels) {
                    graphicRelativeLayout.addView(item);
                }
                for (TextView item : lowerBody.columnLabels) {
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
        //Log.d("SIZE", width + "|" + height);

        params.width = Math.max((int) ((squaresWide + 4) * sqSizeInPixels), width);
        params.height = Math.max((int) ((squaresTall + 8) * sqSizeInPixels), height);

        scrollablePatternViewGroup.setLayoutParams(params);

        //graphicRelativeLayout.getParent().requestLayout();
        //graphicRelativeLayout.invalidate();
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
                clickPrint(graphicRelativeLayout);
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
        if (view != null) {
            Bitmap bitmap = loadBitmapFromView(view);
            //Log.d("PRINTER", "After padBitmap size is " + bitmap.getByteCount());
            if (bitmap != null) {
                printBitmap(bitmap);
            } else {
                Toast.makeText(getApplicationContext(), "Unable to print.",
                        Toast.LENGTH_LONG).show();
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

        int width = (view.getWidth() > 0) ? view.getWidth() : view.getMeasuredWidth() ;
        int height = (view.getHeight() > 0) ? view.getHeight() : view.getMeasuredHeight();
        //Log.d("TEST", "width | height | " + width + " | " + height);

        try {
            Bitmap bitmap = Bitmap.createBitmap(
                    width,
                    height,
                    Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);

            view.layout(
                    0,
                    0,
                    width,
                    height);
            view.draw(canvas);

            // Compress
            //ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            //Bitmap.CompressFormat compressionFormat = Bitmap.CompressFormat.JPEG;
            //bitmap.compress(compressionFormat, 60, outputStream);

            // Now pad our bitmap and return it
            return padBitmap(bitmap, paddingToAdd_x, paddingToAdd_y);
        } catch (OutOfMemoryError e) {
            return null;
        }
    }

    private void loadBitmapFromViewPixelCopy() {
        /*
        // Create a bitmap the size of the scene view.
        final Bitmap bitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(),
                Bitmap.Config.ARGB_8888);



        // Create a handler thread to offload the processing of the image.
        final HandlerThread handlerThread = new HandlerThread("PixelCopier");
        handlerThread.start();
        // Make the request to copy.
        PixelCopy.request(holder.videoView, bitmap, (copyResult) -> {
            if (copyResult == PixelCopy.SUCCESS) {
                Log.e(TAG,bitmap.toString());
                String name = String.valueOf(System.currentTimeMillis() + ".jpg");
                imageFile = ScreenshotUtils.store(bitmap,name);

            } else {
                Toast toast = Toast.makeText(getViewActivity(),
                        "Failed to copyPixels: " + copyResult, Toast.LENGTH_LONG);
                toast.show();
            }
            handlerThread.quitSafely();
        }, new Handler(handlerThread.getLooper()));

        */
    }

    public static Bitmap loadBitmapFromViewAlt(View view)  {
        try {
            // create bitmap screen capture
            Bitmap bitmap;
            view.setDrawingCacheEnabled(true);
            bitmap = Bitmap.createBitmap(view.getDrawingCache());
            view.setDrawingCacheEnabled(false);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            Bitmap.CompressFormat compressionFormat;
            int filename = view.getId();
            if (filename == -1) {
                filename = 1010; //something
            }

            //Little bit of compression. JPG if too big, PNG if all good
            if (bitmap.getByteCount() > 750000) {
                compressionFormat = Bitmap.CompressFormat.JPEG;
                //fileName = String.valueOf(filename) + ".jpg";
            } else {
                compressionFormat = Bitmap.CompressFormat.PNG;
                //fileName = String.valueOf(filename) + ".png";
            }

            bitmap.compress(compressionFormat, 60, outputStream);

            return bitmap;
        } catch (Exception e) {
            //All kinds of exceptions
            return null;
        }
    }

    public Bitmap padBitmap(Bitmap src, int padding_x, int padding_y) {
        Bitmap workingImage = src;
        //Log.d("PRINTER", "Before padBitmap size is " + src.getByteCount());
        if (src.getByteCount() > 100000000) {
            // If the image is large, we decrease its width and height by half, thus reducing its
            // size in memory to a quarter of where we started.
            workingImage = Bitmap.createScaledBitmap(
                    src,
                    src.getWidth() / 4,
                    src.getHeight() / 4,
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

    public Bitmap getResizedBitmap(Bitmap bm, int newWidth, int newHeight) {
        int width = bm.getWidth();
        int height = bm.getHeight();
        float scaleWidth = ((float) newWidth) / width;
        float scaleHeight = ((float) newHeight) / height;
        // CREATE A MATRIX FOR THE MANIPULATION
        Matrix matrix = new Matrix();
        // RESIZE THE BIT MAP
        matrix.postScale(scaleWidth, scaleHeight);

        // "RECREATE" THE NEW BITMAP
        Bitmap resizedBitmap = Bitmap.createBitmap(
                bm, 0, 0, width, height, matrix, false);
        bm.recycle();
        return resizedBitmap;
    }

    public void goToMeasurementActivity(boolean newProject, Long projId) {
        Intent intent = new Intent(this, BodyMeasurementActivity.class);
        intent.putExtra("newProject", newProject);
        intent.putExtra("projId", projId);
        startActivity(intent);
    }

    private class CreateBitmap extends AsyncTask<View, Void, Bitmap> {
        //private Context mContext;
        //private View rootView;

        public CreateBitmap(Context context, View rootView){
            //this.mContext=context;
            //this.rootView=rootView;
        }

        @Override
        protected Bitmap doInBackground(View... view) {
            //return loadBitmapFromView(rootView);
            return loadBitmapFromView(view[0]);
        }

        @Override
        protected void onPostExecute(Bitmap bitmap) {
            patternBitmap = bitmap;
            //Toast.makeText(mContext, "Bitmap created.", Toast.LENGTH_LONG).show();
        }

        @Override
        protected void onPreExecute() {}

        @Override
        protected void onProgressUpdate(Void... values) {}
    }
}


