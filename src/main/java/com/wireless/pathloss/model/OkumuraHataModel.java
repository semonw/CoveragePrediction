package com.wireless.pathloss.model;

import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

public class OkumuraHataModel implements PropagationModel {
    private final double MIN_FEQ = 150;
    private final double MAX_FEQ = 1500;

    @Override
    public double calcPathLoss(PropagationParameters params) {
        EnvironmentType env = params.getEnvironment();

        double f = params.getFrequency();
        double hb = params.getBsHeight();
        double hm = params.getMsHeight();
        double d = params.getDistance();
        double ahm = getMobileHmCorrection(env, f, hm);

        double cityPL =
                69.55 + 26.16 * Math.log10(f) - 13.82 * Math.log10(hb) - ahm + (44.9 - 6.55 * Math.log10(hb)) * Math.log10(d);

        switch (env) {
            case MEDIUM_CITY:
            case LARGE_CITY:
                return cityPL;
            case SUBURBAN:
                double Lm = cityPL - 2 * Math.pow(Math.log10(f / 28), 2.0) - 5.4;
                return Lm;
            case RURAL:
                Lm = cityPL - 4.78 * Math.pow(Math.log10(f), 2.0) - 18.33 * Math.log10(f) - 40.98;
                return Lm;
            default:
                return 0.0;

        }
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
        switch (env) {
            case MEDIUM_CITY:
                return (1.11 * Math.log10(f) - 0.7) - (1.56 * Math.log10(f) - 0.08);//中小城市
            case LARGE_CITY:
                //频率小于200MHz
                if (f <= 200) {
                    return 8.29 * Math.pow(Math.log10(1.54 * hm), 2.0) - 1.1;
                } else if (f >= 400) {
                    return 3.2 * Math.pow(Math.log10(11.75 * hm), 2.0) - 4.97;
                } else {
                    return 3.2 * Math.pow(Math.log10(11.75 * hm), 2.0) - 4.9;
                }
            default:
                return 0.0;   // 其他，默认为1~1.5m之间
        }
    }

    @Override
    public String getModelName() {
        return "Okumura-Hata Model";
    }

    @Override
    public String getDescription() {
        return "奥村Hata模型";
    }

    @Override
    public boolean isApplicable(PropagationParameters params) {
        double f = params.getFrequency();
        if (f >= MIN_FEQ && f <= MAX_FEQ) {
            return true;
        }
        return false;
    }
}
