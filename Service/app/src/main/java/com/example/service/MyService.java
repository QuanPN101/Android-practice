package com.example.service;

import static android.media.MediaPlayer.create;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.provider.MediaStore;

public class MyService extends Service {
    MediaPlayer myms;
    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }

    //Khoi tao doi tuong ma service quan ly
    @Override
    public void onCreate() {
        super.onCreate();
         myms = MediaPlayer.create(MyService.this, R.raw.myms);
         myms.setLooping(true);
    }

    //ham dung khoi dong service quan ly
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        myms.start();
        return super.onStartCommand(intent, flags, startId);
    }

    //ham dung de dung doi tuuong
    @Override
    public void onDestroy() {
        super.onDestroy();
        myms.stop();
    }
}