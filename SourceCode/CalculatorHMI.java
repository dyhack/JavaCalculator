import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.math.RoundingMode;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JComponent;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

class CalculatorHMI extends JFrame{
    private MixedOperation eq = new MixedOperation(32);
    private GridBagConstraints gridBagConstraints = new GridBagConstraints();
    private GridBagLayout gridBagLayout = new GridBagLayout();
    private DecimalFormat df = new DecimalFormat();

    private boolean _2ndFlag = false;
    private boolean DegRadFlag = true;
    private boolean calculateFlag = false;

    private JButton B_interface = new JButton("\u79D1\u5B66");
    private JTextField T_Eq = new JTextField("");
    private JTextField T_Res = new JTextField("0");
    private JButton B_DegRad = new JButton("Deg");
    private JButton B_F_E = new JButton("F-E");
    private JButton B_M_down = new JButton("M\u2193");
    private JButton B_MC = new JButton("MC");
    private JButton B_MR = new JButton("MR");
    private JButton B_M_add = new JButton("M+");
    private JButton B_M_dec = new JButton("M-");
    private JButton B_MS = new JButton("MS");
    private JButton B_secondFunction = new JButton("2nd");
    private JButton B_sin = new JButton("sin");
    private JButton B_cos = new JButton("cos");
    private JButton B_tan = new JButton("tan");
    private JButton B_Exp = new JButton("Exp");
    private JButton B_sqrt = new JButton("2\u221Ax");
    private JButton B_reciprocal = new JButton("1/x");
    private JButton B_Mod = new JButton("Mod");
    private JButton B_CE = new JButton("CE");
    private JButton B_backspace = new JButton("\u9000");
    private JButton B_square = new JButton("x^2");
    private JButton B_leftBracket = new JButton("(");
    private JButton B_rightBracket = new JButton(")");
    private JButton B_factorial = new JButton("n!");
    private JButton B_div = new JButton("/");
    private JButton B_pow = new JButton("x^n");
    private JButton B_7 = new JButton("7");
    private JButton B_8 = new JButton("8");
    private JButton B_9 = new JButton("9");
    private JButton B_mul = new JButton("*");
    private JButton B_log = new JButton("log");
    private JButton B_4 = new JButton("4");
    private JButton B_5 = new JButton("5");
    private JButton B_6 = new JButton("6");
    private JButton B_dec = new JButton("-");
    private JButton B_ln = new JButton("ln");
    private JButton B_1 = new JButton("1");
    private JButton B_2 = new JButton("2");
    private JButton B_3 = new JButton("3");
    private JButton B_add = new JButton("+");
    private JButton B_pi_e = new JButton("\u03C0");
    private JButton B_negation = new JButton("+/-");
    private JButton B_0 = new JButton("0");
    private JButton B_point = new JButton(".");
    private JButton B_equal = new JButton("=");
    private String S_input = new String("");
    private BigDecimal S_output = new BigDecimal("0");

