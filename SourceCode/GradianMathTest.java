import java.math.BigDecimal;

public class GradianMathTest {
    private static int testCount = 0;
    private static int passCount = 0;
    private static final BigDecimal EPSILON = new BigDecimal("1e-6");

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    百分度制(Gradian)三角函数测试");
        System.out.println("========================================");
        System.out.println();

        BigDecimalMath math = new BigDecimalMath(10);

        System.out.println("【一、单位转换测试】");
        System.out.println("----------------------------------------");
        testUnitConversion(math);

        System.out.println();
        System.out.println("【二、正弦函数测试】");
        System.out.println("----------------------------------------");
        testSinGradian(math);

        System.out.println();
        System.out.println("【三、余弦函数测试】");
        System.out.println("----------------------------------------");
        testCosGradian(math);

        System.out.println();
        System.out.println("【四、正切函数测试】");
        System.out.println("----------------------------------------");
        testTanGradian(math);

        System.out.println();
        System.out.println("【五、反正弦函数测试】");
        System.out.println("----------------------------------------");
        testAsinGradian(math);

        System.out.println();
        System.out.println("【六、反余弦函数测试】");
        System.out.println("----------------------------------------");
        testAcosGradian(math);

        System.out.println();
        System.out.println("【七、反正切函数测试】");
        System.out.println("----------------------------------------");
        testAtanGradian(math);

        System.out.println();
        System.out.println("========================================");
        System.out.println("    测试结果统计");
        System.out.println("========================================");
        System.out.println("总测试数: " + testCount);
        System.out.println("通过数: " + passCount);
        System.out.println("失败数: " + (testCount - passCount));
        System.out.println("通过率: " + String.format("%.2f", (passCount * 100.0 / testCount)) + "%");
        System.out.println("========================================");

