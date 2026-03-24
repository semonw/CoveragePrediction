package com.wireless.pathloss.model;

import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

/**
 * 自由空间传播模型
 * 适用于视距传播、无遮挡的理想环境
 *
 * 公式: L = 20log10(d) + 20log10(f) + 20log10(4π/c)
 *     = 32.44 + 20log10(d[km]) + 20log10(f[MHz])
 */
public class FreeSpaceModel implements PropagationModel {

    private static final double C = 299792458.0;  // 光速 m/s

    @Override
    public double calcPathLoss(PropagationParameters params) {
        params.validate();

        double f = params.getFrequency();  // MHz
        double d = params.getDistance();   // km

        // 自由空间路径损耗公式
        double pathLoss = 32.44 + 20 * Math.log10(d) + 20 * Math.log10(f);

        return pathLoss;
    }

    @Override
    public String getModelName() {
        return "Free Space";
    }

    @Override
    public String getDescription() {
        return "自由空间模型，适用于视距传播、无遮挡的理想环境";
    }

    @Override
    public boolean isApplicable(PropagationParameters params) {
        // 适用于所有场景，但主要用于LOS
        return params.getDistance() > 0 && params.getFrequency() > 0;
    }
}
