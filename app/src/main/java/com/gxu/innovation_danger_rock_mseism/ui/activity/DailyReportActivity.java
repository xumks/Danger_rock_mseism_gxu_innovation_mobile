package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;

import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.PdfDiaryDisplay;
import com.gxu.innovation_danger_rock_mseism.ui.adapter.PdfDiaryListAdapter;
import com.gxu.innovation_danger_rock_mseism.viewmodel.PdfViewModel;

import java.util.ArrayList;
import java.util.List;

public class DailyReportActivity extends BaseActivity {
    private PdfViewModel pdfViewModel;

    private List<PdfDiaryDisplay> pdfData;
    private PdfDiaryListAdapter pdfAdapter;

    @BindView(R.id.activity_pdf_diary_list_main_rv)
    RecyclerView mRecyclerView;

    @Override
    protected int getContentViewId() {
        return R.layout.activity_pdf_diary_list_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        setToolbarTitle("监测日报");

        pdfData=new ArrayList<>();
        pdfAdapter = new PdfDiaryListAdapter(pdfData);

        pdfAdapter.setOnItemClickListener((adapter, view, position) -> {
            Bundle bundle=new Bundle();
            bundle.putInt("PdfFileid",pdfData.get(position).getPdfId());
            bundle.putString("PdfFilename",pdfData.get(position).getPdfName());
            bundle.putString("uploadTime",pdfData.get(position).getuploadTime());
            startActivity(DailyReportShowActivity.class,bundle);
        });

        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mRecyclerView.setAdapter(pdfAdapter);


    }

    @Override
    protected void initData() {

       pdfViewModel = new ViewModelProvider(this).get(PdfViewModel.class);
       pdfViewModel.getObservablePdfDiaryListResp().observe(this, resp -> {
            List<PdfDiaryDisplay> diarys = resp.getPayload().getData();
           if (diarys != null && diarys.size() != 0) {
             pdfAdapter.replaceData(diarys);
           }
        });
        pdfViewModel.fetchPdfDiaryList();
    }


    @OnClick({R.id.Refresh_diary,R.id.upload_diary })
    public void onViewClicked(View view){
        switch (view.getId()){
            case R.id.Refresh_diary:
                Log.d("testdata", "点击了刷新");
                pdfViewModel.fetchPdfDiaryList();
                 break;
            case R.id.upload_diary:
                startActivity(UploadDiaryActivity.class);
                break;
        }
    }




}
