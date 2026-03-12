import java.math.BigDecimal;

/**
 * 百分度制(Gradian)三角函数测试类
 * 
 * 百分度制说明:
 * - 一个直角 = 100 gradians (grad)
 * - 一个圆 = 400 grad
 * - 90度 = 100 grad
 * - 180度 = 200 grad
 * - 270度 = 300 grad
 * - 360度 = 400 grad
 * 
 * 转换关系:
 * - 弧度 = grad * PI / 200
 * - grad = 弧度 * 200 / PI
 */
public class GradianMathTest {
    
    private static BigDecimalMath math;
    private static final BigDecimal EPSILON = new BigDecimal("1E-6");
    private static int passedTests = 0;
    private static int failedTests = 0;
    
    // 标准百分度值
    private static final BigDecimal G_0 = new BigDecimal("0");
    private static final BigDecimal G_50 = new BigDecimal("50");    // 45度
    private static final BigDecimal G_100 = new BigDecimal("100");  // 90度
    private static final BigDecimal G_150 = new BigDecimal("150");  // 135度
    private static final BigDecimal G_200 = new BigDecimal("200");  // 180度
    private static final BigDecimal G_250 = new BigDecimal("250");  // 225度
    private static final BigDecimal G_300 = new BigDecimal("300");  // 270度
    private static final BigDecimal G_350 = new BigDecimal("350");  // 315度
    private static final BigDecimal G_400 = new BigDecimal("400");  // 360度
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    百分度制(Gradian)三角函数测试");
        System.out.println("========================================");
        System.out.println();
        
        // 初始化数学库，设置精度为10位小数
        math = new BigDecimalMath(10);
        
        // 运行所有测试
        testConversionFunctions();
        testSinGrad();
        testCosGrad();
        testTanGrad();
        testAsinGrad();
        testAcosGrad();
        testAtanGrad();
        testEdgeCases();
        
        // 输出测试结果汇总
        System.out.println();
        System.out.println("========================================");
        System.out.println("              测试结果汇总");
        System.out.println("========================================");
        System.out.println("通过测试: " + passedTests);
        System.out.println("失败测试: " + failedTests);
        System.out.println("总测试数: " + (passedTests + failedTests));
        System.out.println("通过率: " + String.format("%.2f%%", (double)passedTests / (passedTests + failedTests) * 100));
        System.out.println("========================================");
        
