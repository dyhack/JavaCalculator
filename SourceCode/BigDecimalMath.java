import java.math.BigDecimal;
import java.math.BigInteger;

public class BigDecimalMath{
    private final int accuracy;
    private final BigDecimal accuracyNum;

    private final BigDecimal _105_095;
    private final BigDecimal log_105_095;
    private BigDecimal log10;
    private final BigDecimal atan05;
    private final BigDecimal PI2;

    private final static BigDecimal PI = new BigDecimal("3.1415926535897932384626433832795028841971693993751058209749445923078164062862089986280348253421170679");
    private final static BigDecimal E = new BigDecimal("2.7182818284590452353602874713526624977572470936999595749669676277240766303535475945713821785251664274");

    BigDecimalMath(int ac){
        accuracy = ac + 2;
        accuracyNum = BigDecimal.ONE.divide(BigDecimal.TEN.pow(accuracy));
        _105_095 = new BigDecimal("1.05").divide(new BigDecimal("0.95"),accuracy,BigDecimal.ROUND_HALF_EVEN);
        log_105_095 = log_095_105(_105_095);
        atan05 = atan(new BigDecimal("0.5"));
        PI2 = PI.divide(new BigDecimal("2"),accuracy,BigDecimal.ROUND_HALF_EVEN);

        log10 = new BigDecimal("0");
        for(int i=0;i<10;i++){
            log10 = log10.add(log_095_105(new BigDecimal("1.25")));
        }
        log10 = log10.add(log_095_105(new BigDecimal("1.073741824")));
    }

    public int getAccuracy(){
        return accuracy;
    }

    public BigDecimal getPI(){
        return PI;
    }

    public BigDecimal getE(){
        return E;
    }

