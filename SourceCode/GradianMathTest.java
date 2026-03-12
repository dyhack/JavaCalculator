import java.math.BigDecimal;
import java.math.MathContext;

public class GradianMathTest {
    private static final double EPSILON = 1e-6;
    private static int totalTests = 0;
    private static int passedTests = 0;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  百分度制三角函数功能测试");
        System.out.println("========================================");
        System.out.println();

        BigDecimalMath bdm = new BigDecimalMath(16);

        testConversionFunctions(bdm);
        testSinGradian(bdm);
        testCosGradian(bdm);
        testTanGradian(bdm);
        testAsinGradian(bdm);
        testAcosGradian(bdm);
        testAtanGradian(bdm);

        System.out.println();
        System.out.println("========================================");
        System.out.printf("  测试结果: %d/%d 通过\n", passedTests, totalTests);
        System.out.println("========================================");
    }

    private static void testConversionFunctions(BigDecimalMath bdm) {
        System.out.println("[转换函数测试]");

        double[] testDegrees = {0, 90, 180, 270, 360};
        double[] expectedGradians = {0, 100, 200, 300, 400};

        for (int i = 0; i < testDegrees.length; i++) {
            BigDecimal deg = new BigDecimal(testDegrees[i]);
            BigDecimal grad = bdm.toGradiansFromDegrees(deg);
            checkResult(String.format("degreesToGradians(%.0f°)", testDegrees[i]),
                    grad.doubleValue(), expectedGradians[i]);

            BigDecimal back = bdm.toDegreesFromGradian(grad);
            checkResult(String.format("gradiansToDegrees(%.0fg)", expectedGradians[i]),
                    back.doubleValue(), testDegrees[i]);
        }

        BigDecimal grad400 = new BigDecimal("400");
        BigDecimal rad = bdm.toRadiansFromGradian(grad400);
        checkResult("gradiansToRadians(400g)", rad.doubleValue(), 2 * Math.PI);

        BigDecimal backGrad = bdm.toGradians(rad);
        checkResult("radiansToGradians(2π)", backGrad.doubleValue(), 400);

        System.out.println();
    }

    private static void testSinGradian(BigDecimalMath bdm) {
        System.out.println("[sin函数百分度模式测试]");

        double[][] testCases = {
            {0, 0},
            {50, Math.sin(Math.PI/4)},
            {100, 1},
            {200, 0},
            {300, -1},
            {400, 0}
        };

        for (double[] testCase : testCases) {
            double grad = testCase[0];
            double expected = testCase[1];
            BigDecimal result = bdm.sin(new BigDecimal(grad), BigDecimalMath.AngleMode.GRADIANS);
            checkResult(String.format("sin(%.0fg)", grad), result.doubleValue(), expected);
        }

        System.out.println();
    }

    private static void testCosGradian(BigDecimalMath bdm) {
        System.out.println("[cos函数百分度模式测试]");

        double[][] testCases = {
            {0, 1},
            {50, Math.cos(Math.PI/4)},
            {100, 0},
            {200, -1},
            {300, 0},
            {400, 1}
        };

        for (double[] testCase : testCases) {
            double grad = testCase[0];
            double expected = testCase[1];
            BigDecimal result = bdm.cos(new BigDecimal(grad), BigDecimalMath.AngleMode.GRADIANS);
            checkResult(String.format("cos(%.0fg)", grad), result.doubleValue(), expected);
        }

        System.out.println();
    }

    private static void testTanGradian(BigDecimalMath bdm) {
        System.out.println("[tan函数百分度模式测试]");

        double[][] testCases = {
            {0, 0},
            {50, 1},
            {200, 0},
            {400, 0}
        };

        for (double[] testCase : testCases) {
            double grad = testCase[0];
            double expected = testCase[1];
            BigDecimal result = bdm.tan(new BigDecimal(grad), BigDecimalMath.AngleMode.GRADIANS);
            checkResult(String.format("tan(%.0fg)", grad), result.doubleValue(), expected);
        }

        System.out.println();
    }

    private static void testAsinGradian(BigDecimalMath bdm) {
        System.out.println("[asin函数百分度模式测试]");

        double[][] testCases = {
            {0, 0},
            {0.5, 100.0/3},
            {1, 100},
            {-1, -100}
        };

        for (double[] testCase : testCases) {
            double input = testCase[0];
            double expected = testCase[1];
            BigDecimal result = bdm.asin(new BigDecimal(input), BigDecimalMath.AngleMode.GRADIANS);
            checkResult(String.format("asin(%.1f)", input), result.doubleValue(), expected);
        }

        System.out.println();
    }

    private static void testAcosGradian(BigDecimalMath bdm) {
        System.out.println("[acos函数百分度模式测试]");

        double[][] testCases = {
            {1, 0},
            {0.5, 200.0/3},
            {0, 100},
            {-1, 200}
        };

        for (double[] testCase : testCases) {
            double input = testCase[0];
            double expected = testCase[1];
            BigDecimal result = bdm.acos(new BigDecimal(input), BigDecimalMath.AngleMode.GRADIANS);
            checkResult(String.format("acos(%.1f)", input), result.doubleValue(), expected);
        }

        System.out.println();
    }

    private static void testAtanGradian(BigDecimalMath bdm) {
        System.out.println("[atan函数百分度模式测试]");

        double[][] testCases = {
            {0, 0},
            {1, 50},
            {-1, -50}
        };

        for (double[] testCase : testCases) {
            double input = testCase[0];
            double expected = testCase[1];
            BigDecimal result = bdm.atan(new BigDecimal(input), BigDecimalMath.AngleMode.GRADIANS);
            checkResult(String.format("atan(%.0f)", input), result.doubleValue(), expected);
        }

        System.out.println();
    }

    private static void checkResult(String testName, double actual, double expected) {
        totalTests++;
        double diff = Math.abs(actual - expected);
        boolean passed = diff < EPSILON;

        if (passed) {
            passedTests++;
            System.out.printf("  [通过] %s: 期望值=%.10f, 实际值=%.10f, 误差=%.10f\n",
                    testName, expected, actual, diff);
        } else {
            System.out.printf("  [失败] %s: 期望值=%.10f, 实际值=%.10f, 误差=%.10f > %e\n",
                    testName, expected, actual, diff, EPSILON);
        }
    }
}
