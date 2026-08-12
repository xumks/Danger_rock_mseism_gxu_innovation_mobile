package com.gxu.innovation_danger_rock_mseism.ui.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismAlertEntity;
import com.gxu.innovation_danger_rock_mseism.util.TimeUtils;

import java.util.List;

public class HistoryAlertListAdapter extends BaseQuickAdapter<MSeismAlertEntity, BaseViewHolder> {

    public HistoryAlertListAdapter(@Nullable List<MSeismAlertEntity> data) {
        super(R.layout.activity_mseism_alert_list_item, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder helper, MSeismAlertEntity item) {
        helper.setText(R.id.activity_mseism_alert_list_item_product_name, item.getProduct_name());
        helper.setText(R.id.activity_mseism_alert_list_item_device_name, item.getDevice_name());
        helper.setText(R.id.activity_mseism_alert_list_item_activity, "" + item.getWave_count());
        helper.setText(R.id.activity_mseism_alert_list_item_count_rate, "" + item.getCount_rate());
        helper.setText(R.id.activity_mseism_alert_list_item_time, TimeUtils.formatMSeismTime(item.getTimestamp(), true));
    }
}
