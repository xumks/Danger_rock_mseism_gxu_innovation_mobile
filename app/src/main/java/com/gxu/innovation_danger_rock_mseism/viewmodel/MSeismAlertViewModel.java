package com.gxu.innovation_danger_rock_mseism.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gxu.innovation_danger_rock_mseism.data.response.MSeismAlertListResp;
import com.gxu.innovation_danger_rock_mseism.model.MSeismDataModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MSeismAlertViewModel extends ViewModel {

    private final MutableLiveData<MSeismAlertListResp> mObservableMSeismAlertList;

    public MSeismAlertViewModel(){
        mObservableMSeismAlertList = new MutableLiveData<>();
        EventBus.getDefault().register(this);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        EventBus.getDefault().unregister(this);
    }

    public MutableLiveData<MSeismAlertListResp> getObservableMSeismAlertList() {
        return mObservableMSeismAlertList;
    }

    public void fetchHistoryAlertList(){
        MSeismDataModel.getInstance().fetchMSeismHistoryAlertList();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onHistoryAlertEvent(MSeismAlertListResp resp){
        mObservableMSeismAlertList.setValue(resp);
    }
}
