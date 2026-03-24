package com.wireless.pathloss;

import com.wireless.pathloss.context.PathLossCalculator;
import com.wireless.pathloss.factory.ModelFactory;
import com.wireless.pathloss.model.PropagationModel;
import com.wireless.pathloss.param.EnvironmentType;
import com.wireless.pathloss.param.PropagationParameters;

public class PropagationModelTest {

    public static void main(String[] args) {
        // 创建参数
        PropagationParameters params = PropagationParameters.builder()
            .frequency(1800)           // 1800 MHz
            .distance(3.0)             // 3 km
            .bsHeight(30)              // 基站高度 30m
            .msHeight(1.5)            // 移动台高度 1.5m
            .environment(EnvironmentType.MEDIUM_CITY)
            .los(true)
            .build();

        // 测试不同模型
        String[] modelTypes = {"FREE_SPACE", "HATA", "COST231", "3GPP"};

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

        // 使用自动推荐模型
        System.out.println("==================");
        System.out.println("自动推荐模型测试:");

        PropagationModel autoModel = ModelFactory.getRecommendedModel(
            EnvironmentType.UMA, 3500);
        PathLossCalculator autoCalc = new PathLossCalculator(autoModel);

        PropagationParameters params5g = PropagationParameters.builder()
            .frequency(3500)
            .distance(1.0)
            .bsHeight(25)
            .msHeight(1.5)
            .environment(EnvironmentType.UMA)
            .los(true)
            .build();

        System.out.println("推荐模型: " + autoModel.getModelName());
        System.out.println("路径损耗: " + String.format("%.2f", autoCalc.calculate(params5g)) + " dB");
    }
}
