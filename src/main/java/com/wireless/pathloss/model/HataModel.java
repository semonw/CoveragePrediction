package com.wireless.pathloss.model;

import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

/**
 * Okumura-Hata 传播模型
 * 适用于宏蜂窝，频率范围: 150-1500MHz
 *
 * 公式: L = 69.55 + 26.16log10(f) - 13.82log10(hb) - a(hm)
 *            + (44.9 - 6.55log10(hb))log10(d)
 */
public class HataModel implements PropagationModel {

    // 频率范围限制
    private static final double MIN_FREQ = 150;
    private static final double MAX_FREQ = 1500;

    // 距离范围限制
    private static final double MIN_DISTANCE = 1.0;
    private static final double MAX_DISTANCE = 20.0;

    @Override
    public double calcPathLoss(PropagationParameters params) {
        params.validate();

        double f = params.getFrequency();   // MHz
        double d = params.getDistance();    // km
        double hb = params.getBsHeight();   // m
        double hm = params.getMsHeight();   // m

        // 参数范围检查
        if (f < MIN_FREQ || f > MAX_FREQ) {
            throw new IllegalArgumentException(
                String.format("Hata模型频率范围: %.0f-%.0f MHz", MIN_FREQ, MAX_FREQ));
        }
        if (d < MIN_DISTANCE || d > MAX_DISTANCE) {
            throw new IllegalArgumentException(
                String.format("Hata模型距离范围: %.1f-%.1f km", MIN_DISTANCE, MAX_DISTANCE));
        }

        // 移动台修正因子 a(hm)
        double aHm = calculateMobileCorrection(f, hm, params.getEnvironment());

        // 基站修正因子
        double hbCorrection = 13.82 * Math.log10(hb);

        // 距离修正因子
        double distanceCorrection = (44.9 - 6.55 * Math.log10(hb)) * Math.log10(d);

        // Hata公式
        double pathLoss = 69.55 + 26.16 * Math.log10(f) - hbCorrection - aHm + distanceCorrection;

        return pathLoss;
    }

    /**
     * 计算移动台修正因子
     */
    private double calculateMobileCorrection(double f, double hm, EnvironmentType env) {
        double aHm;

        if (f <= 200) {
            // 小城市
            aHm = (1.1 * Math.log10(f) - 0.7) * hm - (1.56 * Math.log10(f) - 0.8);
        } else {
            switch (env) {
                case LARGE_CITY:
                    // 大城市
                    if (f >= 300) {
                        aHm = 8.29 * Math.pow(Math.log10(1.54 * hm), 2) - 1.1;
                    } else {
                        aHm = 3.2 * Math.pow(Math.log10(11.75 * hm), 2) - 4.97;
                    }
                    break;
                default:
                    // 中等城市/郊区/农村
                    aHm = (1.1 * Math.log10(f) - 0.7) * hm - (1.56 * Math.log10(f) - 0.8);
            }
        }

        return aHm;
    }

    @Override
    public String getModelName() {
        return "Okumura-Hata";
    }

    @Override
    public String getDescription() {
        return "Okumura-Hata模型，适用于宏蜂窝，频率150-1500MHz";
    }

    @Override
    public boolean isApplicable(PropagationParameters params) {
        double f = params.getFrequency();
        double d = params.getDistance();
        return f >= MIN_FREQ && f <= MAX_FREQ && d >= MIN_DISTANCE && d <= MAX_DISTANCE;
    }
}
