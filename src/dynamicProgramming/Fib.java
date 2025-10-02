package dynamicProgramming;

/**
 *
 * 斐波那契数列
 */

public class Fib {
    public int fib(int n) {
        if(n<2){
            return n;
        }
        int p=0,q=0,r=1;
        for(int i=2;i<=n;i++){
            p=q+r;
            q=r;
            r=p;

        }
        return p;
    }
}
