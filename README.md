# 小区电平计算公式

## 完整计算公式

```
RSRP = P_tx + G_tx - PL + G_rx - L_shadow - L_feed - L_body - L_penetration - L_misc
```

---

## 参数详解

| 参数 | 含义 | 单位 | 典型取值 |
|------|------|------|----------|
| **RSRP** | Reference Signal Received Power，参考信号接收功率，表示小区电平 | dBm | -50 ~ -120 dBm |
| **P_tx** | 基站发射功率，基站输出的射频功率 | dBm | 43 ~ 46 dBm |
| **G_tx** | 发射天线增益，基站天线在最大辐射方向的增益 | dBi | 15 ~ 21 dBi |
| **PL** | 路径损耗，无线信号在传播过程中的功率衰减，通过传播模型计算 | dB | 100 ~ 160 dB |
| **G_rx** | 接收天线增益，终端天线增益（相对于全向天线） | dBi | 0 ~ 5 dBi |
| **L_shadow** | 阴影衰落余量，为对抗阴影衰落预留的功率裕量 | dB | 5 ~ 13 dB |
| **L_feed** | 馈线损耗，基站射频口到天线之间的馈线传输损耗 | dB | 2 ~ 4 dB |
| **L_body** | 人体损耗，终端被人体遮挡时的信号衰减 | dB | 0 ~ 5 dB |
| **L_penetration** | 穿透损耗，信号穿透建筑物或障碍物的衰减 | dB | 5 ~ 25 dB |
| **L_misc** | 其他损耗，包括连接器损耗、接头损耗等杂项损耗 | dB | 1 ~ 3 dB |

---

## 路径损耗 PL 计算（SPM 模型）

```
PL = K1 + K2 * log10(d) + K3 * log10(H_ms) + K4 * Diffraction + K5 * log10(d) * log10(H_ms) + K6 * H_ms + K_clutter * f(clutter)
```

| 参数 | 含义 | 单位 |
|------|------|------|
| **d** | 发射机与接收机之间的距离 | m |
| **H_ms** | 移动台（终端）天线高度 | m |
| **Diffraction** | 绕射损耗，基于障碍物计算 | dB |
| **f(clutter)** | 地物损耗因子，不同地物类型的附加损耗 | dB |
| **K1~K6** | 校正系数，根据实际环境拟合确定 | - |
| **K_clutter** | 地物损耗系数 | - |

---

## 阴影衰落余量 L_shadow 计算

```
L_shadow = σ * Q^(-1)(P_coverage)
```

| 参数 | 含义 | 单位 |
|------|------|------|
| **σ** | 阴影衰落标准差，描述信号衰落的随机波动程度 | dB |
| **P_coverage** | 覆盖概率，要求信号满足最低电平的区域比例 | 无量纲 |
| **Q^(-1)** | 正态分布的逆累积分布函数 | - |

### 不同环境下的 σ 取值

| 环境类型 | 标准差 σ | 95%覆盖余量 | 90%覆盖余量 |
|----------|----------|-------------|-------------|
| 密集城区 | 8 ~ 12 dB | 10 ~ 13 dB | 6 ~ 8 dB |
| 城区 | 6 ~ 10 dB | 8 ~ 10 dB | 5 ~ 6 dB |
| 郊区 | 4 ~ 8 dB | 5 ~ 8 dB | 3 ~ 4 dB |
| 农村 | 2 ~ 6 dB | 3 ~ 5 dB | 2 ~ 3 dB |

---

## EIRP（等效全向辐射功率）

公式中 **P_tx + G_tx** 可以合并为 EIRP：

```
EIRP = P_tx + G_tx
```

EIRP 表示基站天线的等效全向辐射功率，是衡量基站发射能力的核心指标。

---

## 计算示例

```
已知参数：
  P_tx       = 46 dBm       （基站发射功率）
  G_tx       = 18 dBi       （基站天线增益）
  d          = 500 m        （覆盖距离）
  f          = 2600 MHz     （LTE频段）
  H_ms       = 1.5 m        （终端高度）
  σ          = 8 dB         （阴影衰落标准差，城区）
  P_coverage = 0.95         （95%覆盖概率）
  G_rx       = 0 dBi       （终端天线增益）
  L_feed     = 3 dB         （馈线损耗）
  L_body     = 3 dB         （人体损耗）
  L_penetration = 15 dB    （室内穿透损耗）

计算步骤：

1. EIRP = P_tx + G_tx = 46 + 18 = 64 dBm

2. 路径损耗 PL（假设通过SPM模型计算得）:
   PL = 128 dB

3. 阴影衰落余量 L_shadow:
   L_shadow = σ * Q^(-1)(0.95) = 8 * 1.645 ≈ 13 dB

4. RSRP = EIRP - PL + G_rx - L_shadow - L_feed - L_body - L_penetration - L_misc
        = 64 - 128 + 0 - 13 - 3 - 3 - 15 - 2
        = -100 dBm

结论：该位置小区电平为 -100 dBm，需要考虑是否满足覆盖要求
```

---

## 参考指标

| 指标 | 全称 | 说明 |
|------|------|------|
| RSRP | Reference Signal Received Power | 主覆盖指标，信号强度 |
| RSRQ | Reference Signal Received Quality | 信号质量，考虑干扰 |
| SINR | Signal to Interference plus Noise Ratio | 信噪比 |
| RSSI | Received Signal Strength Indicator | 总接收信号强度 |

### RSRP 覆盖评估参考

| 范围 | RSRP | 覆盖质量 |
|------|------|----------|
| 优 | > -80 dBm | 信号强度极佳 |
| 良 | -80 ~ -90 dBm | 信号强度良好 |
| 中 | -90 ~ -105 dBm | 信号强度一般 |
| 差 | -105 ~ -115 dBm | 覆盖边缘 |
| 劣 | < -115 dBm | 覆盖不足 |

---

## 公式汇总

```
RSRP = P_tx + G_tx - [K1 + K2*log10(d) + K3*log10(H_ms) + K4*Diffraction + K5*log10(d)*log10(H_ms) + K6*H_ms + K_clutter*f(clutter)] + G_rx - [σ * Q^(-1)(P_coverage)] - L_feed - L_body - L_penetration - L_misc
```
