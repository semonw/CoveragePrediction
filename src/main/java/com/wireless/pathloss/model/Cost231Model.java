package com.wireless.pathloss.model;

import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

/**
 * COST 231 Hata 传播模型
 * 适用于城市微蜂窝，频率范围: 150-2000MHz
 * 是Okumura-Hata模型的扩展
 * <p>
 * 公式: L = 46.3 + 33.9log10(f) - 13.82log10(hb) - a(hm)
 * + (44.9 - 6.55log10(hb))log10(d) + CM
 */
public class Cost231Model implements PropagationModel {

    private static final double MIN_FREQ = 1500;
    private static final double MAX_FREQ = 2000;
    private static final double MIN_DISTANCE = 1.0;
    private static final double MAX_DISTANCE = 20.0;

    @Override
    public double calcPathLoss(PropagationParameters params) {
        params.validate();

        double f = params.getFrequency();
        double d = params.getDistance();
        double hb = params.getBsHeight();
        double hm = params.getMsHeight();

        if (f < MIN_FREQ || f > MAX_FREQ) {
            throw new IllegalArgumentException(String.format("COST 231模型频率范围: %.0f-%.0f MHz", MIN_FREQ, MAX_FREQ));
        }

        // 移动台修正因子 a(Hm)
        double aHm = getMobileHmCorrection(params.getEnvironment(), f, hm);

        // 城市修正因子 Cm
        double cm = getCityCorrection(params.getEnvironment());

        // COST 231 公式
        double pathLoss = 46.3 + 33.9 * Math.log10(f) - 13.82 * Math.log10(hb) - aHm + (44.9 - 6.55 * Math.log10(hb)) * Math.log10(d) + cm;

        return pathLoss;
    }

    /**
     * 计算移动台天线高度修正因子
     *
     * @param env
     * @param f
     * @param hm
     * @return
     */
    private double getMobileHmCorrection(EnvironmentType env, double f, double hm) {
        if (Math.abs(hm - 1.5) < 1e-6) {
            return 0d;
        }
        switch (env) {
            case MEDIUM_CITY:
                return (1.11 * Math.log10(f) - 0.7) - (1.56 * Math.log10(f) - 0.08);//中小城市
            case LARGE_CITY:
                return 3.2 * Math.pow(Math.log10(11.75 * hm), 2.0) - 4.9;  // 大城市
            default:
                return 0.0;   // 其他，默认为1~1.5m之间
        }
    }

    /**
     * COST231-Hata模型相对于Okumura-Hata模型主要增加了一个校正因子Cm
     *
     * @param env
     * @return
     */
    private double getCityCorrection(EnvironmentType env) {
        switch (env) {
            case LARGE_CITY:
                return 3.0;  // 大城市
            default:
                return 0.0;   // 其他
        }
    }

    @Override
    public String getModelName() {
        return "COST 231 Hata";
    }

    @Override
    public String getDescription() {
        return "COST 231 Hata模型，适用于城市微蜂窝，频率1500-2000MHz";
    }

    @Override
    public boolean isApplicable(PropagationParameters params) {
        return params.getFrequency() >= MIN_FREQ && params.getFrequency() <= MAX_FREQ;
    }
}
