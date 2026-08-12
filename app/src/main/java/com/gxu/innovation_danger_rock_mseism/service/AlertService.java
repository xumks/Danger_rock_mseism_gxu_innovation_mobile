package com.gxu.innovation_danger_rock_mseism.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.IBinder;

import androidx.annotation.Nullable;

import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.event.AlertSoundStateEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class AlertService extends Service {

    private MediaPlayer mMediaPlayer;

    @Override
    public void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
        mMediaPlayer = MediaPlayer.create(getApplication(), R.raw.alert_sound_level2);
        mMediaPlayer.setLooping(true);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        stopForeground(true);
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String CHANNEL_ONE_ID = "CHANNEL_ONE_ID";
        String CHANNEL_ONE_NAME= "CHANNEL_ONE_ID";
        NotificationChannel notificationChannel= null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            notificationChannel = new NotificationChannel(CHANNEL_ONE_ID, CHANNEL_ONE_NAME, NotificationManager.IMPORTANCE_HIGH);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(Color.RED);
            notificationChannel.setShowBadge(true);
            notificationChannel.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
            NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            manager.createNotificationChannel(notificationChannel);
        }

        Notification.Builder builder;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            builder = new Notification.Builder(this, CHANNEL_ONE_ID);
        }else {
            builder = new Notification.Builder(this);
        }

        builder.setLargeIcon(BitmapFactory.decodeResource(this.getResources(), R.mipmap.ic_app_icon_512px))
                .setContentTitle("西大创新微震监测系统")
                .setSmallIcon(R.mipmap.ic_app_icon_512px)
                .setContentText("正在后台运行")
                .setWhen(System.currentTimeMillis());
        Notification notification = builder.build();
        notification.defaults = Notification.DEFAULT_SOUND;
        startForeground(100, notification);

        return super.onStartCommand(intent, flags, startId);
    }

    @Subscribe
    public void onAlertSoundStateEventArrived(AlertSoundStateEvent event){
        if (!event.isStart()){
            //停止播放背景提示声
            stopPlayingMusic();
        }else {
            //根据不同的等级播放不同的音乐
            switch (event.getLevel()){
                default:
                case 1:{
                    stopPlayingMusic();
                    mMediaPlayer.start();
                    break;
                }
            }
        }
    }

    private void stopPlayingMusic(){
        if (mMediaPlayer.isPlaying()){
            mMediaPlayer.pause();
            mMediaPlayer.seekTo(0);
        }
    }
}
