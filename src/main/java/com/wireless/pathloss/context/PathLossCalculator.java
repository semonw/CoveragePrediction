package com.wireless.pathloss.context;

import com.wireless.pathloss.model.PropagationModel;
import com.wireless.pathloss.param.PropagationParameters;

/**
 * 路径损耗计算器 - 策略模式中的Context
 * 负责使用具体的传播模型计算路径损耗
 */
public class PathLossCalculator {

    private PropagationModel model;

    public PathLossCalculator(PropagationModel model) {
        this.model = model;
    }

    /**
     * 设置传播模型
     */
    public void setModel(PropagationModel model) {
        this.model = model;
    }

    /**
     * 计算路径损耗
     *
     * @param params 传播参数
     * @return 路径损耗 (dB)
     */
    public double calculate(PropagationParameters params) {
        if (model == null) {
            throw new IllegalStateException("未设置传播模型");
        }

        if (!model.isApplicable(params)) {
            throw new IllegalArgumentException(
                    String.format("当前参数不适用于模型: %s", model.getModelName()));
        }

        return model.calcPathLoss(params);
    }

    /**
     * 获取当前模型名称
     */
    public String getCurrentModelName() {
        return model != null ? model.getModelName() : "未设置";
    }
}