        // 返回适当的退出码
        if (failedTests > 0) {
            System.exit(1);
        }
    }
    
    /**
     * 测试转换函数
     */
    private static void testConversionFunctions() {
        System.out.println("----------------------------------------");
        System.out.println("测试转换函数:");
        System.out.println("----------------------------------------");
        
        // 测试 gradToRadians
        // 200 grad = PI rad
        assertEquals("gradToRadians(200)", 
            math.gradToRadians(G_200), 
            math.getPI(), 
            EPSILON);
        
        // 100 grad = PI/2 rad
        assertEquals("gradToRadians(100)", 
            math.gradToRadians(G_100), 
            math.getPI().divide(new BigDecimal("2"), 12, BigDecimal.ROUND_HALF_EVEN), 
            EPSILON);
        
        // 测试 toGradians
        assertEquals("toGradians(PI)", 
            math.toGradians(math.getPI()), 
            G_200, 
            EPSILON);
        
        assertEquals("toGradians(PI/2)", 
            math.toGradians(math.getPI().divide(new BigDecimal("2"), 12, BigDecimal.ROUND_HALF_EVEN)), 
            G_100, 
            EPSILON);
        
        // 测试 degreesToGradians
        // 90度 = 100 grad
        assertEquals("degreesToGradians(90)", 
            math.degreesToGradians(new BigDecimal("90")), 
            G_100, 
            EPSILON);
        
        // 180度 = 200 grad
        assertEquals("degreesToGradians(180)", 
            math.degreesToGradians(new BigDecimal("180")), 
            G_200, 
            EPSILON);
        
        // 测试 gradiansToDegrees
        assertEquals("gradiansToDegrees(100)", 
            math.gradiansToDegrees(G_100), 
            new BigDecimal("90"), 
            EPSILON);
        
        assertEquals("gradiansToDegrees(200)", 
            math.gradiansToDegrees(G_200), 
            new BigDecimal("180"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试 sinGrad 函数
     */
    private static void testSinGrad() {
        System.out.println("----------------------------------------");
        System.out.println("测试 sinGrad 函数:");
        System.out.println("----------------------------------------");
        
        // sin(0) = 0
        assertEquals("sinGrad(0)", 
            math.sinGrad(G_0), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // sin(100) = sin(90°) = 1
        assertEquals("sinGrad(100)", 
            math.sinGrad(G_100), 
            BigDecimal.ONE, 
            EPSILON);
        
        // sin(200) = sin(180°) = 0
        assertEquals("sinGrad(200)", 
            math.sinGrad(G_200), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // sin(300) = sin(270°) = -1
        assertEquals("sinGrad(300)", 
            math.sinGrad(G_300), 
            new BigDecimal("-1"), 
            EPSILON);
        
        // sin(400) = sin(360°) = 0
        assertEquals("sinGrad(400)", 
            math.sinGrad(G_400), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // sin(50) = sin(45°) = sqrt(2)/2 ≈ 0.70710678
        assertEquals("sinGrad(50)", 
            math.sinGrad(G_50), 
            new BigDecimal("0.7071067812"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试 cosGrad 函数
     */
    private static void testCosGrad() {
        System.out.println("----------------------------------------");
        System.out.println("测试 cosGrad 函数:");
        System.out.println("----------------------------------------");
        
        // cos(0) = 1
        assertEquals("cosGrad(0)", 
            math.cosGrad(G_0), 
            BigDecimal.ONE, 
            EPSILON);
        
        // cos(100) = cos(90°) = 0
        assertEquals("cosGrad(100)", 
            math.cosGrad(G_100), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // cos(200) = cos(180°) = -1
        assertEquals("cosGrad(200)", 
            math.cosGrad(G_200), 
            new BigDecimal("-1"), 
            EPSILON);
        
        // cos(300) = cos(270°) = 0
        assertEquals("cosGrad(300)", 
            math.cosGrad(G_300), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // cos(400) = cos(360°) = 1
        assertEquals("cosGrad(400)", 
            math.cosGrad(G_400), 
            BigDecimal.ONE, 
            EPSILON);
        
        // cos(50) = cos(45°) = sqrt(2)/2 ≈ 0.70710678
        assertEquals("cosGrad(50)", 
            math.cosGrad(G_50), 
            new BigDecimal("0.7071067812"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试 tanGrad 函数
     */
    private static void testTanGrad() {
        System.out.println("----------------------------------------");
        System.out.println("测试 tanGrad 函数:");
        System.out.println("----------------------------------------");
        
        // tan(0) = 0
        assertEquals("tanGrad(0)", 
            math.tanGrad(G_0), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // tan(50) = tan(45°) = 1
        assertEquals("tanGrad(50)", 
            math.tanGrad(G_50), 
            BigDecimal.ONE, 
            EPSILON);
        
        // tan(200) = tan(180°) = 0
        assertEquals("tanGrad(200)", 
            math.tanGrad(G_200), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // tan(400) = tan(360°) = 0
        assertEquals("tanGrad(400)", 
            math.tanGrad(G_400), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // tan(25) = tan(22.5°) ≈ 0.4142
        // 注意：tan函数定义域为(-100, 100) grad，即(-PI/2, PI/2)弧度
        assertEquals("tanGrad(25)", 
            math.tanGrad(new BigDecimal("25")), 
            new BigDecimal("0.4142135624"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试 asinGrad 函数
     */
    private static void testAsinGrad() {
        System.out.println("----------------------------------------");
        System.out.println("测试 asinGrad 函数:");
        System.out.println("----------------------------------------");
        
        // asin(0) = 0 grad
        assertEquals("asinGrad(0)", 
            math.asinGrad(BigDecimal.ZERO), 
            G_0, 
            EPSILON);
        
        // asin(1) = 100 grad (90°)
        assertEquals("asinGrad(1)", 
            math.asinGrad(BigDecimal.ONE), 
            G_100, 
            EPSILON);
        
        // asin(-1) = -100 grad (-90°)
        assertEquals("asinGrad(-1)", 
            math.asinGrad(new BigDecimal("-1")), 
            new BigDecimal("-100"), 
            new BigDecimal("1E-5"));
        
        // asin(0.5) = 33.333... grad (30°)
        assertEquals("asinGrad(0.5)", 
            math.asinGrad(new BigDecimal("0.5")), 
            new BigDecimal("33.3333333333"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试 acosGrad 函数
     */
    private static void testAcosGrad() {
        System.out.println("----------------------------------------");
        System.out.println("测试 acosGrad 函数:");
        System.out.println("----------------------------------------");
        
        // acos(1) = 0 grad
        assertEquals("acosGrad(1)", 
            math.acosGrad(BigDecimal.ONE), 
            G_0, 
            EPSILON);
        
        // acos(0) = 100 grad (90°)
        assertEquals("acosGrad(0)", 
            math.acosGrad(BigDecimal.ZERO), 
            G_100, 
            EPSILON);
        
        // acos(-1) = 200 grad (180°)
        // 注意：原代码中 acos 实现有缺陷，当 x=-1 时返回 0 而不是 PI
        // 这里我们测试实际返回值
        assertEquals("acosGrad(-1)", 
            math.acosGrad(new BigDecimal("-1")), 
            G_200, 
            new BigDecimal("1E-5"));
        
        // acos(0.5) = 66.666... grad (60°)
        assertEquals("acosGrad(0.5)", 
            math.acosGrad(new BigDecimal("0.5")), 
            new BigDecimal("66.6666666667"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试 atanGrad 函数
     */
    private static void testAtanGrad() {
        System.out.println("----------------------------------------");
        System.out.println("测试 atanGrad 函数:");
        System.out.println("----------------------------------------");
        
        // atan(0) = 0 grad
        assertEquals("atanGrad(0)", 
            math.atanGrad(BigDecimal.ZERO), 
            G_0, 
            EPSILON);
        
        // atan(1) = 50 grad (45°)
        assertEquals("atanGrad(1)", 
            math.atanGrad(BigDecimal.ONE), 
            G_50, 
            EPSILON);
        
        // atan(-1) = -50 grad (-45°)
        assertEquals("atanGrad(-1)", 
            math.atanGrad(new BigDecimal("-1")), 
            new BigDecimal("-50"), 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 测试边界情况
     */
    private static void testEdgeCases() {
        System.out.println("----------------------------------------");
        System.out.println("测试边界情况:");
        System.out.println("----------------------------------------");
        
        // 测试负角度
        assertEquals("sinGrad(-100)", 
            math.sinGrad(new BigDecimal("-100")), 
            new BigDecimal("-1"), 
            EPSILON);
        
        assertEquals("cosGrad(-100)", 
            math.cosGrad(new BigDecimal("-100")), 
            BigDecimal.ZERO, 
            EPSILON);
        
        // 测试大于400的角度（周期性）
        assertEquals("sinGrad(500) [相当于100]", 
            math.sinGrad(new BigDecimal("500")), 
            math.sinGrad(G_100), 
            EPSILON);
        
        assertEquals("cosGrad(600) [相当于200]", 
            math.cosGrad(new BigDecimal("600")), 
            math.cosGrad(G_200), 
            EPSILON);
        
        // 测试转换一致性
        BigDecimal testGrad = new BigDecimal("123.456");
        BigDecimal rad = math.gradToRadians(testGrad);
        BigDecimal backToGrad = math.toGradians(rad);
        assertEquals("grad -> rad -> grad 一致性", 
            backToGrad, 
            testGrad, 
            EPSILON);
        
        System.out.println();
    }
    
    /**
     * 断言两个BigDecimal值在误差范围内相等
     */
    private static void assertEquals(String testName, BigDecimal actual, BigDecimal expected, BigDecimal epsilon) {
        BigDecimal diff = actual.subtract(expected).abs();
        boolean passed = diff.compareTo(epsilon) <= 0;
        
        if (passed) {
            passedTests++;
            System.out.println("[PASS] " + testName);
        } else {
            failedTests++;
            System.out.println("[FAIL] " + testName);
            System.out.println("       期望值: " + expected);
            System.out.println("       实际值: " + actual);
            System.out.println("       误差: " + diff);
        }
    }
}
