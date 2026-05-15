package com.mikeshaggy.task1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import java.util.Locale;

public class BmiChartView extends View {

    private static final float[] BMI_DATA = {24.8f, 24.3f, 23.9f, 24.5f, 23.2f, 22.8f, 22.4f};
    private static final String[] LABELS  = {"01/04", "08/04", "15/04", "22/04", "29/04", "06/05", "13/05"};

    private static final float Y_MIN = 20f;
    private static final float Y_MAX = 27f;

    private Paint linePaint;
    private Paint fillPaint;
    private Paint dotPaint;
    private Paint axisPaint;
    private Paint gridPaint;
    private Paint xLabelPaint;
    private Paint yLabelPaint;
    private Paint valuePaint;

    private final Path fillPath = new Path();
    private final Path linePath = new Path();
    private final float[] px = new float[BMI_DATA.length];
    private final float[] py = new float[BMI_DATA.length];

    public BmiChartView(Context context) {
        super(context);
        init();
    }

    public BmiChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public BmiChartView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        float density = getResources().getDisplayMetrics().density;

        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.parseColor("#6200EE"));
        linePaint.setStrokeWidth(3f * density);
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeJoin(Paint.Join.ROUND);
        linePaint.setStrokeCap(Paint.Cap.ROUND);

        fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        fillPaint.setColor(Color.parseColor("#206200EE"));
        fillPaint.setStyle(Paint.Style.FILL);

        dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dotPaint.setColor(Color.parseColor("#6200EE"));
        dotPaint.setStyle(Paint.Style.FILL);

        axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        axisPaint.setColor(Color.DKGRAY);
        axisPaint.setStrokeWidth(1.5f * density);

        gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gridPaint.setColor(Color.parseColor("#DDDDDD"));
        gridPaint.setStrokeWidth(1f);

        xLabelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        xLabelPaint.setColor(Color.DKGRAY);
        xLabelPaint.setTextSize(11f * density);
        xLabelPaint.setTextAlign(Paint.Align.CENTER);

        yLabelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        yLabelPaint.setColor(Color.DKGRAY);
        yLabelPaint.setTextSize(10f * density);
        yLabelPaint.setTextAlign(Paint.Align.RIGHT);

        valuePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        valuePaint.setColor(Color.parseColor("#6200EE"));
        valuePaint.setTextSize(10f * density);
        valuePaint.setTextAlign(Paint.Align.CENTER);
        valuePaint.setFakeBoldText(true);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float density = getResources().getDisplayMetrics().density;
        float w = getWidth();
        float h = getHeight();

        float padLeft   = 44f * density;
        float padRight  = 16f * density;
        float padTop    = 24f * density;
        float padBottom = 40f * density;

        float chartW = w - padLeft - padRight;
        float chartH = h - padTop - padBottom;

        int gridCount = 5;
        for (int i = 0; i <= gridCount; i++) {
            float fraction = (float) i / gridCount;
            float yVal    = Y_MIN + fraction * (Y_MAX - Y_MIN);
            float yPx     = padTop + chartH - fraction * chartH;

            canvas.drawLine(padLeft, yPx, padLeft + chartW, yPx, gridPaint);
            canvas.drawText(
                    String.format(Locale.US, "%.0f", yVal),
                    padLeft - 6f * density, yPx + 4f * density, yLabelPaint);
        }

        canvas.drawLine(padLeft, padTop, padLeft, padTop + chartH, axisPaint);
        canvas.drawLine(padLeft, padTop + chartH, padLeft + chartW, padTop + chartH, axisPaint);

        int n = BMI_DATA.length;
        float xStep = chartW / (n - 1);
        for (int i = 0; i < n; i++) {
            px[i] = padLeft + i * xStep;
            py[i] = padTop + chartH - ((BMI_DATA[i] - Y_MIN) / (Y_MAX - Y_MIN)) * chartH;
        }

        fillPath.reset();
        fillPath.moveTo(px[0], padTop + chartH);
        for (int i = 0; i < n; i++) {
            fillPath.lineTo(px[i], py[i]);
        }
        fillPath.lineTo(px[n - 1], padTop + chartH);
        fillPath.close();
        canvas.drawPath(fillPath, fillPaint);

        linePath.reset();
        linePath.moveTo(px[0], py[0]);
        for (int i = 1; i < n; i++) {
            linePath.lineTo(px[i], py[i]);
        }
        canvas.drawPath(linePath, linePaint);

        float dotRadius = 5f * density;
        for (int i = 0; i < n; i++) {
            canvas.drawCircle(px[i], py[i], dotRadius, dotPaint);
            canvas.drawText(
                    String.format(Locale.US, "%.1f", BMI_DATA[i]),
                    px[i], py[i] - 8f * density, valuePaint);
            canvas.drawText(LABELS[i],
                    px[i], padTop + chartH + 28f * density, xLabelPaint);
        }
    }
}
