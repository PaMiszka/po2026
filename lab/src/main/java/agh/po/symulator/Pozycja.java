package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y){
        this.x=x;
        this.y=y;
    }

    public double getX(){
        return x;
    }
    public double getY(){return y;}
    public void aktualizacja_pozycji(double deltaX, double deltaY){
        this.x += deltaX;
        this.y += deltaY;
    }
    public void przemiesc(double dt, double V, Pozycja cel){
        if(cel==null || dt<=0 || V<=0){
            return;
        }
        double dx=cel.getX()-this.x;
        double dy=cel.getY()-this.y;
        double odleglosc=Math.sqrt(dx*dx+dy*dy);

        if(odleglosc==0){
            return;
        }
        double krok=V*dt;
        if(krok>=odleglosc){
            this.x=cel.getX();
            this.y=cel.getY();
        }
        else{
            this.x+=krok*(dx/odleglosc);
            this.y+=krok*(dy/odleglosc);
        }
    }
    public String getPozycja(){
        return "("+x+","+y+")";
    }
}
