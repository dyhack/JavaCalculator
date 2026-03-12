import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

/**
 * BigDecimalMath类的单元测试
 * 测试各种数学运算方法的准确性
 */
public class BigDecimalMathTest {
    
    private BigDecimalMath bdm;
    private static final int ACCURACY = 32;
    private static final double DELTA = 1e-10;
    
    @BeforeEach
    void setUp() {
        bdm = new BigDecimalMath(ACCURACY);
    }
    
    // ==================== 基本运算测试 ====================
    
    @Test
    @DisplayName("测试阶乘计算 - 正常情况")
    void testFactorialNormal() {
        assertEquals(new BigDecimal("1"), bdm.fac(0), "0的阶乘应为1");
        assertEquals(new BigDecimal("1"), bdm.fac(1), "1的阶乘应为1");
        assertEquals(new BigDecimal("120"), bdm.fac(5), "5的阶乘应为120");
        assertEquals(new BigDecimal("3628800"), bdm.fac(10), "10的阶乘应为3628800");
    }
    
    @Test
    @DisplayName("测试阶乘计算 - 负数情况")
    void testFactorialNegative() {
        assertEquals(BigDecimal.ZERO, bdm.fac(-1), "负数的阶乘应返回0");
        assertEquals(BigDecimal.ZERO, bdm.fac(-5), "负数的阶乘应返回0");
    }
    
    @ParameterizedTest
    @CsvSource({
        "2, 3, 8",
        "5, 2, 25",
        "10, 0, 1",
        "2, 10, 1024"
    })
    @DisplayName("测试幂运算 - 整数指数")
    void testPowerInteger(String base, String exp, String expected) {
        BigDecimal result = bdm.pow(new BigDecimal(base), new BigDecimal(exp));
        assertEquals(new BigDecimal(expected), result, 
            base + "的" + exp + "次方应等于" + expected);
    }
    
    @ParameterizedTest
    @CsvSource({
        "4, 0.5, 2",
        "27, 0.3333333333333333, 3",
        "2, -1, 0.5"
    })
    @DisplayName("测试幂运算 - 小数和负指数")
    void testPowerDecimal(String base, String exp, String expected) {
        BigDecimal result = bdm.pow(new BigDecimal(base), new BigDecimal(exp));
        BigDecimal expResult = new BigDecimal(expected);
        assertTrue(result.subtract(expResult).abs().doubleValue() < 1e-5,
            "幂运算结果应在误差范围内");
    }
    
    // ==================== 三角函数测试 ====================
    
