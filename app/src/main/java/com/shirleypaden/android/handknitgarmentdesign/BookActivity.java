package com.shirleypaden.android.handknitgarmentdesign;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import java.util.List;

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
        amazonUrl = "amzn://apps/android?s=shirley%20paden%20knitwear%20design%20workshop";
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_VIEW);
        intent.addCategory(Intent.CATEGORY_BROWSABLE);
        intent.setData(Uri.parse(amazonUrl));

        // TODO - fix so this loads the amazon app
        PackageManager manager = this.getPackageManager();
        List<ResolveInfo> infos = manager.queryIntentActivities(intent, 0);
        Log.i("PACKAGE MANAGER", "Size is " + infos.size());
        if (infos.size() > 0) {
            //There is an Application(s) can handle the intent
        } else {
            //No Application can handle the intent, so we load the webpage on Chrome
            amazonUrl = "http://www.amazon.com/gp/mas/dl/android?s=shirley%20paden%20";
            amazonUrl += "knitwear%20design%20workshop";
            intent.setData(Uri.parse(amazonUrl));
        }
        startActivity(intent);
    }
}
