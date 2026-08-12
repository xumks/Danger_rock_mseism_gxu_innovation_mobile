package com.gxu.innovation_danger_rock_mseism.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.gxu.innovation_danger_rock_mseism.data.response.LoginResponse;
import com.gxu.innovation_danger_rock_mseism.model.UserModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LoginViewModel extends ViewModel {

    private final MutableLiveData<LoginResponse> mObservableLoginResp;
    private final MutableLiveData<Boolean> mObservableHasToken;

    public LoginViewModel(){
        mObservableLoginResp = new MutableLiveData<>();
        mObservableHasToken = new MutableLiveData<>();
        EventBus.getDefault().register(this);
    }

    public MutableLiveData<LoginResponse> getObservableLoginResp() {
        return mObservableLoginResp;
    }

    public MutableLiveData<Boolean> getObservableHasToken() {
        return mObservableHasToken;
    }

    public void login(String username, String password){
        UserModel.getInstance().login(username, password);
    }

    public void bindResID(String username, String password,String resid){
        UserModel.getInstance().bindResID(username, password,resid);
    }


    public void getLoginState(){
        String token = UserModel.getInstance().getToken();
        if (token != null && !token.equals("")){
            mObservableHasToken.setValue(true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onLoginResponse(LoginResponse response){
        mObservableLoginResp.setValue(response);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        EventBus.getDefault().unregister(this);

    }
}
