package com.gxu.innovation_danger_rock_mseism.ui.adapter;

import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismWaveDigest;
import com.gxu.innovation_danger_rock_mseism.ui.activity.MSeismWaveListActivity;

import java.util.List;

import androidx.annotation.LongDef;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import butterknife.BindView;

public class MSeismWaveListAdapter extends BaseQuickAdapter<MSeismWaveDigest, BaseViewHolder> {

    private final String[] colors = new String[]{"#8BC34A", "#C1C1C1"};

    private int state;
    private TextView product_name;
    private BaseViewHolder helper_new;
    private List<MSeismWaveDigest> items;


    public MSeismWaveListAdapter(@Nullable List<MSeismWaveDigest> data,int show_state) {
        super(R.layout.activity_mseism_wave_list_item, data);
        state = show_state;
    }

    @Override
    protected void convert(@NonNull BaseViewHolder helper, MSeismWaveDigest item) {
        helper_new = helper;
        if(state == 1){
            helper.getView(R.id.activity_mseism_wave_item_p_arrived_timestamp).setVisibility(View.VISIBLE);
            helper.getView(R.id.activity_mseism_wave_item_s_arrived_timestamp).setVisibility(View.VISIBLE);
        }
        if (state == 0){
            helper.getView(R.id.activity_mseism_wave_item_p_arrived_timestamp).setVisibility(View.GONE);
            helper.getView(R.id.activity_mseism_wave_item_s_arrived_timestamp).setVisibility(View.GONE);
        }
        helper.setText(R.id.activity_mseism_wave_item_id, item.getId()+"");
        helper.setText(R.id.activity_mseism_wave_item_product_name, item.getProduct_name());
        helper.setText(R.id.activity_mseism_wave_item_device_name, item.getDevice_name());
        helper.setText(R.id.activity_mseism_wave_item_p_arrived_timestamp, item.getP_arrived_timestamp());
        helper.setText(R.id.activity_mseism_wave_item_s_arrived_timestamp, item.getS_arrived_timestamp());
        helper.setText(R.id.activity_mseism_wave_item_receive_time, item.getReceive_time());
        helper.setText(R.id.activity_mseism_wave_item_View_waveform, "查看波形");
        helper.addOnClickListener(R.id.activity_mseism_wave_item_View_waveform);
    }

    public void set_state(int show_state){
        state = show_state;
    }
}
