package com.wireless.pathloss;

import com.wireless.pathloss.context.PathLossCalculator;
import com.wireless.pathloss.factory.ModelFactory;
import com.wireless.pathloss.model.PropagationModel;
import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;
import org.junit.jupiter.api.Test;

public class OkumuraHataTest {
    @Test
    public void calcLargeCityPL() {
        // 创建参数
        PropagationParameters params = PropagationParameters.builder()
                .frequency(800)           // 发射频率
                .distance(15.0)             // 通信距离
                .bsHeight(40)              // 基站高度
                .msHeight(2.0)            // 移动台高度
                .environment(EnvironmentType.LARGE_CITY)
                .los(true)
                .build();

        // 测试不同模型
        String[] modelTypes = {"OKUMURA_HATA"};

        for (String modelType : modelTypes) {
            try {
                PropagationModel model = ModelFactory.createModel(modelType);
                PathLossCalculator calculator = new PathLossCalculator(model);

                double pathLoss = calculator.calculate(params);

                System.out.println("==================");
                System.out.println("模型: " + model.getModelName());
                System.out.println("描述: " + model.getDescription());
                System.out.println("频率: " + params.getFrequency() + " MHz");
                System.out.println("距离: " + params.getDistance() + " km");
                System.out.println("路径损耗: " + String.format("%.2f", pathLoss) + " dB");
                System.out.println();
            } catch (Exception e) {
                System.out.println("模型 " + modelType + " 错误: " + e.getMessage());
                System.out.println();
            }
        }
    }
}
