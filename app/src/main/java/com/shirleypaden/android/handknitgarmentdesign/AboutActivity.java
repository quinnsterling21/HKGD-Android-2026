package com.shirleypaden.android.handknitgarmentdesign;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.shirleypaden.android.handknitgarmentdesign.customclasses.AboutShirleyLeadingMarginSpan2;

import java.util.List;

public class AboutActivity extends AppCompatActivity {

    Intent emailIntent;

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

        // Grab the items that we might hide
        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        TextView tv_email = (TextView) findViewById(R.id.tv_about_shirley_email);

        // Set up our intent so we can see if there is a proper handler for this intent
        setupEmailIntent();

        if (goodEmailIntentHandler()) {
            // Add the onClickListener for the fab
            fab.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    sendMail();
                }
            });
        } else {
            // Hide references to emailing since we don't have an email client
            fab.setVisibility(View.GONE);
            tv_email.setVisibility(View.GONE);
        }
    }

    private boolean goodEmailIntentHandler() {
        PackageManager packageManager = getPackageManager();
        List<ResolveInfo> activities = packageManager.queryIntentActivities(emailIntent,
                PackageManager.MATCH_DEFAULT_ONLY);
        boolean isIntentSafe = activities.size() > 0;
        return isIntentSafe;
    }

    private void setupEmailIntent() {
        emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("message/rfc822");
        emailIntent.putExtra(Intent.EXTRA_EMAIL  , new String[]{"shirleypadenknits@gmail.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Handknit garment design (Android)");
        emailIntent.putExtra(Intent.EXTRA_TEXT   , "Hi Shirley, \n\n");
    }

    private void sendMail() {
        try {
            startActivity(Intent.createChooser(emailIntent, "Choose email client to send message..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(AboutActivity.this, "There are no email clients installed.", Toast.LENGTH_LONG).show();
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
