import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Dimension;
import java.lang.reflect.Field;

public class TestCalculator {
    public static void main(String[] args) {
        System.out.println("=== Java Calculator Test ===");
        System.out.println();
        
        CalculatorHMI calculator = new CalculatorHMI();
        
        try {
            Thread.sleep(1000);
            
            System.out.println("1. Window Size Test:");
            Dimension size = calculator.getSize();
            System.out.println("   - Window size: " + size.width + "x" + size.height);
            System.out.println("   - Resizable: " + calculator.isResizable());
            
            Dimension minSize = calculator.getMinimumSize();
            System.out.println("   - Minimum size: " + minSize.width + "x" + minSize.height);
            System.out.println();
            
            System.out.println("2. Button Text Test:");
            testButtonText(calculator, "B_interface", "\u79d1\u5b66");
            testButtonText(calculator, "B_sqrt", "2\u221ax");
            testButtonText(calculator, "B_backspace", "\u2190");
            testButtonText(calculator, "B_pi_e", "\u03c0");
            testButtonText(calculator, "B_M_down", "M\u2193");
            testButtonText(calculator, "B_0", "0");
            testButtonText(calculator, "B_1", "1");
            testButtonText(calculator, "B_add", "+");
            testButtonText(calculator, "B_equal", "=");
            testButtonText(calculator, "B_sin", "sin");
            testButtonText(calculator, "B_cos", "cos");
            testButtonText(calculator, "B_tan", "tan");
            
            System.out.println();
            System.out.println("3. Text Field Test:");
            JTextField resField = (JTextField) getPrivateField(calculator, "T_Res");
            System.out.println("   - Result field init: " + resField.getText());
            
            JTextField eqField = (JTextField) getPrivateField(calculator, "T_Eq");
            System.out.println("   - Equation field init: '" + eqField.getText() + "'");
            
            System.out.println();
            System.out.println("=== Test Complete ===");
            System.out.println("Manual tests:");
            System.out.println("1. Resize the window by dragging edges");
            System.out.println("2. Verify all button texts display correctly");
            System.out.println("3. Press 2nd button to toggle second functions");
            System.out.println("4. Test basic calculation (e.g. 2+2=)");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void testButtonText(CalculatorHMI calc, String fieldName, String expected) {
        try {
            JButton btn = (JButton) getPrivateField(calc, fieldName);
            String actual = btn.getText();
            String status = actual.equals(expected) ? "OK" : "FAIL ('" + actual + "')";
            System.out.println("   [" + status + "] " + fieldName + ": '" + expected + "'");
        } catch (Exception e) {
            System.out.println("   [ERROR] " + fieldName + ": access failed");
        }
    }
    
    private static Object getPrivateField(Object obj, String fieldName) throws Exception {
        Field field = obj.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(obj);
    }
}