    public CalculatorHMI(){
        df.setMaximumFractionDigits(32);
        df.setRoundingMode(RoundingMode.HALF_EVEN);
        df.setGroupingSize(3);

        T_Eq.setHorizontalAlignment(JTextField.RIGHT);
        T_Res.setHorizontalAlignment(JTextField.RIGHT);

        this.setSize(400, 520);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(3);
        this.setResizable(true);
        this.setMinimumSize(new java.awt.Dimension(350, 450));
        this.setLayout(gridBagLayout);
        gridBagConstraints.fill = GridBagConstraints.BOTH;
        
        setControl(B_interface,0,0,2,1);
        setControl(T_Eq,0,1,5,1);
        setControl(T_Res,0,2,5,1);
        setControl(B_DegRad,0,3,1,1);
        setControl(B_F_E,1,3,1,1);
        setControl(B_M_down,4,3,1,1);
        setControl(B_MC,0,4,1,1);
        setControl(B_MR,1,4,1,1);
        setControl(B_M_add,2,4,1,1);
        setControl(B_M_dec,3,4,1,1);
        setControl(B_MS,4,4,1,1);
        setControl(B_secondFunction,0,5,1,1);
        setControl(B_sin,1,5,1,1);
        setControl(B_cos,2,5,1,1);
        setControl(B_tan,3,5,1,1);
        setControl(B_Exp,4,5,1,1);
        setControl(B_sqrt,0,6,1,1);
        setControl(B_reciprocal,1,6,1,1);
        setControl(B_Mod,2,6,1,1);
        setControl(B_CE,3,6,1,1);
        setControl(B_backspace,4,6,1,1);
        setControl(B_square,0,7,1,1);
        setControl(B_leftBracket,1,7,1,1);
        setControl(B_rightBracket,2,7,1,1);
        setControl(B_factorial,3,7,1,1);
        setControl(B_div,4,7,1,1);
        setControl(B_pow,0,8,1,1);
        setControl(B_7,1,8,1,1);
        setControl(B_8,2,8,1,1);
        setControl(B_9,3,8,1,1);
        setControl(B_mul,4,8,1,1);
        setControl(B_log,0,9,1,1);
        setControl(B_4,1,9,1,1);
        setControl(B_5,2,9,1,1);
        setControl(B_6,3,9,1,1);
        setControl(B_dec,4,9,1,1);
        setControl(B_ln,0,10,1,1);
        setControl(B_1,1,10,1,1);
        setControl(B_2,2,10,1,1);
        setControl(B_3,3,10,1,1);
        setControl(B_add,4,10,1,1);
        setControl(B_pi_e,0,11,1,1);
        setControl(B_negation,1,11,1,1);
        setControl(B_0,2,11,1,1);
        setControl(B_point,3,11,1,1);
        setControl(B_equal,4,11,1,1);

        B_sin.setMargin(new Insets(0, 0, 0, 0));
        B_cos.setMargin(new Insets(0, 0, 0, 0));
        B_tan.setMargin(new Insets(0, 0, 0, 0));
        B_log.setMargin(new Insets(0, 0, 0, 0));
        B_Mod.setMargin(new Insets(0, 0, 0, 0));
        B_Exp.setMargin(new Insets(0, 0, 0, 0));
        B_backspace.setMargin(new Insets(0, 0, 0, 0));
        B_M_down.setMargin(new Insets(0, 0, 0, 0));
        B_sqrt.setMargin(new Insets(0, 0, 0, 0));
        B_reciprocal.setMargin(new Insets(0, 0, 0, 0));
        B_square.setMargin(new Insets(0, 0, 0, 0));
        B_pow.setMargin(new Insets(0, 0, 0, 0));
        B_ln.setMargin(new Insets(0, 0, 0, 0));
        B_negation.setMargin(new Insets(0, 0, 0, 0));
        B_DegRad.setMargin(new Insets(0, 0, 0, 0));

        B_0.addActionListener(new MyActionListener());
        B_1.addActionListener(new MyActionListener());
        B_2.addActionListener(new MyActionListener());
        B_3.addActionListener(new MyActionListener());
        B_4.addActionListener(new MyActionListener());
        B_5.addActionListener(new MyActionListener());
        B_6.addActionListener(new MyActionListener());
        B_7.addActionListener(new MyActionListener());
        B_8.addActionListener(new MyActionListener());
        B_9.addActionListener(new MyActionListener());
        B_point.addActionListener(new MyActionListener());
        B_add.addActionListener(new MyActionListener());
        B_dec.addActionListener(new MyActionListener());
        B_mul.addActionListener(new MyActionListener());
        B_div.addActionListener(new MyActionListener());
        B_leftBracket.addActionListener(new MyActionListener());
        B_rightBracket.addActionListener(new MyActionListener());
        B_equal.addActionListener(new MyActionListener());
        B_pi_e.addActionListener(new MyActionListener());
        B_CE.addActionListener(new MyActionListener());
        B_backspace.addActionListener(new MyActionListener());
        B_factorial.addActionListener(new MyActionListener());
        B_square.addActionListener(new MyActionListener());
        B_reciprocal.addActionListener(new MyActionListener());
        B_Exp.addActionListener(new MyActionListener());
        B_Mod.addActionListener(new MyActionListener());
        B_sqrt.addActionListener(new MyActionListener());
        B_pow.addActionListener(new MyActionListener());
        B_log.addActionListener(new MyActionListener());
        B_ln.addActionListener(new MyActionListener());
        B_negation.addActionListener(new MyActionListener());
        B_sin.addActionListener(new MyActionListener());
        B_cos.addActionListener(new MyActionListener());
        B_tan.addActionListener(new MyActionListener());
        B_secondFunction.addActionListener(new MyActionListener());
        B_interface.addActionListener(new MyActionListener());
        B_DegRad.addActionListener(new MyActionListener());
        B_interface.setEnabled(false);
        B_F_E.setEnabled(false);
        B_MC.setEnabled(false);
        B_MR.setEnabled(false);
        B_M_add.setEnabled(false);
        B_M_dec.setEnabled(false);
        B_MS.setEnabled(false);
        B_M_down.setEnabled(false);
        B_Exp.setEnabled(false);
        B_negation.setEnabled(false);

        this.setVisible(true);
    }

    class MyActionListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            String str = e.getActionCommand();

