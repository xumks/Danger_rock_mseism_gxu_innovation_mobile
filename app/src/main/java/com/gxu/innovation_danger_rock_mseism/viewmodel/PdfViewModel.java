package com.gxu.innovation_danger_rock_mseism.viewmodel;

import com.gxu.innovation_danger_rock_mseism.data.response.PdfDiaryFileResp;
import com.gxu.innovation_danger_rock_mseism.data.response.PdfDiaryListResp;
import com.gxu.innovation_danger_rock_mseism.model.PdfDiaryDataModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PdfViewModel extends ViewModel {

    private final MutableLiveData<PdfDiaryListResp> ObservablePdfDiaryList;
    private final MutableLiveData<PdfDiaryFileResp> ObservablePdfDiaryFile;

    public PdfViewModel(){
        ObservablePdfDiaryList = new MutableLiveData<>();
        ObservablePdfDiaryFile=new MutableLiveData<>();
        EventBus.getDefault().register(this);
    }

    public MutableLiveData<PdfDiaryListResp> getObservablePdfDiaryListResp() {
        return ObservablePdfDiaryList;
    }

    public MutableLiveData<PdfDiaryFileResp> getObservablePdfDiaryFileResp() {
        return ObservablePdfDiaryFile;
    }

    public void fetchPdfDiaryList(){
        PdfDiaryDataModel.getInstance().fetchPdfDiaryList();
    }
    public void fetchPdfDiaryFile(int fid,String pdfname){
        PdfDiaryDataModel.getInstance().getpdffile(fid,pdfname);
    }
    public void uploadPdfFile(File file,String shorFileName,String fileDiscription)
    {
        PdfDiaryDataModel.getInstance().uploadPdfFile(file,shorFileName,fileDiscription);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFetchedPdfDiaryListFinished(PdfDiaryListResp resp){
        ObservablePdfDiaryList.setValue(resp);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFetchedPdfDiaryFileFinished(PdfDiaryFileResp resp){
        ObservablePdfDiaryFile.setValue(resp);
    }
}
