package com.wireless.pathloss.factory;

import com.wireless.pathloss.model.*;
import com.wireless.pathloss.param.EnvironmentType;

/**
 * 传播模型工厂类
 * 负责创建各种传播模型实例
 */
public class ModelFactory {

    /**
     * 根据模型类型创建传播模型
     *
     * @param modelType 模型类型名称
     * @return 传播模型实例
     */
    public static PropagationModel createModel(String modelType) {
        switch (modelType.toUpperCase()) {
            case "FREE_SPACE":
            case "FS":
                return new FreeSpaceModel();

            case "HATA":
                return new HataModel();

            case "COST231":
            case "COST_231":
                return new Cost231Model();

            case "OKUMURA_HATA":
                return new OkumuraHataModel();

            case "3GPP":
            case "GPP38901":
            case "TR38901":
                return new Gpp38901Model();

            default:
                throw new IllegalArgumentException("不支持的模型类型: " + modelType);
        }
    }

    /**
     * 根据环境类型自动选择推荐模型
     *
     * @param env       环境类型
     * @param frequency 频率 (MHz)
     * @return 推荐模型
     */
    public static PropagationModel getRecommendedModel(EnvironmentType env, double frequency) {
        // 3GPP 38.901 支持高频(>6GHz)和低频
        if (frequency >= 500 || env == EnvironmentType.UMI
                || env == EnvironmentType.UMA || env == EnvironmentType.INH) {
            return new Gpp38901Model();
        }

        // 2G/3G/4G 常用频段
        if (frequency >= 150 && frequency <= 2000) {
            if (env == EnvironmentType.LARGE_CITY) {
                return new Cost231Model();
            }
            return new HataModel();
        }

        // 默认使用3GPP
        return new Gpp38901Model();
    }
}
