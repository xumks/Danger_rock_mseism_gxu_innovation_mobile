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

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismProductEntity;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismAnalysisViewModel;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismDeviceViewModel;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import butterknife.BindView;

public class MSeismSignalCountRockCrackEnergyActivity extends BaseActivity {

    private MSeismDeviceViewModel mMSeismDeviceViewModel;
    private MSeismAnalysisViewModel mSeismAnalysisViewModel;

    ArrayList<String> all_product_name;
    ArrayList<Integer> all_total_day;
    PopupWindow popupWindow1;
    PopupWindow popupWindow2;
    String choose_product_name;
    int choose_total_day;


    @BindView(R.id.productname)
    Button produce_name;
    @BindView(R.id.total_day)
    Button total_day;
    @BindView(R.id.analysis_countrockcrackenergy_search_wave)
    Button Button_search_wave;
    @BindView(R.id.barchart)
    BarChart mBarChart;

    @Override
    protected int getContentViewId() {
        return R.layout.activity_mseism_analysis_countrockcrackenergy_activity;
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

        total_day.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iniTotalDayWindow();
            }
        });

        Button_search_wave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mSeismAnalysisViewModel.fetchSignalRockCrackEnergy(choose_product_name,choose_total_day);

            }
        });
    }

    @Override
    protected void initData() {
        choose_product_name="微震监测装置03";
        choose_total_day=1;
        //获取产品和设备的名称
        mMSeismDeviceViewModel = new ViewModelProvider(this).get(MSeismDeviceViewModel.class);
        mSeismAnalysisViewModel = new ViewModelProvider(this).get(MSeismAnalysisViewModel.class);

        mMSeismDeviceViewModel.getObservableProductDeviceList().observe(this, resp -> {
           List<MSeismProductEntity> productEntitys = resp.getPayload().getProducts();

            all_product_name =new ArrayList<>();
           for(int i=0;i<productEntitys.size();i++)
           {
               all_product_name.add(productEntitys.get(i).getName());
           }
        });
        mMSeismDeviceViewModel.fetchProductDeviceList();




        mSeismAnalysisViewModel.getObservableCountRockCrackEnergyDisplayResp().observe(this, resp -> {
            List<Float> rockCrackEnergys = resp.getPayload().getRockcrackenergy();
            List<String> timeslots = resp.getPayload().getTimeslots();
            ArrayList<BarEntry> values = new ArrayList<>();

            Log.d("testdata", rockCrackEnergys.toString());
            for(int i=0;i<rockCrackEnergys.size();i++)
            {
                values.add(new BarEntry(i,Float.valueOf(rockCrackEnergys.get(i))));
            }

            BarDataSet set=new BarDataSet(values,"最进"+choose_total_day+"天的岩石破裂信号的辐射能");
            set.setColor(Color.RED);
            BarData barData=new BarData(set);


            mBarChart.setData(barData);
            mBarChart.getDescription().setEnabled(false);
            mBarChart.invalidate();
//            mBarChart.getDescription().setEnabled(false);


//            ArrayList<ILineDataSet> dataSets = new ArrayList<>();
//            dataSets.add(set);
//            LineData chartData = new LineData(dataSets);
//            mBarChart.setData(chartData);
//            mBarChart.invalidate();
        });

        mSeismAnalysisViewModel.fetchSignalRockCrackEnergy("微震监测装置03", 1);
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
                    produce_name.setText(choose_product_name);
                    popupWindow1.dismiss();
                }
            });
        }
        popupWindow1.setFocusable(true);
        popupWindow1.showAsDropDown(produce_name);

    }


    private void iniTotalDayWindow(){
        all_total_day=new ArrayList<>();
        all_total_day.add(1);
        all_total_day.add(7);
        View contentView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.activity_product_device_popupwindow, null);
        ListView listView =(ListView) contentView.findViewById(R.id.activity_product_list);
        popupWindow2 = new PopupWindow(findViewById(R.id.activity_mseism_wave_list_main), 400, 700);
        popupWindow2.setContentView(contentView);
        ArrayAdapter<Integer> adapter = new ArrayAdapter<Integer>(this, android.R.layout.simple_list_item_1, all_total_day);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                choose_total_day = all_total_day.get(i);
                total_day.setText(choose_total_day+"");
                popupWindow2.dismiss();
            }
        });
        popupWindow2.setFocusable(true);
        popupWindow2.showAsDropDown(total_day);

    }

}
