package com.gxu.innovation_danger_rock_mseism.ui.adapter;

import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismDeviceDisplay;

import java.util.List;

public class DeviceStateListAdapter extends BaseQuickAdapter<MSeismDeviceDisplay, BaseViewHolder> {

    private final String[] colors = new String[]{"#8BC34A", "#C1C1C1"};

    public DeviceStateListAdapter(@Nullable List<MSeismDeviceDisplay> data) {
        super(R.layout.activity_mseism_device_state_list_item, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder helper, MSeismDeviceDisplay item) {
        helper.setText(R.id.activity_mseism_device_state_list_item_product_name, item.getProduct_name());
        helper.setText(R.id.activity_mseism_device_state_list_item_device_name, item.getName());
        helper.setText(R.id.activity_mseism_device_state_list_item_state, item.getState() == 1 ? "在线" : "离线");
        if(item.getIdleTime().equals("-1")){
            helper.setText(R.id.activity_mseism_device_state_list_item_idletime,
                    "未采集");
        }else{
            double idletime = Long.parseLong(item.getIdleTime())/(1000.0);
            if(idletime <= 60.0){
                helper.setText(R.id.activity_mseism_device_state_list_item_idletime,
                        "距离上次采集已空闲:"+String.format("%.2f",idletime)+"s");
            }else if(idletime > 60){
                idletime/=60.0;
                if(idletime <= 60){
                    helper.setText(R.id.activity_mseism_device_state_list_item_idletime,
                            "距离上次采集已空闲超过"+String.format("%.2f",idletime)+"min");
                }else{
                    idletime/=60.0;
                    helper.setText(R.id.activity_mseism_device_state_list_item_idletime,
                            "距离上次采集已空闲超过"+String.format("%.2f",idletime)+"h");
                }
            }

        }

        if (item.getState() == 1){
            helper.setBackgroundColor(R.id.activity_mseism_device_state_list_item_bg, Color.parseColor(colors[0]));
        }else {
            helper.setBackgroundColor(R.id.activity_mseism_device_state_list_item_bg, Color.parseColor(colors[1]));
        }
    }
}
