package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.bigkoo.pickerview.TimePickerView;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismDeviceDisplay;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismProductEntity;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismAnalysisViewModel;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismDeviceViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import butterknife.BindView;

public class MSeismSignalLivenessActivity extends BaseActivity {

    private MSeismDeviceViewModel mMSeismDeviceViewModel;
    private MSeismAnalysisViewModel mSeismAnalysisViewModel;

    HashMap<String,List<String>> product_device=new HashMap<String,List<String>>();
    ArrayList<String>all_product_name;
    ArrayList<String>all_device_name;
    PopupWindow popupWindow1;
    PopupWindow popupWindow2;

    String choose_product_name;
    String choose_device_name;
    String current_time;

    @BindView(R.id.productname)
    Button produce_name;
    @BindView(R.id.waveStartTime)
    Button wave_StartTime;
    @BindView(R.id.waveEndTime)
    Button wave_EndTime;
    @BindView(R.id.search_wave)
    Button Button_search_wave;
    @BindView(R.id.linechart)
    LineChart mLineChart;

    @Override
    protected int getContentViewId() {
        return R.layout.activity_mseism_analysis_liveness_activity;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        produce_name.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                initProductPopWindow();
            }
        });

        wave_StartTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                initimePickerView(0);
            }
        });

        wave_EndTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                initimePickerView(1);
            }
        });

        Button_search_wave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mSeismAnalysisViewModel.fetchSignalLiveness(choose_product_name, choose_device_name,
                        wave_StartTime.getText().toString(), wave_EndTime.getText().toString());
            }
        });
    }

    @Override
    protected void initData() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date date = new Date(System.currentTimeMillis());
        current_time=simpleDateFormat.format(date);
        wave_EndTime.setText(current_time);

        //获取产品和设备的名称
        mMSeismDeviceViewModel = new ViewModelProvider(this).get(MSeismDeviceViewModel.class);
        mSeismAnalysisViewModel = new ViewModelProvider(this).get(MSeismAnalysisViewModel.class);

        mMSeismDeviceViewModel.getObservableProductDeviceList().observe(this, resp -> {
            List<MSeismProductEntity> products = resp.getPayload().getProducts();
            all_product_name=new ArrayList<String>();
            for (MSeismProductEntity product: products){
                all_device_name=new ArrayList<String>();
                all_product_name.add(product.getName());
                Log.d("testdata", product.getName());
                for(MSeismDeviceDisplay deviceDisplay:product.getDevices())
                {
                    all_device_name.add(deviceDisplay.getName());
                    Log.d("testdata", deviceDisplay.getName());
                }
                product_device.put(product.getName(),all_device_name);
            }
        });

        mSeismAnalysisViewModel.getObservableLivenessDisplayResp().observe(this, resp -> {
            List<Integer> activities = resp.getPayload().getActivities();
            List<String> timeslots = resp.getPayload().getTimeslots();

            ArrayList<Entry> values = new ArrayList<>();
            for(int i=0;i<activities.size();i++)
            {
                values.add(new Entry(i,activities.get(i)));
            }

            LineDataSet set=new LineDataSet(values,"微震信号活跃度");
            set.setColor(Color.RED);
            set.setDrawCircles(false);
            ArrayList<ILineDataSet> dataSets = new ArrayList<>();
            dataSets.add(set);
            LineData chartData = new LineData(dataSets);
            mLineChart.setData(chartData);
            mLineChart.invalidate();
        });

        mMSeismDeviceViewModel.fetchProductDeviceList();
        mSeismAnalysisViewModel.fetchSignalLiveness("微震监测装置01", "micro_seism_1",
                "2021.06.20.00.00.00", current_time);
    }

    private void initProductPopWindow(){
        View contentView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.activity_product_device_popupwindow, null);
        ListView listView =(ListView) contentView.findViewById(R.id.activity_product_list);
        popupWindow1 = new PopupWindow(findViewById(R.id.activity_mseism_wave_list_main), 400, 700);
        popupWindow1.setContentView(contentView);
        if(all_product_name.isEmpty())
            Toast.makeText(this,"请检查网络状态",Toast.LENGTH_SHORT).show();
        else {
            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, all_product_name);
            listView.setAdapter(adapter);
            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    choose_product_name = all_product_name.get(i);
                    List<String> alldevice = product_device.get(choose_product_name);
                    initDevicePopWindow(alldevice);
                }
            });
        }
        popupWindow1.setFocusable(true);
        popupWindow1.showAsDropDown(produce_name);

    }

    private void initDevicePopWindow(List<String>data){
        View contentView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.activity_product_device_popupwindow, null);
        ListView listView =(ListView) contentView.findViewById(R.id.activity_product_list);
        popupWindow2 = new PopupWindow(findViewById(R.id.activity_mseism_wave_list_main), 400, 700);
        popupWindow2.setContentView(contentView);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, data);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                choose_device_name=all_device_name.get(i);
                produce_name.setText(choose_product_name+"/"+data.get(i));
                Log.d("testdata", choose_product_name+"/"+data.get(i));
                popupWindow1.dismiss();
                popupWindow2.dismiss();
            }
        });
        popupWindow2.setFocusable(true);
        popupWindow2.showAsDropDown(produce_name,400,0);
    }

    public void initimePickerView(int state)
    {
        TimePickerView pvTime = new TimePickerView.Builder(this, new TimePickerView.OnTimeSelectListener() {
            @Override
            public void onTimeSelect(Date date, View v) {//选中事件回调
                SimpleDateFormat formatter  =  new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
                String  strTime  =  formatter.format(date);
                if(state==0)
                    wave_StartTime.setText(strTime);
                else if (state==1)
                    wave_EndTime.setText(strTime);
            }
        })
                .build();
        pvTime.setDate(Calendar.getInstance());//注：根据需求来决定是否使用该方法（一般是精确到秒的情况），此项可以在弹出选择器的时候重新设置当前时间，避免在初始化之后由于时间已经设定，导致选中时间与当前时间不匹配的问题。
        pvTime.show();

    }
}
