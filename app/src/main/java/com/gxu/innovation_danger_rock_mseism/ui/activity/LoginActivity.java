package com.gxu.innovation_danger_rock_mseism.ui.activity;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.githang.statusbar.StatusBarCompat;
import com.gxu.innovation_danger_rock_mseism.R;
import com.gxu.innovation_danger_rock_mseism.viewmodel.LoginViewModel;
import com.xiaomi.mipush.sdk.MiPushClient;

import butterknife.BindView;
import butterknife.OnClick;

public class LoginActivity extends BaseActivity{

    @BindView(R.id.activity_login_main_username_et)
    EditText mUsernameEt;
    @BindView(R.id.activity_login_main_password_et)
    EditText mPasswordEt;
    @BindView(R.id.activity_login_main_login_btn)
    Button mLoginButton;
    @BindView(R.id.activity_login_main_findpsw_btn)
    Button mFindPswButton;
    @BindView(R.id.activity_login_main_test_btn)
    Button mTestButton;
    @BindView(R.id.activity_login_main_root_container)
    View mRootView;
    private LoginViewModel mViewModel;
    @Override
    protected int getContentViewId() {
        return R.layout.activity_login_main;
    }

    @Override
    protected boolean useSupportedToolbar() {
        return false;
    }

    @Override
    protected void initView(@Nullable Bundle savedInstanceState) {
        StatusBarCompat.setTranslucent(getWindow(), true);
    }

    @Override
    protected void initData() {


        mViewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        mViewModel.getObservableLoginResp().observe(this, response -> {
            if (response.getHttpCode() == 2000){
                //登录成功，保存token到本地
                String username = mUsernameEt.getText().toString();
                String password = mPasswordEt.getText().toString();
                String resid=MiPushClient.getRegId(this);
                mViewModel.bindResID(username,password,resid);
                saveToken(response.getPayload().getToken());
                startActivity(AppMainActivity.class);
                finish();
            }else {
                //login failure,show some error messages
                Toast.makeText(LoginActivity.this,"账号或者密码错误，请重试！",Toast.LENGTH_SHORT).show();
                //enable login button
                mLoginButton.setEnabled(true);
            }
        });
        mViewModel.getObservableHasToken().observe(this, flag -> {
            if (flag){
                startActivity(AppMainActivity.class);
                finish();
            }
        });

        mViewModel.getLoginState();

    }

    private void doLogin(){
        mLoginButton.setEnabled(false);
        String username = mUsernameEt.getText().toString();
        String password = mPasswordEt.getText().toString();

        if (username.equals("") && password.equals("")){
            mUsernameEt.setError(getResources().getString(R.string.activity_login_main_no_username));
            mPasswordEt.setError(getResources().getString(R.string.activity_login_main_no_password));
        }else if (username.equals("")){
            mUsernameEt.setError(getResources().getString(R.string.activity_login_main_no_username));
        }else if (password.equals("")){
            mPasswordEt.setError(getResources().getString(R.string.activity_login_main_no_password));
        }else {
            mViewModel.login(username, password);
            return;
        }
        mLoginButton.setEnabled(true);

    }

    @OnClick({R.id.activity_login_main_login_btn, R.id.activity_login_main_findpsw_btn,
            R.id.activity_login_main_register_btn, R.id.activity_login_main_test_btn})
    public void onViewClicked(View view){
        switch (view.getId()){
            case R.id.activity_login_main_login_btn:{
                doLogin();
                break;
            }

            case R.id.activity_login_main_findpsw_btn:{
                //startActivity(RetrievePasswordActivity.class);
                break;
            }

            case R.id.activity_login_main_register_btn:{
                //startActivity(RegisterActivity.class);
                break;
            }

            case R.id.activity_login_main_test_btn:{
                break;
            }
        }
    }

    @SuppressLint("ApplySharedPref")
    private void saveToken(String token){
        SharedPreferences sp = getSharedPreferences("LoginInformation", 0);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("token", token);
        if (!editor.commit()){
            Toast.makeText(LoginActivity.this,"保存Token失败！",Toast.LENGTH_SHORT).show();
        }
    }
}
