package com.gxu.innovation_danger_rock_mseism.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gxu.innovation_danger_rock_mseism.data.response.MSeismProductDeviceListResp;
import com.gxu.innovation_danger_rock_mseism.model.MSeismDataModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MSeismDeviceViewModel extends ViewModel {

    private final MutableLiveData<MSeismProductDeviceListResp> mObservableProductDeviceList;

    public MSeismDeviceViewModel(){
        mObservableProductDeviceList = new MutableLiveData<>();
        EventBus.getDefault().register(this);
    }

    public MutableLiveData<MSeismProductDeviceListResp> getObservableProductDeviceList() {
        return mObservableProductDeviceList;
    }

    public void fetchProductDeviceList(){
        MSeismDataModel.getInstance().fetchMSeismProductDeviceList();
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFetchProductDeviceListFinished(MSeismProductDeviceListResp resp){
        mObservableProductDeviceList.setValue(resp);
    }
}