    public BigDecimal atan(BigDecimal x){
        boolean isMinus = false;
        boolean isGt1 = false;
        boolean isGt05 = false;

        if(x.signum() == -1){
            x = x.negate();
            isMinus = true;
        }

        if(x.compareTo(BigDecimal.ONE) > 0){
            x = BigDecimal.ONE.divide(x,accuracy,BigDecimal.ROUND_HALF_EVEN);
            isGt1 = true;
        }

        if(x.compareTo(new BigDecimal("0.5")) > 0){
            BigDecimal fm = x.multiply(new BigDecimal("0.5")).add(BigDecimal.ONE);
            x = x.subtract(new BigDecimal("0.5")).divide(fm,accuracy,BigDecimal.ROUND_HALF_EVEN);
            isGt05 = true;
        }

        BigDecimal res = new BigDecimal("0");
        BigDecimal term = new BigDecimal("0");
        int i = 0;

        do{
            term = x.pow(4*i+1).divide(new BigDecimal(4*i+1),accuracy,BigDecimal.ROUND_HALF_EVEN);
            term = term.subtract(x.pow(4*i+3).divide(new BigDecimal(4*i+3),accuracy,BigDecimal.ROUND_HALF_EVEN));
            res = res.add(term);
            i++;
        }while(term.compareTo(accuracyNum) > 0);

        if(isGt05){
            res = atan05.add(res);
        }
        if(isGt1){
            res = PI2.subtract(res);
        }
        if(isMinus){
            res = res.negate();
        }

        return res.setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal acos(BigDecimal x){
        return PI2.subtract(asin(x)).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal asin(BigDecimal x){
        boolean isMinus = false;

        if(x.signum() == -1){
            x = x.negate();
            isMinus = true;
        }

        if(x.compareTo(BigDecimal.ONE) > 0){
            System.out.println("参数超出范围,定义域为[-1,1]");
            return BigDecimal.ZERO;
        }
        else if(x.compareTo(BigDecimal.ONE) == 0){
            return PI2;
        }

        BigDecimal res = pow(x,new BigDecimal("2"));
        res = BigDecimal.ONE.subtract(res);
        res = pow(res,new BigDecimal("0.5"));
        res = x.divide(res,accuracy,BigDecimal.ROUND_HALF_EVEN);
        res = atan(res);

        return (isMinus ? res.negate() : res).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal tan(BigDecimal x){
        if(x.abs().compareTo(PI2) >= 0){
            System.out.println("参数超出范围,定义域为(-PI/2,PI/2)");
            return BigDecimal.ZERO;
        }

        return sin(x).divide(cos(x),accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal cos(BigDecimal x){
        boolean isMinus = false;

        x = x.abs();
        int quotient = x.divideToIntegralValue(PI2).intValue();
        x = x.remainder(PI);

        switch(quotient % 4){
            case 1:x = PI.subtract(x);isMinus = true;break;
            case 2:isMinus = true;break;
            case 3:x = PI.subtract(x);break;
        }

        BigDecimal res = new BigDecimal("0");
        BigDecimal term = new BigDecimal("0");
        int i = 0;

        do{
            term = x.pow(2*i).divide(fac(2*i),accuracy,BigDecimal.ROUND_HALF_EVEN);
            res = res.add(i%2==1 ? term.negate() : term);
            i++;
        }while(term.compareTo(accuracyNum) > 0);

        return (isMinus ? res.negate() : res).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal sin(BigDecimal x){
        boolean isMinus = false;

        if(x.compareTo(BigDecimal.ZERO) < 0){
            x = x.negate();
            isMinus = !isMinus;
        }

        int quotient = x.divideToIntegralValue(PI2).intValue();
        x = x.remainder(PI);

        switch(quotient % 4){
            case 1:x = PI.subtract(x);break;
            case 2:isMinus = !isMinus;break;
            case 3:x = PI.subtract(x);isMinus = !isMinus;break;
        }

        BigDecimal res = new BigDecimal("0");
        BigDecimal term = new BigDecimal("0");
        int i = 0;

        do{
            term = x.pow(2*i+1).divide(fac(2*i+1),accuracy,BigDecimal.ROUND_HALF_EVEN);
            res = res.add(i%2==1 ? term.negate() : term);
            i++;
        }while(term.compareTo(accuracyNum) > 0);

        return (isMinus ? res.negate() : res).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal toRadians(BigDecimal deg){
        deg = deg.divide(new BigDecimal("180"),accuracy,BigDecimal.ROUND_HALF_EVEN);
        return deg.multiply(PI).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal toDegrees(BigDecimal rad){
        rad = rad.multiply(new BigDecimal("180"));
        return rad.divide(PI,accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    // ==================== 百分度制(Gradian)支持 ====================
    // 百分度制说明：一个圆周分为400百分度(grad)，记为400^g
    // 换算关系：1^g = 0.9度 = PI/200 弧度
    // ============================================================

    public BigDecimal toGradians(BigDecimal deg){
        return deg.multiply(new BigDecimal("400")).divide(new BigDecimal("180"),accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal fromGradians(BigDecimal grad){
        return grad.multiply(new BigDecimal("180")).divide(new BigDecimal("400"),accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal radiansToGradians(BigDecimal rad){
        return rad.multiply(new BigDecimal("200")).divide(PI,accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal gradiansToRadians(BigDecimal grad){
        return grad.multiply(PI).divide(new BigDecimal("200"),accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal sinGradian(BigDecimal grad){
        BigDecimal rad = gradiansToRadians(grad);
        return sin(rad);
    }

    public BigDecimal cosGradian(BigDecimal grad){
        BigDecimal rad = gradiansToRadians(grad);
        return cos(rad);
    }

    public BigDecimal tanGradian(BigDecimal grad){
        BigDecimal rad = gradiansToRadians(grad);
        return tan(rad);
    }

    public BigDecimal asinGradian(BigDecimal x){
        BigDecimal rad = asin(x);
        return radiansToGradians(rad);
    }

    public BigDecimal acosGradian(BigDecimal x){
        BigDecimal rad = acos(x);
        return radiansToGradians(rad);
    }

    public BigDecimal atanGradian(BigDecimal x){
        BigDecimal rad = atan(x);
        return radiansToGradians(rad);
    }

    // ==================== 百分度制支持结束 ====================

    public BigDecimal pow(BigDecimal a,BigDecimal x){
        boolean isMinus = false;

        if(x.signum() == -1){
            x = x.negate();
            isMinus = true;
        }

        try{
            x.intValueExact();
        }catch(Exception e){
            BigDecimal xlna = x.multiply(log(a)).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
            BigDecimal res = new BigDecimal("0");
            BigDecimal term = new BigDecimal("0");
            int i = 0;
    
            do{
                term = xlna.pow(i).divide(fac(i),accuracy,BigDecimal.ROUND_HALF_EVEN);
                res = res.add(term);
                i++;
            }while(term.abs().compareTo(accuracyNum) > 0);
    
            return isMinus ? BigDecimal.ONE.divide(res,accuracy,BigDecimal.ROUND_HALF_EVEN) : res.setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
        }

        BigDecimal res = a.pow(x.intValue()).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
        return isMinus ? BigDecimal.ONE.divide(res,accuracy,BigDecimal.ROUND_HALF_EVEN) : res.setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal log(BigDecimal a,BigDecimal x){
        BigDecimal res = log(x).divide(log(a),accuracy,BigDecimal.ROUND_HALF_EVEN);
        return res.setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal log(BigDecimal x){
        if(x.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("参数必须大于0");
            return BigDecimal.ZERO;
        }

        BigDecimal res = new BigDecimal("0");
        int ln10Count = 0;
        int ln1_1Count = 0;

        while(x.compareTo(new BigDecimal("5")) > 0){
            x = x.divide(BigDecimal.TEN,accuracy,BigDecimal.ROUND_HALF_EVEN);
            ln10Count++;
        }
        while(x.compareTo(new BigDecimal("0.5")) < 0){
            x = x.multiply(BigDecimal.TEN);
            ln10Count--;
        }

        while(x.compareTo(new BigDecimal("1.05")) > 0){
            x = x.divide(_105_095,accuracy,BigDecimal.ROUND_HALF_EVEN);
            ln1_1Count++;
        }
        while(x.compareTo(new BigDecimal("0.95")) < 0){
            x = x.multiply(_105_095);
            ln1_1Count--;
        }
        x = x.setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);

        res = log10.multiply(new BigDecimal(ln10Count));
        res = res.add(log_105_095.multiply(new BigDecimal(ln1_1Count)));

        return res.add(log_095_105(x)).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    private BigDecimal log_095_105(BigDecimal x){
        if(x.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("参数必须大于0");
            return BigDecimal.ZERO;
        }

        BigDecimal y = (x.subtract(BigDecimal.ONE)).divide(x.add(BigDecimal.ONE),accuracy,BigDecimal.ROUND_HALF_EVEN);
        BigDecimal res = new BigDecimal("0");
        BigDecimal term = new BigDecimal("0");
        int i = 0;

        do{
            term = y.pow(2*i).divide(new BigDecimal(2*i+1),accuracy,BigDecimal.ROUND_HALF_EVEN);
            res = res.add(term);
            i++;
        }while(term.compareTo(accuracyNum) > 0);

        res = res.multiply(y);
        res = res.multiply(new BigDecimal("2"));
        
        return res.setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }

    public BigDecimal fac(int n){
        if(n < 0){
            System.out.println("负数没有阶乘");
            return BigDecimal.ZERO;
        }

        BigInteger res = new BigInteger("1");
        BigInteger Bn = BigInteger.valueOf(n);

        while(Bn.compareTo(BigInteger.ONE) > 0){
            res = res.multiply(Bn);
            Bn = Bn.subtract(BigInteger.ONE);
        }

        return new BigDecimal(res).setScale(accuracy,BigDecimal.ROUND_HALF_EVEN);
    }
}
