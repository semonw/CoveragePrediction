package com.wireless.pathloss.model;

import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

/**
 * 3GPP TR 38.901 传播模型
 * 适用于5G NR，频率范围: 0.5-100 GHz
 * 支持LOS/NLOS场景
 */
public class Gpp38901Model implements PropagationModel {

    private static final double MIN_FREQ = 500;   // 0.5 GHz
    private static final double MAX_FREQ = 100000; // 100 GHz

    @Override
    public double calcPathLoss(PropagationParameters params) {
        params.validate();

        double f = params.getFrequency();   // MHz
        double d = params.getDistance();    // km
        EnvironmentType env = params.getEnvironment();
        boolean los = params.isLos();

        if (f < MIN_FREQ || f > MAX_FREQ) {
            throw new IllegalArgumentException(
                String.format("3GPP 38.901模型频率范围: %.0f-%.0f MHz", MIN_FREQ, MAX_FREQ));
        }

        double fGHz = f / 1000.0;  // 转换为GHz
        double d3d = d * 1000;     // 转换为m

        // 根据场景选择计算公式
        double pathLoss;
        switch (env) {
            case UMI:
                pathLoss = calculateUMi(fGHz, d3d, los);
                break;
            case UMA:
                pathLoss = calculateUMa(fGHz, d3d, los);
                break;
            case RMA:
                pathLoss = calculateRMA(fGHz, d3d, los);
                break;
            case INH:
                pathLoss = calculateInH(fGHz, d3d, los);
                break;
            default:
                pathLoss = calculateUMi(fGHz, d3d, los);
        }

        return pathLoss;
    }

    /**
     * 城市微蜂窝 (UMi)
     */
    private double calculateUMi(double fGHz, double d3d, boolean los) {
        if (los) {
            // LOS
            if (d3d < 18) {
                return 32.4 + 21.6 * Math.log10(d3d) + 20 * Math.log10(fGHz);
            } else {
                return 31.9 + 43.3 * Math.log10(d3d) + 20 * Math.log10(fGHz)
                       - 3.2 * Math.pow(Math.log10(11.75 * 1), 2);
            }
        } else {
            // NLOS
            double pl1 = 35.3 * Math.log10(d3d) + 22.4 + 21.3 * Math.log10(fGHz)
                        - 0.3 * 1; // h为移动台高度，简化为1
            double pl2 = 22.4 + 35.3 * Math.log10(d3d) + 21.3 * Math.log10(fGHz);
            return Math.max(pl1, pl2);
        }
    }

    /**
     * 城市宏蜂窝 (UMa)
     */
    private double calculateUMa(double fGHz, double d3d, boolean los) {
        double hb = 25;  // 基站高度
        double hm = 1.5; // 移动台高度

        if (los) {
            if (d3d < 18) {
                return 28.0 + 22 * Math.log10(d3d) + 20 * Math.log10(fGHz);
            } else {
                return 28.0 + 40 * Math.log10(d3d) + 20 * Math.log10(fGHz)
                       - 9 * Math.log10(Math.pow(hb, 2) + Math.pow(hm, 2));
            }
        } else {
            // NLOS
            return 13.54 + 39.08 * Math.log10(d3d) + 20 * Math.log10(fGHz)
                   - 0.6 * (hm - 1.5);
        }
    }

    /**
     * 农村宏蜂窝 (RMA)
     */
    private double calculateRMA(double fGHz, double d3d, boolean los) {
        if (los) {
            return 20 * Math.log10(4 * Math.PI * d3d * fGHz / 3.0);
        } else {
            return 161.04 - 7.1 * Math.log10(1) + 7.5 * Math.log10(25)
                   - (24.37 - 3.7 * Math.pow(1/25.0, 2)) * Math.log10(25)
                   + 43.42 * Math.log10(d3d) + 20 * Math.log10(fGHz);
        }
    }

    /**
     * 室内热点 (InH)
     */
    private double calculateInH(double fGHz, double d3d, boolean los) {
        if (los) {
            return 32.4 + 17.3 * Math.log10(d3d) + 20 * Math.log10(fGHz);
        } else {
            return 17.3 + 38.25 * Math.log10(d3d) + 20 * Math.log10(fGHz);
        }
    }

    @Override
    public String getModelName() {
        return "3GPP TR 38.901";
    }

    @Override
    public String getDescription() {
        return "3GPP TR 38.901模型，适用于5G NR，频率0.5-100GHz";
    }

    @Override
    public boolean isApplicable(PropagationParameters params) {
        return params.getFrequency() >= MIN_FREQ && params.getFrequency() <= MAX_FREQ;
    }
}
