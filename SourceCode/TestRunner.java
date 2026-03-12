import java.math.BigDecimal;

/**
 * 简单的测试运行器
 * 用于在不使用JUnit的情况下运行基本测试
 */
public class TestRunner {
    
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    
    public static void main(String[] args) {
        System.out.println("========== Java计算器单元测试 ==========\n");
        
        // 测试 BigDecimalMath
        System.out.println("----- 测试 BigDecimalMath 类 -----");
        testBigDecimalMath();
        
        // 测试 MixedOperation
        System.out.println("\n----- 测试 MixedOperation 类 -----");
        testMixedOperation();
        
        // 输出测试结果汇总
        System.out.println("\n========== 测试结果汇总 ==========");
        System.out.println("通过测试: " + testsPassed);
        System.out.println("失败测试: " + testsFailed);
        System.out.println("总测试数: " + (testsPassed + testsFailed));
        
        if (testsFailed == 0) {
            System.out.println("\n✓ 所有测试通过!");
        } else {
            System.out.println("\n✗ 有测试失败，请检查!");
        }
    }
    
    private static void testBigDecimalMath() {
        BigDecimalMath bdm = new BigDecimalMath(32);
        
        // 测试阶乘
        assertEquals("5!", new BigDecimal("120"), bdm.fac(5));
        assertEquals("0!", new BigDecimal("1"), bdm.fac(0));
        assertEquals("10!", new BigDecimal("3628800"), bdm.fac(10));
        
        // 测试幂运算
        assertEquals("2^3", new BigDecimal("8"), bdm.pow(new BigDecimal("2"), new BigDecimal("3")));
        assertEquals("5^2", new BigDecimal("25"), bdm.pow(new BigDecimal("5"), new BigDecimal("2")));
        
        // 测试三角函数（使用近似值）
        assertApproximate("sin(0)", 0.0, bdm.sin(BigDecimal.ZERO).doubleValue(), 1e-10);
        assertApproximate("cos(0)", 1.0, bdm.cos(BigDecimal.ZERO).doubleValue(), 1e-10);
        
        // 测试对数
        assertApproximate("ln(1)", 0.0, bdm.log(BigDecimal.ONE).doubleValue(), 1e-10);
        assertApproximate("ln(e)", 1.0, bdm.log(bdm.getE()).doubleValue(), 1e-5);
        
        // 测试常量
        assertTrue("PI > 3.14", bdm.getPI().doubleValue() > 3.14);
        assertTrue("PI < 3.15", bdm.getPI().doubleValue() < 3.15);
        assertTrue("E > 2.71", bdm.getE().doubleValue() > 2.71);
        assertTrue("E < 2.72", bdm.getE().doubleValue() < 2.72);
    }
    
    private static void testMixedOperation() {
        MixedOperation mo = new MixedOperation(32);
        
        // 测试基本运算
        assertEquals("1+2", new BigDecimal("3"), mo.getMixedOperationRes("1+2"));
        assertEquals("10-3", new BigDecimal("7"), mo.getMixedOperationRes("10-3"));
        assertEquals("2*3", new BigDecimal("6"), mo.getMixedOperationRes("2*3"));
        assertEquals("8/2", new BigDecimal("4"), mo.getMixedOperationRes("8/2"));
        
        // 测试运算符优先级
        assertEquals("2+3*4", new BigDecimal("14"), mo.getMixedOperationRes("2+3*4"));
        assertEquals("10-2*3", new BigDecimal("4"), mo.getMixedOperationRes("10-2*3"));
        
        // 测试括号
        assertEquals("(2+3)*4", new BigDecimal("20"), mo.getMixedOperationRes("(2+3)*4"));
        assertEquals("(10-2)*3", new BigDecimal("24"), mo.getMixedOperationRes("(10-2)*3"));
        
        // 测试取模
        assertEquals("10%3", new BigDecimal("1"), mo.getMixedOperationRes("10%3"));
        assertEquals("15%4", new BigDecimal("3"), mo.getMixedOperationRes("15%4"));
        
        // 测试幂运算
        assertEquals("2^3", new BigDecimal("8"), mo.getMixedOperationRes("2^3"));
        assertEquals("3^2", new BigDecimal("9"), mo.getMixedOperationRes("3^2"));
        
        // 测试复杂表达式
        assertEquals("1+2+3+4+5", new BigDecimal("15"), mo.getMixedOperationRes("1+2+3+4+5"));
        assertEquals("(1+2)*(3+4)", new BigDecimal("21"), mo.getMixedOperationRes("(1+2)*(3+4)"));
        assertEquals("2*3+4*5", new BigDecimal("26"), mo.getMixedOperationRes("2*3+4*5"));
    }
    
    // 辅助断言方法
    private static void assertEquals(String testName, BigDecimal expected, BigDecimal actual) {
        if (expected.compareTo(actual) == 0) {
            System.out.println("  ✓ " + testName + " = " + actual);
            testsPassed++;
        } else {
            System.out.println("  ✗ " + testName + " - 期望: " + expected + ", 实际: " + actual);
            testsFailed++;
        }
    }
    
    private static void assertApproximate(String testName, double expected, double actual, double delta) {
        if (Math.abs(expected - actual) < delta) {
            System.out.println("  ✓ " + testName + " ≈ " + actual);
            testsPassed++;
        } else {
            System.out.println("  ✗ " + testName + " - 期望: " + expected + ", 实际: " + actual);
            testsFailed++;
        }
    }
    
    private static void assertTrue(String testName, boolean condition) {
        if (condition) {
            System.out.println("  ✓ " + testName);
            testsPassed++;
        } else {
            System.out.println("  ✗ " + testName + " - 条件不满足");
            testsFailed++;
        }
    }
}
