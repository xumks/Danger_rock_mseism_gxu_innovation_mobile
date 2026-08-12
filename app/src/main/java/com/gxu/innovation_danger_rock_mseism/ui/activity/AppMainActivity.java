package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.os.Bundle;
import android.os.Environment;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.ui.adapter.AppFragmentPagerAdapter;
import com.gxu.innovation_danger_rock_mseism.ui.fragment.AccountFragment;
import com.gxu.innovation_danger_rock_mseism.ui.fragment.MonitorFragment;
import com.gxu.innovation_danger_rock_mseism.ui.widget.BottomNavigationController;
import com.xiaomi.mipush.sdk.MiPushClient;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class AppMainActivity extends BaseActivity{

    @BindView(R.id.activity_main_tablayout)
    TabLayout mTabLayout;
    @BindView(R.id.activity_main_viewpager)
    ViewPager mViewPager;
    @BindView(R.id.activity_main_toolbar)
    Toolbar mToolbar;

    private Fragment mMonitorFragment;
    private Fragment mAccountFragment;
    private List<Fragment> mFragmentList;


    @Override
    protected int getContentViewId() {
        return R.layout.activity_app_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return false;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        super.initView(savedInstanceState);

        String resid1= MiPushClient.getRegId(this);
        Log.d("resid", "resid:"+resid1);


        mMonitorFragment = new MonitorFragment();
        mAccountFragment = new AccountFragment();

        mFragmentList = new ArrayList<>();
        mFragmentList.add(mMonitorFragment);
        mFragmentList.add(mAccountFragment);

        String sdCardPath = Environment.getExternalStorageDirectory().getAbsolutePath();
        String pdfSavedPath = sdCardPath.concat(File.separator).concat(getPackageName());
        File pdfSavedFolder = new File(pdfSavedPath);
        if (!pdfSavedFolder.exists()){
            if(pdfSavedFolder.mkdir()){
                Log.d("cylog", "PDF根目录创建成功");
            }else {
                Log.d("cylog", "PDF根目录创建失败");
            }
        }
        //pdfView.fromAsset("OHEM.pdf").load();
        final File[] pdfFiles = pdfSavedFolder.listFiles();
        if (pdfFiles != null && pdfFiles.length > 0){
            for (File f: pdfFiles){
                //pdfView.fromFile(f.getAbsoluteFile()).load();
                Log.d("pdfpath", "PDF根目录下的PDF文件：" + f.getAbsolutePath());
                Log.d("cylog", "PDF根目录下的PDF文件：" + f.getName());
            }
        }else {
            Log.d("cylog", "PDF根目录为空");
        }


        AppFragmentPagerAdapter adapter = new AppFragmentPagerAdapter(getSupportFragmentManager(), mFragmentList);
        mViewPager.setAdapter(adapter);

        BottomNavigationController.use(mTabLayout).toolbar(mToolbar).associateWith(mViewPager);
    }
}
