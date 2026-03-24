package com.wireless.pathloss.model;

import com.wireless.pathloss.param.PropagationParameters;

/**
 * 传播模型策略接口
 * 所有具体模型实现必须实现此接口
 */
public interface PropagationModel {

    /**
     * 计算路径损耗
     *
     * @param params 传播参数
     * @return 路径损耗 (dB)
     */
    double calcPathLoss(PropagationParameters params);

    /**
     * 获取模型名称
     *
     * @return 模型名称
     */
    String getModelName();

    /**
     * 获取模型描述
     *
     * @return 模型描述
     */
    String getDescription();

    /**
     * 检查参数是否适用于此模型
     *
     * @param params 传播参数
     * @return 是否适用
     */
    boolean isApplicable(PropagationParameters params);
}
