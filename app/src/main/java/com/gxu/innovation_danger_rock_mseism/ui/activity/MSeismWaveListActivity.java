package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;

import com.bigkoo.pickerview.TimePickerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismDeviceDisplay;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismProductEntity;
import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismWaveDigest;
import com.gxu.innovation_danger_rock_mseism.ui.adapter.MSeismWaveListAdapter;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismDeviceViewModel;
import com.gxu.innovation_danger_rock_mseism.viewmodel.MSeismWaveViewModel;

import org.jetbrains.annotations.NotNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class MSeismWaveListActivity extends BaseActivity{

    private MSeismWaveViewModel mSeismWaveViewModel;
    private MSeismDeviceViewModel mMSeismDeviceViewModel;
    private MSeismWaveListAdapter mAdapter;
    private List<MSeismWaveDigest> data;
    PopupWindow popupWindow1;
    PopupWindow popupWindow2;
    PopupWindow popupWindow3;
    String choose_product_name;
    String choose_device_name;
    HashMap<String,List<String>> product_device=new HashMap<String,List<String>>();
    ArrayList<String>all_product_name;
    ArrayList<String>all_device_name;
    String current_time;
    int state_loadmore=0;
    int loadpage=0;

    //lhk
    private List<MSeismWaveDigest> now_show_DataList;
    int now_position;
    private String current_receive;

    @BindView(R.id.activity_mseism_list_main_rv)
    RecyclerView mRecyclerView;

    @BindView(R.id.productname)
    Button produce_name;

    @BindView(R.id.waveStartTime)
    Button wave_StartTime;

    @BindView(R.id.waveEndTime)
    Button wave_EndTime;

    @BindView(R.id.search_wave)
    Button Button_search_wave;

    @BindView(R.id.ib_top)
    FloatingActionButton ib_top;

    @BindView(R.id.show_mode)
    Button detail_show;

    private int show_state;//0表示简单显示，1表示详细显示

    @Override
    protected int getContentViewId() {
        return R.layout.activity_mseism_wave_list_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        setToolbarTitle("微震信号波形列表");

        show_state = 0;//刚开始为简单显示

        data = new ArrayList<>();
        View headView = getLayoutInflater().inflate(R.layout.activity_mseism_wave_list_item, null);
        Log.d("lhktest1","来过几次activity");
        mAdapter = new MSeismWaveListAdapter(data,show_state);
        mAdapter.addHeaderView(headView);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mRecyclerView.setAdapter(mAdapter);

        mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull @NotNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                LinearLayoutManager manager = (LinearLayoutManager) recyclerView.getLayoutManager();
                int firstVisibleItemPosition = manager.findFirstVisibleItemPosition();
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    // 判断是否滚动超过一屏
                    if (firstVisibleItemPosition == 0) {
                        ib_top.hide();
                    } else {
                        //显示回到顶部按钮
                        ib_top.show();
                    }//获取RecyclerView滑动时候的状态
                }
            }
        });

        //判断用户上滑回到顶部，然后将TextView及时渲染变化。
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            mRecyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() {
                @Override
                public void onScrollChange(View v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                    if (scrollY == 0){
                        if (show_state == 1){
                            TextView p_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_s_arrived_timestamp);//不能提到if外面，否则不显示
                            TextView s_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_p_arrived_timestamp);
                            p_arr.setVisibility(View.VISIBLE);
                            s_arr.setVisibility(View.VISIBLE);
                            mAdapter.notifyDataSetChanged();//刷新页面
                        }else if (show_state == 0){
                            TextView p_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_s_arrived_timestamp);
                            TextView s_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_p_arrived_timestamp);
                            p_arr.setVisibility(View.GONE);
                            s_arr.setVisibility(View.GONE);
                            mAdapter.notifyDataSetChanged();
                        }
                    }
                }
            });
        }


        ib_top.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //回到顶部
                mRecyclerView.scrollToPosition(0);
            }
        });


        mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            @Override
            public void onItemChildClick(BaseQuickAdapter adapter, View view, int position) {
                switch (view.getId())
                {
                    //查询单个波形
                    case R.id.activity_mseism_wave_item_View_waveform:
                        now_position = position;
                        MSeismWaveDigest mSeismWaveDigest=(MSeismWaveDigest)adapter.getItem(position);
                        current_receive = mSeismWaveDigest.getReceive_time();
                        int i=mSeismWaveDigest.getId();
                        mSeismWaveViewModel.fetchSingleMSeismWaveDigest(i);
                        break;
                }
            }
        });



        mAdapter.setOnLoadMoreListener(new BaseQuickAdapter.RequestLoadMoreListener() {
            @Override
            public void onLoadMoreRequested() {
                //这个是适配器自带的上拉加载功能 很方便一个实现方法搞定
                state_loadmore=1;
                loadpage++;
                mSeismWaveViewModel.fetchMSeismWaveDigestList(choose_product_name, choose_device_name,
                        wave_StartTime.getText().toString(), wave_EndTime.getText().toString(), loadpage*10, 10);


            }
        });
        produce_name.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                initProductPopWindow();
            }
        });

        //时间选择器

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
                state_loadmore=0;
                loadpage=0;
                mSeismWaveViewModel.fetchMSeismWaveDigestList(choose_product_name, choose_device_name,
                        wave_StartTime.getText().toString(), wave_EndTime.getText().toString(), 0, 10);
                Log.d("testdata", "查询波形列表");
            }
        });

        detail_show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (show_state == 0){
                    show_state = 1;
                    TextView p_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_s_arrived_timestamp);//不能提到if外面，否则不显示
                    TextView s_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_p_arrived_timestamp);
                    p_arr.setVisibility(View.VISIBLE);
                    s_arr.setVisibility(View.VISIBLE);
                    detail_show.setText("简单显示");
                    mAdapter.set_state(1);
                    mAdapter.notifyDataSetChanged();//刷新页面
                }else if (show_state == 1){
                    show_state = 0;
                    TextView p_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_s_arrived_timestamp);
                    TextView s_arr = (TextView) findViewById(R.id.activity_mseism_wave_item_p_arrived_timestamp);
                    p_arr.setVisibility(View.GONE);
                    s_arr.setVisibility(View.GONE);
                    detail_show.setText("详细显示");
                    mAdapter.set_state(0);
                    mAdapter.notifyDataSetChanged();
                }
            }
        });

    }



    @Override
    protected void initData() {
        //获取当前时间
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date date = new Date(System.currentTimeMillis());
        current_time=simpleDateFormat.format(date);
        wave_EndTime.setText(current_time);
        loadpage=0;

        //监听获取波形列表，刷新UI界面
        mSeismWaveViewModel = new ViewModelProvider(this).get(MSeismWaveViewModel.class);
        mSeismWaveViewModel.getObservableWaveDigestList().observe(this, resp -> {
            //刷新UI列表
            data = resp.getPayload().getData();
            if(state_loadmore==1)
            {
                if (data != null && data.size() != 0) {
                    mAdapter.addData(data);
                    mAdapter.loadMoreComplete();
                }
            }
            else if(state_loadmore==0)
            {
                if (data != null && data.size() != 0){
                    mAdapter.replaceData(data);
                }
                else
                {
                    data=new ArrayList<>();
                    mAdapter.replaceData(data);
                }
            }
        });


//监听单个波形,并以图表形式显示单个波形
        mSeismWaveViewModel.getmObservableWaveDigest().observe(this, resp -> {
            //刷新UI列表
            List<Float>data = resp.getPayload().getData();
            Log.d("testdata", data.size()+"");
            ArrayList<Entry> values = new ArrayList<>();
            for(int i=0;i<data.size();i++)
            {
                values.add(new Entry(i,data.get(i)));
            }
            initSingleWaveWindow(values);
        });

        //获取波形列表
        mSeismWaveViewModel.fetchMSeismWaveDigestList("微震监测装置01", "micro_seism_1",
                "2020.01.01.00.00.00.000-000", current_time, 0, 10);


        //获取产品和设备的名称
        mMSeismDeviceViewModel = new ViewModelProvider(this).get(MSeismDeviceViewModel.class);
        mMSeismDeviceViewModel.getObservableProductDeviceList().observe(this, resp -> {
            List<MSeismProductEntity> products = resp.getPayload().getProducts();
            all_product_name=new ArrayList<String>();
            for (MSeismProductEntity product: products){
                all_device_name=new ArrayList<String>();
                all_product_name.add(product.getName());
//                Log.d("testdata", product.getName());
                for(MSeismDeviceDisplay deviceDisplay:product.getDevices())
                {
                    all_device_name.add(deviceDisplay.getName());
//                    Log.d("testdata", deviceDisplay.getName());
                }
                product_device.put(product.getName(),all_device_name);
            }
        });
        mMSeismDeviceViewModel.fetchProductDeviceList();



    }




    public void initimePickerView(int state)
    {
        TimePickerView pvTime = new TimePickerView.Builder(this, new TimePickerView.OnTimeSelectListener() {
            @Override
            public void onTimeSelect(Date date, View v) {//选中事件回调
                SimpleDateFormat  formatter  =  new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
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


//    private void initSingleWaveWindow(List<Entry>values){
//
//        View contentView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.activity_single_wave_show_popupwindow, null);
//        LineChart lineChart=(contentView.findViewById(R.id.chart1));
//        LineDataSet set=new LineDataSet(values,"单个波形");
//        set.setColor(Color.RED);
//        set.setDrawCircles(false);
//        ArrayList<ILineDataSet> dataSets = new ArrayList<>();
//        dataSets.add(set);
//        LineData chartData = new LineData(dataSets);
//        lineChart.setData(chartData);
//        lineChart.invalidate();
//
//        popupWindow3 = new PopupWindow(findViewById(R.id.activity_mseism_wave_list_main),1000,1000);
//        popupWindow3.setWidth(WindowManager.LayoutParams.MATCH_PARENT);
//        popupWindow3.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
//        popupWindow3.setContentView(contentView);
//        popupWindow3.setFocusable(true);
//        popupWindow3.showAsDropDown(wave_StartTime);
//
//    }

    private void initSingleWaveWindow(List<Entry>values){
        popupWindow3 = new WavePopupWindow(MSeismWaveListActivity.this, values,now_position,mAdapter);
        popupWindow3.showAsDropDown(wave_StartTime);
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
                //choose_device_name=all_device_name.get(i);
                produce_name.setText(choose_product_name+"/"+data.get(i));
                choose_device_name=data.get(i);
                Log.d("testdata", choose_product_name+"/"+choose_device_name);
                popupWindow1.dismiss();
                popupWindow2.dismiss();
            }
        });
        popupWindow2.setFocusable(true);
        popupWindow2.showAsDropDown(produce_name,400,0);

    }




}
