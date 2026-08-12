package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.content.Intent;
import android.os.Bundle;

import com.github.barteksc.pdfviewer.PDFView;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.viewmodel.PdfViewModel;

import java.io.File;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import butterknife.BindView;

public class DailyReportShowActivity extends BaseActivity {
    @BindView(R.id.pdfshow_view)
    PDFView pdfView1;
    private File file;
    private PdfViewModel pdfViewModel;
    @Override
    protected int getContentViewId() {
        return R.layout.activity_pdf_diary_show;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return true;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        setToolbarTitle("监测日报显示");
    }

    @Override
    protected void initData() {

        Intent intent = getIntent();
        Bundle bundle=intent.getExtras();
        int pdfid=bundle.getInt("PdfFileid");
        String uploadTime=bundle.getString("uploadTime");
        String tmp_pdfname=bundle.getString("PdfFilename");
        final String pdfname=tmp_pdfname+"_"+uploadTime;

        pdfViewModel = new ViewModelProvider(this).get(PdfViewModel.class);
        pdfViewModel.getObservablePdfDiaryFileResp().observe(this, resp -> {
            file = resp.getPayload();
            pdfView1.fromFile(file).load();
        });
        pdfViewModel.fetchPdfDiaryFile(pdfid,pdfname);
    }




}
