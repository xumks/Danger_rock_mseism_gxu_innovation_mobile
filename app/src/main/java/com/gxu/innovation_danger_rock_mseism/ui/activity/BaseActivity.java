package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.githang.statusbar.StatusBarCompat;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.event.AlertSoundStateEvent;
import com.gxu.innovation_danger_rock_mseism.event.MSeismAlertEvent;
import com.gxu.innovation_danger_rock_mseism.event.TokenErrorEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import butterknife.ButterKnife;

/**
 *  Activity抽象基类，对Activity常见的操作进行封装
 *  可以直接继承该类来实现自己的Activity。
 *
 *  实现了以下功能：
 *  (1)Toolbar标题栏的封装
 *  (2)设置状态栏颜色的封装
 *  (3)屏幕横竖屏切换的封装
 *  (4)页面跳转的封装
 *
 * @author ChenYu
 * @since 2019.11.05
 * @version test-0.0.2
 * @apiNote This class is now developing.
 */
public abstract class BaseActivity extends AppCompatActivity {

    private Toolbar mToolbar;
    private LinearLayout mRootView;
    private View mContentView;
    private AlertDialog mAlertDialog;

    private static String[] PERMISSIONS_STORAGE = {
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
    };
    protected final String TAG = this.getClass().getSimpleName();

    private static final int REQUEST_EXTERNAL_STORAGE = 1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (useSupportedToolbar()){
            setupView();
        }else {
            setupViewWithoutToolbar();
        }
        EventBus.getDefault().register(this);
        ButterKnife.bind(this);
        initView(savedInstanceState);
        initData();
        getPermission();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        if (getMenuResourceId() == 0)
            return false;
        else {
            getMenuInflater().inflate(getMenuResourceId(), menu);
            return true;
        }
    }

    protected abstract int getContentViewId();

    protected abstract boolean useSupportedToolbar();

    /**
     * 子类重写该方法以便进行视图初始化工作
     * @param savedInstanceState 视图状态
     */
    protected void initView(@Nullable Bundle savedInstanceState){}

    /**
     *  子类重写该方法以便进行数据初始化工作
     */
    protected void initData(){}

    /**
     * 页面跳转（无额外数据）
     * @param clz 需要打开的Activity Class
     */
    protected void startActivity(Class<?> clz){
        startActivity(clz, null);
    }

    /**
     * 页面跳转（有额外数据）
     * @param clz 需要打开的Activity Class
     * @param bundle Bundle数据
     */
    protected void startActivity(Class<?> clz, Bundle bundle){
        Intent intent = new Intent();
        intent.setClass(this, clz);
        if (bundle != null){
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    private void setupView(){
        mRootView = new LinearLayout(this);
        mRootView.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        mRootView.setOrientation(LinearLayout.VERTICAL);

        View view = getLayoutInflater().inflate(R.layout.common_toolbar, mRootView);
        mToolbar = view.findViewById(R.id.common_toolbar);
        setToolbarTitle(getTitle().toString());
        setSupportActionBar(mToolbar);
        mToolbar.setOverflowIcon(getResources().getDrawable(R.mipmap.ic_overflow_button_32px));
        mToolbar.setNavigationIcon(R.mipmap.ic_arrow_back_white);
        mToolbar.setNavigationOnClickListener(this::onNavigationBackClick);
        mToolbar.setOnMenuItemClickListener(this::onMenuItemClick);

        mContentView = getLayoutInflater().inflate(getContentViewId(),mRootView);
        setContentView(mRootView);
        setScreenOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setStatusBarColor(R.color.colorPrimary);
    }

    private void setupViewWithoutToolbar(){
        setContentView(getContentViewId());
        setScreenOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setStatusBarColor(R.color.colorPrimary);
    }

    protected final androidx.appcompat.widget.Toolbar getToolbar(){
        if (!useSupportedToolbar()){
            throw new IllegalStateException("Can not get toolbar from a parent activity with no toolbar.");
        }
        return mToolbar;
    }

    protected void onNavigationBackClick(View view){
        finish();
    }

    protected boolean onMenuItemClick(MenuItem menuItem){
        return false;
    }

    protected int getMenuResourceId(){
        return 0;
    }

    protected final void setToolbarTitle(String title){
        if (mToolbar != null){
            mToolbar.setTitle(title);
        }
    }

    protected final void setToolbarTitle(int titleReId){
        if (mToolbar != null){
            mToolbar.setTitle(titleReId);
        }
    }

    protected final void setStatusBarColor(String color){
        StatusBarCompat.setStatusBarColor(this, Color.parseColor(color));
    }

    protected final void setStatusBarColor(@ColorRes int colorResId){
        StatusBarCompat.setStatusBarColor(this,getResources().getColor(colorResId));
    }

    protected final void setScreenOrientation(int orientation){
        setRequestedOrientation(orientation);
    }

    @SuppressLint("ApplySharedPref")
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onTokenExpiredEvent(TokenErrorEvent event){
        SharedPreferences sharedPreferences = getSharedPreferences("LoginInformation", 0);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("token");
        editor.commit();

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("警告！")
                .setMessage("当前账户已过期，请重新登录！")
                .setPositiveButton("确定", (dialog, which) -> {
                    Intent intent = new Intent(BaseActivity.this, LoginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                })
                .setCancelable(false)
                .create()
                .show();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMSeismAlertEvent(MSeismAlertEvent event){
        if (mAlertDialog != null && mAlertDialog.isShowing()){
            mAlertDialog.dismiss();
        }

        String description = "产品组[" + event.getEntity().getProduct_name() + "." + event.getEntity().getDevice_name() + "]"
                + "监测到超过阈值的微震事件，请核实！";
        mAlertDialog = new AlertDialog.Builder(this)
                .setTitle("微震监测预警")
                .setMessage(description)
                .setPositiveButton("已清楚，关闭警告声", ((dialog, which) -> {
                    EventBus.getDefault().post(new AlertSoundStateEvent(1, false));
                }))
                .setCancelable(false)
                .create();
        mAlertDialog.show();
    }

    public void getPermission(){
        int hasWriteContactsPermission = ContextCompat.checkSelfPermission(this,
                Manifest.permission.READ_EXTERNAL_STORAGE);
        if (hasWriteContactsPermission != PackageManager.PERMISSION_GRANTED) {
            if (!ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.READ_EXTERNAL_STORAGE)) {
                Log.d("yx","get permission");
                ActivityCompat.requestPermissions(this, PERMISSIONS_STORAGE, REQUEST_EXTERNAL_STORAGE);
            }
            Log.d("yx","get permission2");
            ActivityCompat.requestPermissions(this, PERMISSIONS_STORAGE, REQUEST_EXTERNAL_STORAGE);
        }
        Log.d("yx","wait for PERMISSION_GRANTED");
        while (( ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE))!= PackageManager.PERMISSION_GRANTED) {
        }
        Log.d("yx","wait for PERMISSION_GRANTED finish");
    }
}
