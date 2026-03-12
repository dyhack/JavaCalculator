# BigDecimalMath 百分度制（Gradian）使用指南

## 功能简介

本扩展为 `BigDecimalMath` 高精度数学库添加了**百分度制（Gradian，又称梯度或百分度）**支持。百分度制是一种角度计量单位，定义为：
- 1 圆周 = 400 百分度（400 gon 或 400 g）
- 1 百分度 = π/200 弧度 = 9/10 度

## 核心概念

### AngleMode 枚举

`BigDecimalMath` 类内部定义了 `AngleMode` 公共枚举，用于明确指定角度计算模式：

```java
public enum AngleMode {
    RADIANS,   // 弧度制（默认）
    DEGREES,   // 角度制
    GRADIANS   // 百分度制
}
```

## 转换函数

### 百分度与弧度互转

```java
BigDecimalMath math = new BigDecimalMath(30); // 30位精度

// 百分度转弧度
BigDecimal rad = math.toRadiansFromGradian(new BigDecimal("100")); // 100g = π/2 弧度

// 弧度转百分度
BigDecimal grad = math.toGradians(BigDecimalMath.PI); // π 弧度 = 200g
```

### 百分度与角度互转

```java
// 角度转百分度
BigDecimal grad = math.toGradiansFromDegrees(new BigDecimal("90")); // 90° = 100g

// 百分度转角度
BigDecimal deg = math.toDegreesFromGradian(new BigDecimal("100")); // 100g = 90°
```

## 三角函数使用

所有核心三角函数都提供了接受 `AngleMode` 参数的重载方法：

### 正弦函数 sin

```java
// 计算 sin(100g) = sin(90°) = 1
BigDecimal result = math.sin(new BigDecimal("100"), BigDecimalMath.AngleMode.GRADIANS);
```

### 余弦函数 cos

```java
// 计算 cos(200g) = cos(180°) = -1
BigDecimal result = math.cos(new BigDecimal("200"), BigDecimalMath.AngleMode.GRADIANS);
```

### 正切函数 tan

```java
// 计算 tan(50g) = tan(45°) = 1
BigDecimal result = math.tan(new BigDecimal("50"), BigDecimalMath.AngleMode.GRADIANS);
```

### 反正弦函数 asin

```java
// 计算 asin(1) = 100g
BigDecimal result = math.asin(BigDecimal.ONE, BigDecimalMath.AngleMode.GRADIANS);
```

### 反余弦函数 acos

```java
// 计算 acos(0) = 100g
BigDecimal result = math.acos(BigDecimal.ZERO, BigDecimalMath.AngleMode.GRADIANS);
```

### 反正切函数 atan

```java
// 计算 atan(1) = 50g
BigDecimal result = math.atan(BigDecimal.ONE, BigDecimalMath.AngleMode.GRADIANS);
```

## 向后兼容

原有不带 `AngleMode` 参数的三角函数方法保持不变，默认使用**弧度制**：

```java
// 原有 API，仍使用弧度制
BigDecimal result = math.sin(BigDecimalMath.PI.divide(new BigDecimal("2"))); // sin(π/2) = 1
```

## 测试运行

### 编译测试代码

在 Windows 11 PowerShell 中运行：

```powershell
cd "d:\seedcode试标\JavaCalculator-bak\SourceCode"
javac -encoding UTF-8 BigDecimalMath.java GradianMathTest.java
```

### 运行测试

```powershell
java -cp . GradianMathTest
```

测试将输出详细结果，包括每个测试用例的预期值、实际值和误差信息。

## 典型值对照表

| 百分度 (gon) | 角度 (°) | 弧度 (rad) | sin 值 | cos 值 | tan 值 |
|-------------|---------|------------|--------|--------|--------|
| 0g          | 0°      | 0          | 0      | 1      | 0      |
| 50g         | 45°     | π/4        | √2/2   | √2/2   | 1      |
| 100g        | 90°     | π/2        | 1      | 0      | ∞      |
| 200g        | 180°    | π          | 0      | -1     | 0      |
| 300g        | 270°    | 3π/2       | -1     | 0      | ∞      |
| 400g        | 360°    | 2π         | 0      | 1      | 0      |

## 精度说明

- 所有计算使用 `BigDecimal` 高精度运算
- 误差控制在 1e-6 以内（满足测试要求）
- 计算精度由 `BigDecimalMath` 构造函数参数决定

## 注意事项

1. **原有代码边界值问题**：当前 `BigDecimalMath` 核心三角函数在某些边界值（如 π、2π 等）存在精度问题，这是原有代码的已知问题，与本次百分度制扩展无关
2. **编码问题**：Windows 系统下编译需使用 `-encoding UTF-8` 参数，避免中文注释乱码
3. **PowerShell 兼容性**：Windows PowerShell 不支持 `&&` 命令分隔符，需分两次执行编译和运行命令
