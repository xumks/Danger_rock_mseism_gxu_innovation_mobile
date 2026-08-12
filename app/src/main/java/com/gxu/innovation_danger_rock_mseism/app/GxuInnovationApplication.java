package com.gxu.innovation_danger_rock_mseism.app;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gxu.innovation_danger_rock_mseism.network.RetrofitManager;
import com.gxu.innovation_danger_rock_mseism.service.AlertService;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.List;

public class GxuInnovationApplication extends Application implements Application.ActivityLifecycleCallbacks{

    private static final String TAG = GxuInnovationApplication.class.getSimpleName();
    private static final String APP_ID = "2882303761520170579";
    private static final String APP_KEY = "5272017034579";
    private static int activityCount = 0;
    private static Context sContext;
    private Context mContext;
    private Handler mHandler;

    @Override
    public void onCreate() {
        super.onCreate();
        RetrofitManager.init();
        GxuInnovationApplication.sContext = this;
        registerActivityLifecycleCallbacks(this);
        mHandler = new Handler(getMainLooper());
        if (shouldInit()){
            MiPushClient.registerPush(this, APP_ID, APP_KEY);
            MiPushClient.subscribe(this, "com.gxu.innovation_danger_rock_mseism", null);
        }
        startService(new Intent(this, AlertService.class));
    }

    public static Context getAppContext(){
        return sContext;
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
        if (activity.getParent() != null){
            mContext = activity.getParent();
        }else {
            mContext = activity;
        }
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        if (activity.getParent() != null){
            mContext = activity.getParent();
        }else {
            mContext = activity;
        }
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
        activityCount++;
        if (activity.getParent() != null){
            mContext = activity.getParent();
        }else {
            mContext = activity;
        }
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {

    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
        activityCount--;
    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {

    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {

    }

    public static boolean isAppForeground(){
        return activityCount > 0;
    }

    public static void bringToForeground(){
        if (!isAppForeground()){
            ActivityManager activityManager = (ActivityManager) getAppContext().getSystemService(ACTIVITY_SERVICE);
            List<ActivityManager.RunningTaskInfo> taskInfoList = activityManager.getRunningTasks(100);
            for (ActivityManager.RunningTaskInfo taskInfo: taskInfoList){
                if (taskInfo.topActivity.getPackageName().equals(getAppContext().getPackageName())){
                    activityManager.moveTaskToFront(taskInfo.id, 0);
                    break;
                }
            }
        }
    }

    private boolean shouldInit(){
        ActivityManager am = ((ActivityManager) getSystemService(Context.ACTIVITY_SERVICE));
        List<ActivityManager.RunningAppProcessInfo> processInfos = am.getRunningAppProcesses();
        String mainProcessName = getApplicationInfo().processName;
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo info : processInfos) {
            if (info.pid == myPid && mainProcessName.equals(info.processName)) {
                return true;
            }
        }
        return false;
    }
}
