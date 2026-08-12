package com.gxu.innovation_danger_rock_mseism.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gxu.innovation_danger_rock_mseism.data.response.MSeismSingelWaveResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismWaveDigestListResp;
import com.gxu.innovation_danger_rock_mseism.model.MSeismDataModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MSeismWaveViewModel extends ViewModel {

    private final MutableLiveData<MSeismWaveDigestListResp> mObservableWaveDigestList;
    private final MutableLiveData<MSeismSingelWaveResp> mObservableWaveDigest;

    public MSeismWaveViewModel(){
        mObservableWaveDigestList = new MutableLiveData<>();
        mObservableWaveDigest=new MutableLiveData<>();
        EventBus.getDefault().register(this);
    }

    public MutableLiveData<MSeismWaveDigestListResp> getObservableWaveDigestList() {
        return mObservableWaveDigestList;
    }

    public MutableLiveData<MSeismSingelWaveResp> getmObservableWaveDigest() {
        return mObservableWaveDigest;
    }

    public void fetchMSeismWaveDigestList(String productName, String deviceName,
                                          String start, String end, int offset, int size){
        MSeismDataModel.getInstance().fetchMSeismWaveDigestList(productName, deviceName, start, end, offset, size);
    }


    public void fetchSingleMSeismWaveDigest(int wave_id){
        MSeismDataModel.getInstance().fetchSingleMSeismWaveDigest(wave_id);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFetchedWaveDigestListFinished(MSeismWaveDigestListResp resp){
        mObservableWaveDigestList.setValue(resp);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void fetchSingleMSeismWaveDigest(MSeismSingelWaveResp resp){
        mObservableWaveDigest.setValue(resp);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        EventBus.getDefault().unregister(this);
    }
}
