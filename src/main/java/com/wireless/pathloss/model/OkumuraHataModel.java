package com.wireless.pathloss.model;

import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

/**
 * 都是奥村模型，在移动通信技术与网络优化（第二版） 和 5G网络全专业规划设计宝典中的公式不一样，现按照第一本来实现
 */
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

        double cellCorrection = getCellCorrection(env, f);
        double terrainCorrection = getTerrainCorrection();

        double passLoss =
                69.55 + 26.161 * Math.log10(f) - 13.821 * Math.log10(hb) - ahm + (44.9 - 6.551 * Math.log10(hb)) * Math.log10(d) + cellCorrection + terrainCorrection;
        return passLoss;
    }

    /**
     * 计算移动台天线高度修正因子 (dB)
     *
     * @param env
     * @param f
     * @param hm
     * @return
     */
    private double getMobileHmCorrection(EnvironmentType env, double f, double hm) {
        switch (env) {
            case MEDIUM_CITY:
                return 1.111 * Math.log10(f) - 0.7 * hm - (1.56 * Math.log10(f) - 0.8);//中小城市
            case LARGE_CITY:
            case SUBURBAN:
            case RURAL:
                //频率小于200MHz
                if (f <= 300) {
                    return 8.29 * Math.pow(Math.log10(1.54 * hm), 2.0) - 1.1;
                } else {
                    return 3.2 * Math.pow(Math.log10(11.75 * hm), 2.0) - 4.97;
                }
            default:
                return 0.0d;
        }
    }

    /**
     * 计算小区校正因子  (dB) (https://www.dedao
     * .cn/ebook/reader?id=ZykJDGjQ7AOLNa642rbP8dkEgemKDwd8dRlwXoVRjpBxl95MJzqvYGynZ18MEl5B)
     *
     * @return
     */
    private double getCellCorrection(EnvironmentType env, double f) {
        switch (env) {
            case MEDIUM_CITY:
            case LARGE_CITY:
                return 0.0;
            case SUBURBAN:
                return -2 * Math.pow(Math.log10(f / 28), 2.0) - 5.4;
            case RURAL:
                return -4.78 * Math.pow(Math.log10(f), 2.0) + 18.33 * Math.log10(f) - 40.98;
        }
        return 0.0;
    }

    /**
     * 计算地形校正因子 (https://www.dedao.cn/ebook/reader?id=ZykJDGjQ7AOLNa642rbP8dkEgemKDwd8dRlwXoVRjpBxl95MJzqvYGynZ18MEl5B)
     *
     * @return
     */
    private double getTerrainCorrection() {
        return 0.0;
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
