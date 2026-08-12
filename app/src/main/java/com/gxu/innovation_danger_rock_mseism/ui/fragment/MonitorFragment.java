package com.gxu.innovation_danger_rock_mseism.ui.fragment;

import android.view.View;
import androidx.cardview.widget.CardView;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.ui.activity.DailyReportActivity;
import com.gxu.innovation_danger_rock_mseism.ui.activity.MSeismAlertListActivity;
import com.gxu.innovation_danger_rock_mseism.ui.activity.MSeismAnalysisActivity;
import com.gxu.innovation_danger_rock_mseism.ui.activity.MSeismDeviceStateListActivity;
import com.gxu.innovation_danger_rock_mseism.ui.activity.MSeismWaveListActivity;

import butterknife.BindView;


public class MonitorFragment extends BaseFragment implements View.OnClickListener {

    @BindView(R.id.fragment_monitor_mseism_wave_card)
    CardView mMSeismWaveCard;
    @BindView(R.id.fragment_monitor_history_warning_card)
    CardView mHistoryWarningCard;
    @BindView(R.id.fragment_monitor_device_state_card)
    CardView mDeviceStateCard;
    @BindView(R.id.fragment_monitor_daily_card)
    CardView mDailyCard;
    @BindView(R.id.fragment_monitor_analysis_card)
    CardView mAnalysisCard;

    @Override
    protected int getContentViewId() {
        return R.layout.fragment_monitor_main;
    }

    @Override
    protected void initView(View root) {
        super.initView(root);
        mMSeismWaveCard.setOnClickListener(this);
        mHistoryWarningCard.setOnClickListener(this);
        mDeviceStateCard.setOnClickListener(this);
        mDailyCard.setOnClickListener(this);
        mAnalysisCard.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.fragment_monitor_mseism_wave_card:{
                startActivity(MSeismWaveListActivity.class);
                break;
            }

            case R.id.fragment_monitor_history_warning_card:{
                startActivity(MSeismAlertListActivity.class);
                break;
            }

            case R.id.fragment_monitor_device_state_card:{
                startActivity(MSeismDeviceStateListActivity.class);
                break;
            }

            case R.id.fragment_monitor_daily_card:{
                startActivity(DailyReportActivity.class);
                break;
            }

            case R.id.fragment_monitor_analysis_card:{
                startActivity(MSeismAnalysisActivity.class);
                break;
            }
        }
    }
}
