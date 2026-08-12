package com.gxu.innovation_danger_rock_mseism.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import butterknife.ButterKnife;
import butterknife.Unbinder;

public abstract class BaseFragment extends Fragment {

    private Unbinder mUnbinder;

    protected abstract int getContentViewId();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(getContentViewId(), container, false);
        mUnbinder = ButterKnife.bind(this, root);
        initView(root);
        return root;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initData(savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null){
            mUnbinder.unbind();
        }
    }

    /**
     * 页面跳转（无额外数据）
     * @param clz 需要打开的Activity Class
     */
    protected void startActivity(Class<?> clz){
        startActivity(clz, null);
    }

    /**
     * 页面跳转（有额外数据）
     * @param clz 需要打开的Activity Class
     * @param bundle Bundle数据
     */
    protected void startActivity(Class<?> clz, Bundle bundle){
        Intent intent = new Intent();
        intent.setClass(getContext(), clz);
        if (bundle != null){
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    protected void initView(View root){}

    protected void initData(@Nullable Bundle savedInstanceState){}
}
