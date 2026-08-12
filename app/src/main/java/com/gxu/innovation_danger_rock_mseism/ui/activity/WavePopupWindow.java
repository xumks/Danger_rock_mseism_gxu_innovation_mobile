package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismWaveDigest;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismSingelWaveResp;
import com.gxu.innovation_danger_rock_mseism.network.IMSeismAPI;
import com.gxu.innovation_danger_rock_mseism.network.RetrofitManager;
import com.gxu.innovation_danger_rock_mseism.ui.adapter.MSeismWaveListAdapter;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismWaveViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import butterknife.ButterKnife;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class WavePopupWindow extends PopupWindow{

    public int now_position1;
    private List<MSeismWaveDigest> data;
    private IMSeismAPI iMSeismAPI;
    private View contentView;
    private String current_receive;

    public WavePopupWindow(MSeismWaveListActivity context, List<Entry> values,int now_position,MSeismWaveListAdapter mAdapter_new){
        super(context);
        initView(context, values);
        now_position1 = now_position;
        data = mAdapter_new.getData();
        current_receive = mAdapter_new.getItem(now_position1).getReceive_time();

        contentView = LayoutInflater.from(context.getApplicationContext()).inflate(R.layout.activity_single_wave_show_popupwindow, null);
        draw(contentView,values,current_receive);

        iMSeismAPI = RetrofitManager.getRetrofit().create(IMSeismAPI.class);//lhk添加
        Button pre_btn = (Button) contentView.findViewById(R.id.pre_btn);
        pre_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(now_position1 == 0){
                    Toast.makeText(context, "已经是首个波形了", Toast.LENGTH_SHORT).show();
                }else {
                    now_position1 = now_position1 - 1;
                    int pre_id = data.get(now_position1).getId();
                    String str = mAdapter_new.getItem(now_position1).getReceive_time();
                    fetchSingleData(contentView,pre_id,str);
                }
            }
        });
        Button next_btn = (Button) contentView.findViewById(R.id.next_btn);
        next_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(now_position1 == (data.size() - 1)){
                    Toast.makeText(context,"请退回列表，并滑动到最后重新刷新",Toast.LENGTH_LONG).show();
                }else {
                    now_position1 = now_position1 + 1;
                    int next_id = data.get(now_position1).getId();
                    String str = mAdapter_new.getItem(now_position1).getReceive_time();
                    fetchSingleData(contentView,next_id,str);
                }
            }
        });
    }

    //防止代码冗余
    public void draw(View contentView,List<Entry> values,String receive_time){
        LineChart lineChart=(contentView.findViewById(R.id.chart1));
        LineDataSet set=new LineDataSet(values,receive_time);
        set.setColor(Color.RED);
        set.setDrawCircles(false);
        ArrayList<ILineDataSet> dataSets = new ArrayList<>();
        dataSets.add(set);
        LineData chartData = new LineData(dataSets);
        lineChart.setData(chartData);
        lineChart.invalidate();

        setWidth(WindowManager.LayoutParams.MATCH_PARENT);
        setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
        setContentView(contentView);
        setFocusable(true);
    }

    //网络请求单个波形的数据
    public void fetchSingleData(View contentView,int waveId,String receive_time){
        Call<MSeismSingelWaveResp> call = iMSeismAPI.fetchSingleMSeismWave(waveId);
        call.enqueue(new Callback<MSeismSingelWaveResp>() {
            @Override
            public void onResponse(Call<MSeismSingelWaveResp> call, Response<MSeismSingelWaveResp> response) {
                MSeismSingelWaveResp resp=response.body();
                List<Float> single_data = resp.getPayload().getData();
                ArrayList<Entry> single_values = new ArrayList<>();
                for(int i=0;i<single_data.size();i++)
                {
                    single_values.add(new Entry(i,single_data.get(i)));
                }
                draw(contentView,single_values,receive_time);
            }
            @Override
            public void onFailure(Call<MSeismSingelWaveResp> call, Throwable t) {
            }
        });
    }


    private void initView(MSeismWaveListActivity context, List<Entry> values) {
    }





}