    @Test
    @DisplayName("测试正弦函数")
    void testSin() {
        // sin(0) = 0
        assertTrue(bdm.sin(BigDecimal.ZERO).abs().doubleValue() < DELTA,
            "sin(0)应接近0");
        
        // sin(π/2) = 1
        BigDecimal pi2 = bdm.getPI().divide(new BigDecimal("2"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        assertTrue(Math.abs(bdm.sin(pi2).doubleValue() - 1.0) < DELTA,
            "sin(π/2)应接近1");
        
        // sin(π) = 0
        assertTrue(bdm.sin(bdm.getPI()).abs().doubleValue() < DELTA,
            "sin(π)应接近0");
    }
    
    @Test
    @DisplayName("测试余弦函数")
    void testCos() {
        // cos(0) = 1
        assertTrue(Math.abs(bdm.cos(BigDecimal.ZERO).doubleValue() - 1.0) < DELTA,
            "cos(0)应接近1");
        
        // cos(π/2) = 0
        BigDecimal pi2 = bdm.getPI().divide(new BigDecimal("2"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        assertTrue(bdm.cos(pi2).abs().doubleValue() < DELTA,
            "cos(π/2)应接近0");
        
        // cos(π) = -1
        assertTrue(Math.abs(bdm.cos(bdm.getPI()).doubleValue() + 1.0) < DELTA,
            "cos(π)应接近-1");
    }
    
    @Test
    @DisplayName("测试正切函数")
    void testTan() {
        // tan(0) = 0
        assertTrue(bdm.tan(BigDecimal.ZERO).abs().doubleValue() < DELTA,
            "tan(0)应接近0");
        
        // tan(π/4) = 1
        BigDecimal pi4 = bdm.getPI().divide(new BigDecimal("4"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        assertTrue(Math.abs(bdm.tan(pi4).doubleValue() - 1.0) < DELTA,
            "tan(π/4)应接近1");
    }
    
    @Test
    @DisplayName("测试反正弦函数")
    void testAsin() {
        // asin(0) = 0
        assertTrue(bdm.asin(BigDecimal.ZERO).abs().doubleValue() < DELTA,
            "asin(0)应接近0");
        
        // asin(1) = π/2
        BigDecimal pi2 = bdm.getPI().divide(new BigDecimal("2"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        assertTrue(bdm.asin(BigDecimal.ONE).subtract(pi2).abs().doubleValue() < DELTA,
            "asin(1)应接近π/2");
    }
    
    @Test
    @DisplayName("测试反余弦函数")
    void testAcos() {
        // acos(1) = 0
        assertTrue(bdm.acos(BigDecimal.ONE).abs().doubleValue() < DELTA,
            "acos(1)应接近0");
        
        // acos(0) = π/2
        BigDecimal pi2 = bdm.getPI().divide(new BigDecimal("2"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        assertTrue(bdm.acos(BigDecimal.ZERO).subtract(pi2).abs().doubleValue() < DELTA,
            "acos(0)应接近π/2");
    }
    
    @Test
    @DisplayName("测试反正切函数")
    void testAtan() {
        // atan(0) = 0
        assertTrue(bdm.atan(BigDecimal.ZERO).abs().doubleValue() < DELTA,
            "atan(0)应接近0");
        
        // atan(1) = π/4
        BigDecimal pi4 = bdm.getPI().divide(new BigDecimal("4"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        assertTrue(bdm.atan(BigDecimal.ONE).subtract(pi4).abs().doubleValue() < DELTA,
            "atan(1)应接近π/4");
    }
    
    // ==================== 对数运算测试 ====================
    
    @Test
    @DisplayName("测试自然对数")
    void testLn() {
        // ln(1) = 0
        assertTrue(bdm.log(BigDecimal.ONE).abs().doubleValue() < DELTA,
            "ln(1)应接近0");
        
        // ln(e) = 1
        assertTrue(Math.abs(bdm.log(bdm.getE()).doubleValue() - 1.0) < DELTA,
            "ln(e)应接近1");
    }
    
    @Test
    @DisplayName("测试对数 - 非法输入")
    void testLogInvalid() {
        // ln(0) 应该返回0并打印错误信息
        assertEquals(BigDecimal.ZERO, bdm.log(BigDecimal.ZERO),
            "ln(0)应返回0");
        
        // ln(负数) 应该返回0并打印错误信息
        assertEquals(BigDecimal.ZERO, bdm.log(new BigDecimal("-1")),
            "ln(负数)应返回0");
    }
    
    @Test
    @DisplayName("测试通用对数")
    void testLog() {
        // log10(10) = 1
        assertTrue(Math.abs(bdm.log(BigDecimal.TEN, BigDecimal.TEN).doubleValue() - 1.0) < DELTA,
            "log10(10)应接近1");
        
        // log2(8) = 3
        assertTrue(Math.abs(bdm.log(new BigDecimal("2"), new BigDecimal("8")).doubleValue() - 3.0) < DELTA,
            "log2(8)应接近3");
    }
    
    // ==================== 角度转换测试 ====================
    
    @Test
    @DisplayName("测试角度转弧度")
    void testToRadians() {
        // 180度 = π弧度
        BigDecimal result = bdm.toRadians(new BigDecimal("180"));
        assertTrue(result.subtract(bdm.getPI()).abs().doubleValue() < DELTA,
            "180度应等于π弧度");
        
        // 90度 = π/2弧度
        BigDecimal pi2 = bdm.getPI().divide(new BigDecimal("2"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        result = bdm.toRadians(new BigDecimal("90"));
        assertTrue(result.subtract(pi2).abs().doubleValue() < DELTA,
            "90度应等于π/2弧度");
    }
    
    @Test
    @DisplayName("测试弧度转角度")
    void testToDegrees() {
        // π弧度 = 180度
        BigDecimal result = bdm.toDegrees(bdm.getPI());
        assertTrue(result.subtract(new BigDecimal("180")).abs().doubleValue() < DELTA,
            "π弧度应等于180度");
        
        // π/2弧度 = 90度
        BigDecimal pi2 = bdm.getPI().divide(new BigDecimal("2"), ACCURACY, BigDecimal.ROUND_HALF_EVEN);
        result = bdm.toDegrees(pi2);
        assertTrue(result.subtract(new BigDecimal("90")).abs().doubleValue() < DELTA,
            "π/2弧度应等于90度");
    }
    
    // ==================== 常量测试 ====================
    
    @Test
    @DisplayName("测试PI常量")
    void testPI() {
        BigDecimal pi = bdm.getPI();
        assertTrue(pi.doubleValue() > 3.14 && pi.doubleValue() < 3.15,
            "PI值应在3.14和3.15之间");
        // 验证前几位
        String piStr = pi.toString();
        assertTrue(piStr.startsWith("3.14159"),
            "PI应以3.14159开头");
    }
    
    @Test
    @DisplayName("测试E常量")
    void testE() {
        BigDecimal e = bdm.getE();
        assertTrue(e.doubleValue() > 2.71 && e.doubleValue() < 2.72,
            "E值应在2.71和2.72之间");
        // 验证前几位
        String eStr = e.toString();
        assertTrue(eStr.startsWith("2.71828"),
            "E应以2.71828开头");
    }
    
    @Test
    @DisplayName("测试精度获取")
    void testGetAccuracy() {
        assertEquals(ACCURACY + 2, bdm.getAccuracy(),
            "精度应为构造函数参数加2");
    }
}
