package exception;

public class Triangle{
    int a;
    int b;
    int c;

    public Triangle(int a,int b,int c) throws TriangleNegativeSideException{
        if(a < 0 || b < 0 || c < 0){
            throw new TriangleNegativeSideException(){};
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public int getPerimetr(){
        int p = a + b + c;
        return p;
    }

}
