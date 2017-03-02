package com.shirleypaden.android.handknitgarmentdesign.domains;

import android.content.Context;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.shirleypaden.android.handknitgarmentdesign.R;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Created by johnkennedy on 3/2/17.
 */

//public class SweaterOutline {
public class SweaterOutline extends AppCompatActivity {
    private static final String TAG = "SweaterOutline.java";
    private static int imageResource = R.drawable.square_black;

    public static void leftShoulderSection(Context context, LinearLayout leftShoulder_ll,
                                           int shoulderRowsDropped, int stitchesWide, int totalRows) {
        int stitchesPerRowJump = (2 * stitchesWide / shoulderRowsDropped);
        int numberOfHiddenSquares = (shoulderRowsDropped * 2) - 8;
        int numberOfShownSquares = totalRows - numberOfHiddenSquares;

        for (int i = 0; i < stitchesWide; i++) {
            schematicColumn(context, leftShoulder_ll, numberOfHiddenSquares, numberOfShownSquares);
            if ((i + 1)%stitchesPerRowJump == 0) {
                numberOfHiddenSquares = numberOfHiddenSquares - 2;
                numberOfShownSquares = totalRows - numberOfHiddenSquares;
            }
        }

    }

    public static void rightShoulderSection(Context context, LinearLayout rightShoulder_ll,
                                            int shoulderRowsDropped, int stitchesWide, int totalRows) {
        int stitchesPerRowJump = (2 * stitchesWide / shoulderRowsDropped);
        int numberOfHiddenSquares = 0;
        int numberOfShownSquares = totalRows - numberOfHiddenSquares;
        boolean firstDropDone = false;

        for (int i = 0; i < stitchesWide; i++) {
            schematicColumn(context, rightShoulder_ll, numberOfHiddenSquares, numberOfShownSquares);
            if ((i + 1)%stitchesPerRowJump == 0) {
                if (firstDropDone) {
                    numberOfHiddenSquares = numberOfHiddenSquares + 2;
                } else {
                    numberOfHiddenSquares = numberOfHiddenSquares + 3;
                    firstDropDone = true;
                }
                numberOfShownSquares = totalRows - numberOfHiddenSquares;
            }
        }

    }

    public static void neckSectionCircleApprox(Context context, LinearLayout ll,
                                               int neckWidthStitches, int totalRows) {
        double degrees = 270.0;
        double r = neckWidthStitches / 2.0;

        int currentWidth = 0;

        double radians;
        double x = -(neckWidthStitches / 2.0) + 0.5;
        double y;

        double roundnessFactor = 1.25; // higher number flattens out the curve
        int numberOfHiddenSquares;
        int numberOfShownSquares;

        //TODO - http://stackoverflow.com/questions/5300938/calculating-the-position-of-points-in-a-circle

        while (x < (neckWidthStitches / 2.0)) {
            radians = Math.asin(x / r) + Math.PI;

            y = Math.floor(r * Math.cos(radians));

            numberOfHiddenSquares = ((int) Math.round(-y / roundnessFactor)) + 4;
            numberOfShownSquares = totalRows - numberOfHiddenSquares;

            schematicColumn(context, ll, numberOfHiddenSquares, numberOfShownSquares);
            x = x + 1.0;
        }
    }

    private static void schematicColumn(Context context, LinearLayout section_ll,
                                        int numberOfHiddenSquares, int numberOfShownSquares) {
        LinearLayout ll = new LinearLayout(context);
        ll.setOrientation(LinearLayout.VERTICAL);

        ViewGroup.LayoutParams LLParams = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ll.setLayoutParams(LLParams);

        section_ll.addView(ll);

        for (int i = 0; i < numberOfHiddenSquares + numberOfShownSquares; i++) {
            if (i < numberOfHiddenSquares) {
                addSquare(true, context, ll);
            } else {
                addSquare(false, context, ll);
            }
        }
    }

    private static void addSquare(boolean hidden, Context context, LinearLayout ll) {
        ImageView image = new ImageView(context);
        image.setBackgroundResource(imageResource);

        if (hidden) {
            image.setVisibility(View.INVISIBLE);  // make image invisible
        }
        ll.addView(image);
    }

    public static void neckSection(Context context, LinearLayout ll,
                                   int neckWidthStitches, int neckDepthRows, int totalRows) {
        int leftRightThirds = (int) Math.floor(neckWidthStitches / 3.0);
        int middleThird = neckWidthStitches - (2 * leftRightThirds);

        ArrayList stitchDrops = new ArrayList();
        stitchDrops = figureOutStitchDropOrder(leftRightThirds);

        // left third of neck
        for (int i = 0; i < stitchDrops.size(); i++) {
            int numStitches = (int) stitchDrops.get(i);
            for (int j = 0; j < numStitches; j++) {
                schematicColumn(context, ll, 4 + (i * 2), totalRows - (4 + (i * 2)));
            }
        }

        // middle third of neck
        for (int i = 0; i < middleThird; i++) {
            schematicColumn(context, ll, 4 + (stitchDrops.size() * 2),
                    totalRows - (4 + (stitchDrops.size() * 2)));
        }

        int currentHiddenSquares = 4 + (stitchDrops.size() * 2) - 1;

        // right third of neck
        Collections.reverse(stitchDrops);
        for (int i = 0; i < stitchDrops.size(); i++) {
            int numStitches = (int) stitchDrops.get(i);
            for (int j = 0; j < numStitches; j++) {
                schematicColumn(context, ll, currentHiddenSquares, totalRows - currentHiddenSquares);
            }
            currentHiddenSquares = currentHiddenSquares - 2;
        }
    }

    private static ArrayList figureOutStitchDropOrder(int stitchesToDrop) {
        int stitchesLeft = stitchesToDrop;
        int currentHighestDrop = 0;
        ArrayList stitchDrops = new ArrayList();
        int stitchDropItem;

        while (stitchesLeft > 0) {
            stitchDropItem = 1;
            while (stitchDropItem <= (currentHighestDrop + 1) && stitchesLeft > 0) {
                if (stitchesLeft >= stitchDropItem) {
                    stitchDrops.add(stitchDropItem);
                    stitchesLeft = stitchesLeft - stitchDropItem;
                } else {
                    stitchDropItem = 0;
                }
                stitchDropItem++;
            }
            currentHighestDrop++;
        }

        // Sorting
        Collections.sort(stitchDrops);
        //Log.i(TAG, "" + stitchDrops);
        return stitchDrops;
    }

    public static void armholeDecrease(Context context, LinearLayout ll,
                                       int stitchesToDrop, int totalRows) {
        int hiddenSquares;
        int shownSquares;
        ArrayList stitchDrops = new ArrayList();
        stitchDrops = figureOutStitchDropOrder(stitchesToDrop);

        // add two full length columns
        schematicColumn(context, ll, 0, totalRows);
        schematicColumn(context, ll, 0, totalRows);

        // set initial hidden squares to show
        hiddenSquares = totalRows - (stitchDrops.size() * 2) + 1;
        shownSquares = totalRows - hiddenSquares;

        for (int i = 0; i < stitchDrops.size(); i++) {
            for (int j = 0; j < ((int) stitchDrops.get(i)); j++) {
                schematicColumn(context, ll, hiddenSquares, shownSquares);
            }
            hiddenSquares = hiddenSquares + 2;
            shownSquares = totalRows - hiddenSquares;
        }
    }

    public static void backNeck() {
        // TODO - figure out how this works

    }
}
