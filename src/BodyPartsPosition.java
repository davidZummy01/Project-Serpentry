public class BodyPartsPosition {
    private int x;
    private int y;

    public BodyPartsPosition (int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getXcoordinate (){
        return x;
    }

    public int getYcoordinate (){
        return y;
    }

    public void setXcoordinate (int x){
        this.x = x;
    }

    public void setYcoordinate (int y){
        this.y = y;
    }
}
