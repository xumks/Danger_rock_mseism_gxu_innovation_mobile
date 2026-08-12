package com.gxu.innovation_danger_rock_mseism.ui.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class BackgroundArcDrawable extends Drawable {

    private Paint mPaint;
    private Rect mRect;

    public BackgroundArcDrawable() {
        mPaint = new Paint();
        mPaint.setAntiAlias(true);
        mPaint.setDither(true);
        mPaint.setColor(Color.parseColor("#2196F3"));
    }

    @Override
    protected void onBoundsChange(Rect bounds) {
        this.mRect = bounds;
    }

    @Override
    public void draw(@NonNull Canvas canvas) {
        Rect aboveRect = new Rect(0, 0, mRect.right,  mRect.bottom/2+1);
        canvas.drawRect(aboveRect, mPaint);

        RectF belowRect = new RectF(-100, 0, mRect.right+100, mRect.bottom);
        canvas.drawArc(belowRect, 0, 180, true, mPaint);
    }

    @Override
    public void setAlpha(int alpha) {
        mPaint.setAlpha(alpha);
    }

    @Override
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        mPaint.setColorFilter(colorFilter);
    }

    @Override
    public int getOpacity() {
        return PixelFormat.OPAQUE;
    }
}
