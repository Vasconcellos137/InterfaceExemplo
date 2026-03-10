public class TrianguloRetangulo implements Poligono {
    private double hip;
    private double catAdj;
    private double catOpos;

    public TrianguloRetangulo(double catAdj, double catOpos) {
        this.hip = Math.sqrt((catAdj * catAdj) + (catOpos * catOpos));
        this.catAdj = catAdj;
        this.catOpos = catOpos;
    }

    
    public double getHip() {
        return hip;
    }

    public void setHip(double hip) {
        this.hip = hip;
    }

    public double getCatAdj() {
        return catAdj;
    }

    public void setCatAdj(double catAdj) {
        this.catAdj = catAdj;
    }

    public double getCatOpos() {
        return catOpos;
    }

    public void setCatOpos(double catOpos) {
        this.catOpos = catOpos;
    }


    @Override
    public double calcularPerimetro() {
        return catAdj + catOpos + hip;
    }

    @Override
    public double calcularArea(double catAdj, double catOpos) {
        return (catAdj * catOpos) / 2;
    }


    @Override
    public double calcularArea() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calcularArea'");
    }


    @Override
    public double calcularArea(double lados) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calcularArea'");
    }


    @Override
    public double calcularPerimetro(double lados) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calcularPerimetro'");
    }

}
