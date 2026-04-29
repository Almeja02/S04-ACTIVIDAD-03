package model;

public class Pedido {
    private int id;
    private Cliente cliente;
    private double monto;
    private boolean validado;

    public Pedido(int id, Cliente cliente, double monto) {
        this.id = id;
        this.cliente = cliente;
        this.monto = monto;
        this.validado = false;
    }

    public void validar() {
        System.out.println("Validando pedido #" + id + "...");
        this.validado = true;
        System.out.println("Pedido #" + id + " validado correctamente.");
    }

    public int getId()           { return id; }
    public Cliente getCliente()  { return cliente; }
    public double getMonto()     { return monto; }
    public boolean isValidado()  { return validado; }
}
