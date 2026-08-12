package com.gxu.innovation_danger_rock_mseism.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gxu.innovation_danger_rock_mseism.data.response.MSeismCountRateDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismLivenessDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismRockCrackEnergyDisplayResp;
import com.gxu.innovation_danger_rock_mseism.model.MSeismDataModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MSeismAnalysisViewModel extends ViewModel {

    private MutableLiveData<MSeismLivenessDisplayResp> mObservableLivenessDisplayResp;
    private MutableLiveData<MSeismCountRateDisplayResp> mObservableCountRateDisplayResp;
    private MutableLiveData<MSeismRockCrackEnergyDisplayResp> mObservableCountRockCrackEnergyDisplayResp;

    public MSeismAnalysisViewModel(){
        mObservableLivenessDisplayResp = new MutableLiveData<>();
        mObservableCountRateDisplayResp = new MutableLiveData<>();
        mObservableCountRockCrackEnergyDisplayResp=new MutableLiveData<>();
        EventBus.getDefault().register(this);
    }

    public MutableLiveData<MSeismLivenessDisplayResp> getObservableLivenessDisplayResp() {
        return mObservableLivenessDisplayResp;
    }

    public MutableLiveData<MSeismCountRateDisplayResp> getObservableCountRateDisplayResp() {
        return mObservableCountRateDisplayResp;
    }

    public MutableLiveData<MSeismRockCrackEnergyDisplayResp> getObservableCountRockCrackEnergyDisplayResp() {
        return mObservableCountRockCrackEnergyDisplayResp;
    }


    public void fetchSignalLiveness(String productName, String deviceName,
                                    String start, String end){
        MSeismDataModel.getInstance().fetchMSeismSignalLiveness(productName, deviceName, start, end);
    }

    public void fetchSignalCountRate(String productName, String deviceName,
                                     String start, String end){
        MSeismDataModel.getInstance().fetchMSeismSignalCountRate(productName, deviceName, start, end);
    }

    public void fetchSignalRockCrackEnergy(String productName, int total_day){

        MSeismDataModel.getInstance().fetchSinoseismSignalCountRockCrackEnergy(productName, total_day);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onLivenessDisplayResp(MSeismLivenessDisplayResp resp){
        mObservableLivenessDisplayResp.setValue(resp);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onCountRateDisplayResp(MSeismCountRateDisplayResp resp){
        mObservableCountRateDisplayResp.setValue(resp);
    }
}
