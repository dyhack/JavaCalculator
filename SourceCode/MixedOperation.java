import java.util.ArrayList;
import java.util.Stack;
import java.util.HashMap;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.math.BigDecimal;

class MixedOperation{
    private final int accuracy;
    private final Pattern p = Pattern.compile("(^-|(?<=\\D)-)?[\\d.]+|[+\\-*\\/%!()#^]|log");
    private final HashMap<String,Integer> prio = new HashMap<String,Integer>();
    private ArrayList<String> eq1 = new ArrayList<String>();
    private ArrayList<String> eq2 = new ArrayList<String>();
    private Stack<String> stk = new Stack<String>();
    public BigDecimalMath bdm;

    MixedOperation(int accuracy){
        this.accuracy = accuracy;
        bdm = new BigDecimalMath(accuracy);

        prio.put("(",0);
        prio.put(")",0);
        prio.put("+",1);
        prio.put("-",1);
        prio.put("*",2);
        prio.put("/",2);
        prio.put("%",2);
        prio.put("^",3);
        prio.put("#",4);
        prio.put("log",4);
    }

    private void pretreatment(String s){ 
        Matcher m = p.matcher(s);

        while(m.find()){
            eq1.add(m.group());
        }
    }

    private void Infix2Postfix(){ 
        for(int i=0;i<eq1.size();i++){
            if(prio.get(eq1.get(i)) != null){
                String c = eq1.get(i);
                if(stk.empty() || c.equals("(")){
                    stk.push(c);
                }
                else if(c.equals(")")){
                    while(!stk.peek().equals("("))
                        eq2.add(stk.pop());
                    stk.pop();
                }
                else if(prio.get(c) > prio.get(stk.peek())){
                    stk.push(c);
                }
                else{
                    while(!stk.empty() && !stk.peek().equals("(") && prio.get(stk.peek())>=prio.get(c)){
                        eq2.add(stk.pop());
                    }
                    stk.push(c);
                }
            }
            else{
                eq2.add(eq1.get(i));
            }
        }
        while(!stk.empty()){
            eq2.add(stk.pop());
        }
    }

    private String postfixCalculate(){ 
        BigDecimal p1,p2;
        BigDecimal p3 = new BigDecimal("0");

        for(int i=0;i<eq2.size();i++){
            if(prio.get(eq2.get(i)) == null){
                stk.push(eq2.get(i));
            }
            else{
                String c = eq2.get(i);
                p1 = new BigDecimal(stk.pop());
                p2 = new BigDecimal(stk.pop());

                switch(c){
                    case "+":p3 = p2.add(p1);break;
                    case "-":p3 = p2.subtract(p1);break;
                    case "*":p3 = p2.multiply(p1);break;
                    case "/":
                        p3 = p2.divide(p1,32,BigDecimal.ROUND_HALF_EVEN);
                        break;
                    case "%":p3 = p2.remainder(p1);break;
                    case "^":
                        p3 = bdm.pow(p2,p1);
                        break;
                    case "#":
                        p3 = bdm.pow(p1,BigDecimal.ONE.divide(p2,bdm.getAccuracy(),BigDecimal.ROUND_HALF_EVEN));
                        break;
                    case "log":
                        p3 = bdm.log(p1,p2);
                        break;
                    default:p3=BigDecimal.ZERO;break;
                }
                stk.push(p3.toString());
            }
        }
        return stk.pop();
    }

    public BigDecimal getMixedOperationRes(String s){
        eq1.clear();
        eq2.clear();
        while(!stk.empty()){
            stk.pop();
        }

        pretreatment(s);
        Infix2Postfix();
        return new BigDecimal(postfixCalculate());
    }
}
