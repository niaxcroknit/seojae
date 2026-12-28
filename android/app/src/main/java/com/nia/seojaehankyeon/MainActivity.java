package com.nia.seojaehankyeon;

import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    /** 진짜 배너 광고 단위 ID (AdMob). 출시용 빌드에서만 쓰고, ▶로 실행하면 테스트 광고가 나와요. */
    private static final String AD_UNIT = "ca-app-pub-2486517051650098/4003897878";

    private AdBar adBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        boolean dark = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        // [앱 화면 / 광고]를 위아래로 나눠요. 글자를 입력하는 동안은 광고가 숨어요.
        View screen = (View) getBridge().getWebView().getParent();
        adBar = AdBar.attach(this, screen, getBridge().getWebView(), AD_UNIT,
                "true", Color.parseColor(dark ? "#141615" : "#F5F6F4"), true);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adBar != null) adBar.resume();
    }

    @Override
    public void onPause() {
        if (adBar != null) adBar.pause();
        super.onPause();
    }

    @Override
    public void onDestroy() {
        if (adBar != null) adBar.destroy();
        super.onDestroy();
    }
}
