import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

/**
 * MixedOperation类的单元测试
 * 测试混合运算表达式的计算准确性
 */
public class MixedOperationTest {
    
    private MixedOperation mo;
    private static final int ACCURACY = 32;
    private static final double DELTA = 1e-10;
    
    @BeforeEach
    void setUp() {
        mo = new MixedOperation(ACCURACY);
    }
    
    // ==================== 基本四则运算测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "1+2, 3",
        "10+20, 30",
        "100+200, 300",
        "0+0, 0",
        "-5+3, -2"
    })
    @DisplayName("测试加法运算")
    void testAddition(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    @ParameterizedTest
    @CsvSource({
        "5-2, 3",
        "10-3, 7",
        "100-50, 50",
        "0-5, -5",
        "5-10, -5"
    })
    @DisplayName("测试减法运算")
    void testSubtraction(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    @ParameterizedTest
    @CsvSource({
        "2*3, 6",
        "10*5, 50",
        "7*8, 56",
        "0*100, 0",
        "-3*4, -12"
    })
    @DisplayName("测试乘法运算")
    void testMultiplication(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    @ParameterizedTest
    @CsvSource({
        "6/2, 3",
        "10/2, 5",
        "100/4, 25",
        "7/2, 3.5",
        "0/5, 0"
    })
    @DisplayName("测试除法运算")
    void testDivision(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 运算符优先级测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "2+3*4, 14",      // 先乘后加
        "10-2*3, 4",      // 先乘后减
        "20/4+3, 8",      // 先除后加
        "15/3-2, 3",      // 先除后减
        "2*3+4*5, 26",    // 多个乘法
        "10/2+6/3, 7"     // 多个除法
    })
    @DisplayName("测试运算符优先级")
    void testOperatorPrecedence(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 括号运算测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "(2+3)*4, 20",           // 括号改变优先级
        "(10-2)*3, 24",          // 括号内的减法
        "(6/2)+5, 8",            // 括号内的除法
        "((2+3)*4)+5, 25",       // 嵌套括号
        "(1+2)*(3+4), 21",       // 多个括号
        "(100-50)/(10-5), 10"    // 括号内的运算
    })
    @DisplayName("测试括号运算")
    void testParentheses(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 取模运算测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "10%3, 1",
        "15%4, 3",
        "20%5, 0",
        "17%5, 2"
    })
    @DisplayName("测试取模运算")
    void testModulo(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 幂运算测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "2^3, 8",
        "3^2, 9",
        "5^0, 1",
        "10^2, 100",
        "2^10, 1024"
    })
    @DisplayName("测试幂运算")
    void testPower(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 根号运算测试 ====================
    
    @Test
    @DisplayName("测试根号运算")
    void testRoot() {
        // √9 = 3 (表示为 2√9，即9的平方根)
        BigDecimal result = mo.bdm.pow(new BigDecimal("9"), new BigDecimal("0.5"));
        assertTrue(result.subtract(new BigDecimal("3")).abs().doubleValue() < DELTA,
            "9的平方根应接近3");
        
        // √16 = 4
        result = mo.bdm.pow(new BigDecimal("16"), new BigDecimal("0.5"));
        assertTrue(result.subtract(new BigDecimal("4")).abs().doubleValue() < DELTA,
            "16的平方根应接近4");
    }
    
    // ==================== 复杂表达式测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "1+2+3+4+5, 15",                    // 连续加法
        "10-3-2-1, 4",                      // 连续减法
        "2*3*4, 24",                        // 连续乘法
        "24/2/3, 4",                        // 连续除法
        "1+2*3-4/2, 5",                     // 混合运算
        "(1+2)*(3+4)*(5+6), 231",           // 复杂括号
        "100-50+25-10, 65",                 // 加减混合
        "2*3+4*5-6/2, 23"                   // 四则混合
    })
    @DisplayName("测试复杂表达式")
    void testComplexExpressions(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 小数运算测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "1.5+2.5, 4.0",
        "3.3*2, 6.6",
        "10.5/2, 5.25",
        "5.5-2.2, 3.3"
    })
    @DisplayName("测试小数运算")
    void testDecimalOperations(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 负数运算测试 ====================
    
    @ParameterizedTest
    @CsvSource({
        "-5+3, -2",
        "-10-5, -15",
        "-4*3, -12",
        "-12/4, -3",
        "5+(-3), 2",
        "(-2)*(-3), 6"
    })
    @DisplayName("测试负数运算")
    void testNegativeNumbers(String expression, String expected) {
        BigDecimal result = mo.getMixedOperationRes(expression);
        assertEquals(new BigDecimal(expected), result,
            expression + " 应等于 " + expected);
    }
    
    // ==================== 边界情况测试 ====================
    
    @Test
    @DisplayName("测试零值运算")
    void testZeroOperations() {
        assertEquals(BigDecimal.ZERO, mo.getMixedOperationRes("0+0"),
            "0+0 应等于 0");
        assertEquals(BigDecimal.ZERO, mo.getMixedOperationRes("0*100"),
            "0*100 应等于 0");
        assertEquals(BigDecimal.ZERO, mo.getMixedOperationRes("0/5"),
            "0/5 应等于 0");
    }
    
    @Test
    @DisplayName("测试大数运算")
    void testLargeNumbers() {
        BigDecimal result = mo.getMixedOperationRes("999999999+1");
        assertEquals(new BigDecimal("1000000000"), result,
            "大数加法应正确");
        
        result = mo.getMixedOperationRes("1000000*1000000");
        assertEquals(new BigDecimal("1000000000000"), result,
            "大数乘法应正确");
    }
    
    // ==================== 多次计算测试 ====================
    
    @Test
    @DisplayName("测试多次连续计算")
    void testMultipleCalculations() {
        // 第一次计算
        BigDecimal result1 = mo.getMixedOperationRes("1+2");
        assertEquals(new BigDecimal("3"), result1);
        
        // 第二次计算（验证状态被正确重置）
        BigDecimal result2 = mo.getMixedOperationRes("10*5");
        assertEquals(new BigDecimal("50"), result2);
        
        // 第三次计算
        BigDecimal result3 = mo.getMixedOperationRes("(3+4)*2");
        assertEquals(new BigDecimal("14"), result3);
    }
}
