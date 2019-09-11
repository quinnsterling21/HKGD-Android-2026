package com.shirleypaden.android.handknitgarmentdesign;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class BookActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_book);
        setSupportActionBar(toolbar);
        if(getSupportActionBar() != null) {
            // This adds the back arrow in the action bar
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        final Button button = (Button) findViewById(R.id.button_buy_book);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                loadAmznAppOrSite();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                // This is the left arrow in the action bar, and this gives that arrow functionality
                this.finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void loadAmznAppOrSite() {
        String amazonUrl;
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_VIEW);
        intent.addCategory(Intent.CATEGORY_BROWSABLE);
        try {
            // Try using Amazon shopping app
            //amazonUrl = "com.amazon.mobile.shopping://www.amazon.com/dp/1596687967";
            amazonUrl = "com.amazon.mobile.shopping://www.amazon.com/products/1596687967/";
            intent.setData(Uri.parse(amazonUrl));
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            // Amazon app is not installed so use Chrome
            amazonUrl = "http://www.amazon.com/dp/1596687967/";
            intent.setData(Uri.parse(amazonUrl));
            startActivity(intent);
        }

        /*PackageManager manager = this.getPackageManager();
        List<ResolveInfo> infos = manager.queryIntentActivities(intent, 0);
        if (infos.size() > 0) {
            //There is an Application(s) can handle the intent
        } else {
            //No Application can handle the intent, so we load the webpage on Chrome
        }*/
    }
}
