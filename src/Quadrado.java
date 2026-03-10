public class Quadrado implements Poligono {
    private double lados;

    public Quadrado(double lados) {
        this.lados = lados;
    }

    @Override
    public double calcularArea() {
        return lados * lados;
    }

    @Override
    public double calcularPerimetro() {
        return lados * 4;
    }

    public double getLados() {
        return lados;
    }

    public void setLados(double lados) {
        this.lados = lados;
    }

    @Override
    public double calcularArea(double catAdj, double catOpos) {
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
