package com.gxu.innovation_danger_rock_mseism.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.data.bean.PdfDiaryDisplay;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class PdfDiaryListAdapter extends BaseQuickAdapter<PdfDiaryDisplay, BaseViewHolder> {

    private final String[] colors = new String[]{"#8BC34A", "#C1C1C1"};

    public PdfDiaryListAdapter(@Nullable List<PdfDiaryDisplay> data) {
        super(R.layout.activity_pdf_diary_list_item, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder helper, PdfDiaryDisplay item) {
        helper.setText(R.id.activity_pdf_dairy_list_item_diary_id, item.getPdfId()+"");
        helper.setText(R.id.activity_pdf_dairy_list_item_diary_uptime, item.getuploadTime());
        helper.setText(R.id.activity_pdf_dairy_list_item_diary_name, item.getPdfName());
        helper.setText(R.id.activity_pdf_dairy_list_item_diary_uploader, item.getUploader());

    }
}
