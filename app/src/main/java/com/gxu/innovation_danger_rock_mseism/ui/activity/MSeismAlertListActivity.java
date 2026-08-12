package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismAlertEntity;
import com.gxu.innovation_danger_rock_mseism.ui.adapter.HistoryAlertListAdapter;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismAlertViewModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class MSeismAlertListActivity extends BaseActivity{

    @BindView(R.id.activity_mseism_alert_list_main_rv)
    RecyclerView mRecyclerView;

    private List<MSeismAlertEntity> mData;
    private HistoryAlertListAdapter mAdapter;
    private MSeismAlertViewModel mViewModel;

    @Override
    protected int getContentViewId() {
        return R.layout.activity_mseism_alert_list_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        setToolbarTitle("历史预警信息");
        mData = new ArrayList<>();
        mAdapter = new HistoryAlertListAdapter(mData);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mRecyclerView.setAdapter(mAdapter);
    }

    @Override
    protected void initData() {
        mViewModel = new ViewModelProvider(this).get(MSeismAlertViewModel.class);
        mViewModel.getObservableMSeismAlertList().observe(this, resp -> {
            List<MSeismAlertEntity> data = resp.getPayload().getAlerts();
            if (data != null && data.size() != 0){
                mData.addAll(data);
                mAdapter.notifyDataSetChanged();
            }
        });
        mViewModel.fetchHistoryAlertList();
    }
}
