package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;

import com.gxu.innovation_danger_rock_mseism.R;

import butterknife.BindView;
import butterknife.OnClick;

public class MSeismAnalysisActivity extends BaseActivity {

    @BindView(R.id.activity_mseism_analysis_activities)
    Button mActivitiesButton;
    @BindView(R.id.activity_mseism_analysis_countrates)
    Button mCountratesButton;
    @BindView(R.id.activity_mseism_analysis_rockcrackenergy)
    Button mCountRockCrackEnergyn;

    @Override
    protected int getContentViewId() {
        return R.layout.activity_mseism_analysis_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        setToolbarTitle("微震数据分析");
    }

    @Override
    protected void initData() {
        super.initData();
    }

    @OnClick({R.id.activity_mseism_analysis_activities, R.id.activity_mseism_analysis_countrates,R.id.activity_mseism_analysis_rockcrackenergy})
    public void onViewClicked(View view){
        switch (view.getId()){
            case R.id.activity_mseism_analysis_activities:{
                startActivity(MSeismSignalLivenessActivity.class);
                break;
            }

            case R.id.activity_mseism_analysis_countrates:{
                startActivity(MSeismSignalCountrateActivity.class);
                break;
            }

            case R.id.activity_mseism_analysis_rockcrackenergy:{
                startActivity(MSeismSignalCountRockCrackEnergyActivity.class);
                break;
            }
        }
    }
}
