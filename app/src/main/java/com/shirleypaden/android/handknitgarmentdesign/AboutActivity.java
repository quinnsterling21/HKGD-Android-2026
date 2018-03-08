package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.shirleypaden.android.handknitgarmentdesign.customclasses.AboutShirleyLeadingMarginSpan2;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_activity_about);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        if (false) {
            // Set to True if we want to use this
            // Wrap text around imageview (not really working)
            // Perhaps try this next time: https://stackoverflow.com/questions/45626957/flow-textview-around-image

            //ImageView thumbnailView = (ImageView) findViewById(R.id.iv_about_shirley);
            //TextView messageView = (TextView) findViewById(R.id.tv_about_shirley);
            //String text = getString(R.string.about_shirley);
            //FlowTextHelper.tryFlowText(text, thumbnailView, messageView, this);
        }

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendMail();
            }
        });
    }

    private void sendMail() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("message/rfc822");
        i.putExtra(Intent.EXTRA_EMAIL  , new String[]{"shirley@shirleypaden.com"});
        i.putExtra(Intent.EXTRA_SUBJECT, "Handknit garment design (Android)");
        i.putExtra(Intent.EXTRA_TEXT   , "Hi Shirley, \n\n");
        try {
            startActivity(Intent.createChooser(i, "Choose email client to send message..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(AboutActivity.this, "There are no email clients installed.", Toast.LENGTH_SHORT).show();
        }
    }

}

class FlowTextHelper {

    private static boolean mNewClassAvailable;

    static {
        // Froyo 2.2, API level 8
        if (Build.VERSION.SDK_INT >= 8) {
            mNewClassAvailable = true;
        } else {
            mNewClassAvailable = false;
        }
    }

    public static void tryFlowText(String text, View thumbnailView, TextView messageView, Context ctx){
        // There is nothing I can do for older versions, so just return
        if(!mNewClassAvailable) return;

        // Get height and width of the image and height of the text line
        DisplayMetrics displaymetrics = new DisplayMetrics();
        ((Activity)ctx).getWindowManager().getDefaultDisplay().getMetrics(displaymetrics);
        int screenWidth = displaymetrics.widthPixels;
        int screenHeight = displaymetrics.heightPixels;
        //Log.i("DEBUG", "W: " + screenWidth + " | H: " + screenHeight);
        thumbnailView.measure(screenWidth, screenHeight);
        int height = thumbnailView.getMeasuredHeight();
        int width = thumbnailView.getMeasuredWidth();
        //Log.i("DEBUG", "W: " + width + " | H: " + height);
        float textLineHeight = messageView.getPaint().getTextSize();
        //Log.i("DEBUG", "Line Height: " + textLineHeight);

        // Set the span according to the number of lines and width of the image
        int lines = (int) Math.ceil(height / textLineHeight);
        //For an html text you can use this line: SpannableStringBuilder ss = (SpannableStringBuilder)Html.fromHtml(text);
        SpannableString ss = new SpannableString(text);
        ss.setSpan(new AboutShirleyLeadingMarginSpan2(lines, width), 0, ss.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        messageView.setText(ss);

        // Align the text with the image by removing the rule that the text is to the right of the image
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams)messageView.getLayoutParams();
        int[]rules = params.getRules();
        rules[RelativeLayout.RIGHT_OF] = 0;
    }
}