        if (passCount == testCount) {
            System.out.println("所有测试通过！");
        } else {
            System.out.println("存在失败的测试用例！");
        }
    }

    private static void testUnitConversion(BigDecimalMath math) {
        System.out.println("1. 角度转百分度测试:");
        testCase("0度 -> 0^g", math.toGradians(BigDecimal.ZERO), "0");
        testCase("90度 -> 100^g", math.toGradians(new BigDecimal("90")), "100");
        testCase("180度 -> 200^g", math.toGradians(new BigDecimal("180")), "200");
        testCase("270度 -> 300^g", math.toGradians(new BigDecimal("270")), "300");
        testCase("360度 -> 400^g", math.toGradians(new BigDecimal("360")), "400");

        System.out.println();
        System.out.println("2. 百分度转角度测试:");
        testCase("0^g -> 0度", math.fromGradians(BigDecimal.ZERO), "0");
        testCase("100^g -> 90度", math.fromGradians(new BigDecimal("100")), "90");
        testCase("200^g -> 180度", math.fromGradians(new BigDecimal("200")), "180");
        testCase("300^g -> 270度", math.fromGradians(new BigDecimal("300")), "270");
        testCase("400^g -> 360度", math.fromGradians(new BigDecimal("400")), "360");

        System.out.println();
        System.out.println("3. 百分度转弧度测试:");
        testCase("0^g -> 0 rad", math.gradiansToRadians(BigDecimal.ZERO), "0");
        testCase("100^g -> PI/2 rad", math.gradiansToRadians(new BigDecimal("100")), "1.57079632679489661923");
        testCase("200^g -> PI rad", math.gradiansToRadians(new BigDecimal("200")), "3.14159265358979323846");
        testCase("300^g -> 3PI/2 rad", math.gradiansToRadians(new BigDecimal("300")), "4.71238898038468985769");
        testCase("400^g -> 2PI rad", math.gradiansToRadians(new BigDecimal("400")), "6.28318530717958647692");

        System.out.println();
        System.out.println("4. 弧度转百分度测试:");
        testCase("0 rad -> 0^g", math.radiansToGradians(BigDecimal.ZERO), "0");
        testCase("PI/2 rad -> 100^g", math.radiansToGradians(new BigDecimal("1.57079632679489661923")), "100");
        testCase("PI rad -> 200^g", math.radiansToGradians(new BigDecimal("3.14159265358979323846")), "200");
    }

    private static void testSinGradian(BigDecimalMath math) {
        System.out.println("sin(0^g) = 0");
        testCase("sin(0^g)", math.sinGradian(BigDecimal.ZERO), "0");

        System.out.println("sin(100^g) = 1 (对应90度)");
        testCase("sin(100^g)", math.sinGradian(new BigDecimal("100")), "1");

        System.out.println("sin(200^g) = 0 (对应180度)");
        testCase("sin(200^g)", math.sinGradian(new BigDecimal("200")), "0");

        System.out.println("sin(300^g) = -1 (对应270度)");
        testCase("sin(300^g)", math.sinGradian(new BigDecimal("300")), "-1");

        System.out.println("sin(400^g) = 0 (对应360度)");
        testCase("sin(400^g)", math.sinGradian(new BigDecimal("400")), "0");

        System.out.println("sin(50^g) = sqrt(2)/2 (对应45度)");
        testCase("sin(50^g)", math.sinGradian(new BigDecimal("50")), "0.70710678118654752440");

        System.out.println("sin(-100^g) = -1 (负角度测试)");
        testCase("sin(-100^g)", math.sinGradian(new BigDecimal("-100")), "-1");
    }

    private static void testCosGradian(BigDecimalMath math) {
        System.out.println("cos(0^g) = 1");
        testCase("cos(0^g)", math.cosGradian(BigDecimal.ZERO), "1");

        System.out.println("cos(100^g) = 0 (对应90度)");
        testCase("cos(100^g)", math.cosGradian(new BigDecimal("100")), "0");

        System.out.println("cos(200^g) = -1 (对应180度)");
        testCase("cos(200^g)", math.cosGradian(new BigDecimal("200")), "-1");

        System.out.println("cos(300^g) = 0 (对应270度)");
        testCase("cos(300^g)", math.cosGradian(new BigDecimal("300")), "0");

        System.out.println("cos(400^g) = 1 (对应360度)");
        testCase("cos(400^g)", math.cosGradian(new BigDecimal("400")), "1");

        System.out.println("cos(50^g) = sqrt(2)/2 (对应45度)");
        testCase("cos(50^g)", math.cosGradian(new BigDecimal("50")), "0.70710678118654752440");

        System.out.println("cos(-100^g) = 0 (负角度测试)");
        testCase("cos(-100^g)", math.cosGradian(new BigDecimal("-100")), "0");
    }

    private static void testTanGradian(BigDecimalMath math) {
        System.out.println("tan(0^g) = 0");
        testCase("tan(0^g)", math.tanGradian(BigDecimal.ZERO), "0");

        System.out.println("tan(50^g) = 1 (对应45度)");
        testCase("tan(50^g)", math.tanGradian(new BigDecimal("50")), "1");

        System.out.println("tan(200^g) = 0 (对应180度)");
        testCase("tan(200^g)", math.tanGradian(new BigDecimal("200")), "0");

        System.out.println("tan(25^g) 约等于 0.4142 (对应22.5度)");
        testCase("tan(25^g)", math.tanGradian(new BigDecimal("25")), "0.41421356237309504880");

        System.out.println("tan(-50^g) = -1 (负角度测试)");
        testCase("tan(-50^g)", math.tanGradian(new BigDecimal("-50")), "-1");
    }

    private static void testAsinGradian(BigDecimalMath math) {
        System.out.println("asin(0) = 0^g");
        testCase("asin(0)", math.asinGradian(BigDecimal.ZERO), "0");

        System.out.println("asin(1) = 100^g");
        testCase("asin(1)", math.asinGradian(BigDecimal.ONE), "100");

        System.out.println("asin(-1) = -100^g");
        testCase("asin(-1)", math.asinGradian(new BigDecimal("-1")), "-100");

        System.out.println("asin(sqrt(2)/2) = 50^g");
        testCase("asin(sqrt(2)/2)", math.asinGradian(new BigDecimal("0.70710678118654752440")), "50");
    }

    private static void testAcosGradian(BigDecimalMath math) {
        System.out.println("acos(1) = 0^g");
        testCase("acos(1)", math.acosGradian(BigDecimal.ONE), "0");

        System.out.println("acos(0) = 100^g");
        testCase("acos(0)", math.acosGradian(BigDecimal.ZERO), "100");

        System.out.println("acos(-1) = 200^g");
        testCase("acos(-1)", math.acosGradian(new BigDecimal("-1")), "200");

        System.out.println("acos(sqrt(2)/2) = 50^g");
        testCase("acos(sqrt(2)/2)", math.acosGradian(new BigDecimal("0.70710678118654752440")), "50");
    }

    private static void testAtanGradian(BigDecimalMath math) {
        System.out.println("atan(0) = 0^g");
        testCase("atan(0)", math.atanGradian(BigDecimal.ZERO), "0");

        System.out.println("atan(1) = 50^g");
        testCase("atan(1)", math.atanGradian(BigDecimal.ONE), "50");

        System.out.println("atan(-1) = -50^g");
        testCase("atan(-1)", math.atanGradian(new BigDecimal("-1")), "-50");

        System.out.println("atan(sqrt(3)) = 66.666...^g (对应60度)");
        testCase("atan(sqrt(3))", math.atanGradian(new BigDecimal("1.73205080756887729353")), "66.6666666667");
    }

    private static void testCase(String testName, BigDecimal actual, String expectedStr) {
        testCount++;
        BigDecimal expected = new BigDecimal(expectedStr);
        BigDecimal diff = actual.subtract(expected).abs();
        boolean passed = diff.compareTo(EPSILON) < 0;

        if (passed) {
            passCount++;
            System.out.println("  [PASS] " + testName);
        } else {
            System.out.println("  [FAIL] " + testName);
            System.out.println("         期望值: " + expectedStr);
            System.out.println("         实际值: " + actual.toString());
            System.out.println("         误差: " + diff.toString());
        }
    }
}
