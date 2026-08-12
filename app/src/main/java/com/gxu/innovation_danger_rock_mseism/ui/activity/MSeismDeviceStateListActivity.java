package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismDeviceDisplay;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismProductEntity;
import com.gxu.innovation_danger_rock_mseism.ui.adapter.DeviceStateListAdapter;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismDeviceViewModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class MSeismDeviceStateListActivity extends BaseActivity{

    @BindView(R.id.activity_mseism_device_state_list_main_rv)
    RecyclerView mRecyclerView;

    private MSeismDeviceViewModel mMSeismDeviceViewModel;
    private DeviceStateListAdapter mAdapter;
    private List<MSeismDeviceDisplay> mData;

    @Override
    protected int getContentViewId() {
        return R.layout.activity_mseism_device_state_list_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        setToolbarTitle("微震监测设备状态");

        mData = new ArrayList<>();
        mAdapter = new DeviceStateListAdapter(mData);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mRecyclerView.setAdapter(mAdapter);
    }

    @Override
    protected void initData() {
        mMSeismDeviceViewModel = new ViewModelProvider(this).get(MSeismDeviceViewModel.class);
        mMSeismDeviceViewModel.getObservableProductDeviceList().observe(this, resp -> {
            List<MSeismProductEntity> products = resp.getPayload().getProducts();
            List<MSeismDeviceDisplay> devices = new ArrayList<>();
            if (products != null && products.size() != 0){
                for (MSeismProductEntity product: products){
                    devices.addAll(product.getDevices());
                }
                mAdapter.addData(devices);
            }
        });
        mMSeismDeviceViewModel.fetchProductDeviceList();
    }
}