            switch(str){
                case "0":case "1":case "2":case "3":case "4":case "5":
                case "6":case "7":case "8":case "9":case ".":case "+":
                case "-":case "*":case "/":case "(":case ")":
                    S_input+=str;
                    break;

                case "=":
                    S_output = eq.getMixedOperationRes(S_input);
                    calculateFlag = true;
                    break;

                case "CE":
                    S_input = "";
                    S_output = BigDecimal.ZERO;
                    break;

                case "\u9000":
                    if(!S_input.isEmpty()){
                        S_input = S_input.substring(0,S_input.length()-1);
                    }
                    break;

                case "Mod":
                    S_input += "%";
                    break;

                case "n!":
                    S_output = eq.bdm.fac(Integer.valueOf(S_input));
                    calculateFlag = true;
                    break;

                case "1/x":
                    S_output = BigDecimal.ONE.divide(new BigDecimal(S_input),eq.bdm.getAccuracy(),BigDecimal.ROUND_HALF_EVEN);
                    calculateFlag = true;
                    break;

                case "Deg":
                    B_DegRad.setText("Rad");
                    DegRadFlag = false;
                    break;

                case "Rad":
                    B_DegRad.setText("Deg");
                    DegRadFlag = true;
                    break;

                case "2nd":
                    if(_2ndFlag){
                        B_sin.setText("sin");
                        B_cos.setText("cos");
                        B_tan.setText("tan");
                        B_sqrt.setText("2\u221Ax");
                        B_square.setText("x^2");
                        B_pow.setText("x^n");
                        B_log.setText("log");
                        B_ln.setText("ln");
                        B_pi_e.setText("\u03C0");
                        _2ndFlag = false;
                    }
                    else{
                        B_sin.setText("asin");
                        B_cos.setText("acos");
                        B_tan.setText("atan");
                        B_sqrt.setText("3\u221Ax");
                        B_square.setText("x^3");
                        B_pow.setText("n\u221Ax");
                        B_log.setText("ylogx");
                        B_ln.setText("e^x");
                        B_pi_e.setText("e");
                        _2ndFlag = true;
                    }
                    break;

                case "sin":
                    S_output = eq.bdm.sin(DegRadFlag ? eq.bdm.toRadians(new BigDecimal(S_input)) : new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "cos":
                    S_output = eq.bdm.cos(DegRadFlag ? eq.bdm.toRadians(new BigDecimal(S_input)) : new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "tan":
                    S_output = eq.bdm.tan(DegRadFlag ? eq.bdm.toRadians(new BigDecimal(S_input)) : new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "asin":
                    S_output = DegRadFlag ? eq.bdm.toDegrees(eq.bdm.asin(new BigDecimal(S_input))) : eq.bdm.asin(new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "acos":
                    S_output = DegRadFlag ? eq.bdm.toDegrees(eq.bdm.acos(new BigDecimal(S_input))) : eq.bdm.acos(new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "atan":
                    S_output = DegRadFlag ? eq.bdm.toDegrees(eq.bdm.atan(new BigDecimal(S_input))) : eq.bdm.atan(new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "2\u221Ax":
                    S_output = eq.bdm.pow(new BigDecimal(S_input),new BigDecimal("0.5"));
                    calculateFlag = true;
                    break;

                case "3\u221Ax":
                    S_output = eq.bdm.pow(new BigDecimal(S_input),BigDecimal.ONE.divide(new BigDecimal("3"),eq.bdm.getAccuracy(),BigDecimal.ROUND_HALF_EVEN));
                    calculateFlag = true;
                    break;

                case "x^2":
                    S_output = eq.bdm.pow(new BigDecimal(S_input),new BigDecimal("2"));
                    calculateFlag = true;
                    break;

                case "x^3":
                    S_output = eq.bdm.pow(new BigDecimal(S_input),new BigDecimal("3"));
                    calculateFlag = true;
                    break;

                case "x^n":
                    S_input += "^";
                    break;

                case "n\u221Ax":
                    S_input += "\u221A";
                    break;

                case "log":
                    S_output = eq.bdm.log(BigDecimal.TEN,new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "ylogx":
                    S_input += "log";
                    break;

                case "ln":
                    S_output = eq.bdm.log(new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "e^x":
                    S_output = eq.bdm.pow(eq.bdm.getE(),new BigDecimal(S_input));
                    calculateFlag = true;
                    break;

                case "\u03C0":
                    S_output = eq.bdm.getPI();
                    calculateFlag = true;
                    break;

                case "e":
                    S_output = eq.bdm.getE();
                    calculateFlag = true;
                    break;

                default:break;
            }
            T_Eq.setText(S_input);
            T_Res.setText(df.format(S_output).toString());

            if(calculateFlag){
                S_input = S_output.toString();
                calculateFlag = false;
            }
        }
    }

    private void setControl(JComponent e, int x, int y, int width, int height){
        gridBagConstraints.gridx = x;
        gridBagConstraints.gridy = y;
        gridBagConstraints.gridwidth = width;
        gridBagConstraints.gridheight = height;
        gridBagLayout.setConstraints(e, gridBagConstraints);
        this.add(e);
    }
}
