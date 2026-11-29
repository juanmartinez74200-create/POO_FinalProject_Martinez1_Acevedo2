package domain;

import java.io.Serializable;
import java.util.LinkedList;

public class Sale implements Serializable {
    private int saleId;
    private Employee employee;
    private Customer customer;
    private static final long serialVersionUID = 1L;
    private LinkedList<VideoGame> videoGames = new LinkedList<>();

    // constructor
    public Sale(int saleId, Employee employee, Customer customer) {
        setSaleId(saleId);
        setEmployee(employee);
        setCustomer(customer);
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        if (saleId >= 0) {
            this.saleId = saleId;
        } else {
            throw new IllegalArgumentException("El id no puede ser negativo");
        }
    }

    public int getAmount() {
        return videoGames.size();
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        if (employee != null) {
            this.employee = employee;
        } else {
            throw new IllegalArgumentException("debe seleccionar un empleado");
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer != null) {
            this.customer = customer;
        } else {
            throw new IllegalArgumentException("debe seleccionar un cliente");
        }
    }

    public LinkedList<VideoGame> getVideoGames() {
        return videoGames;
    }

    public void addVideoGame(VideoGame videoGame, int amount) {
        if (videoGame == null) {
            throw new IllegalArgumentException("Debe seleccionar un videojuego");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (searchGame(videoGame.getId()) != null) {
            throw new IllegalArgumentException("El videojuego ya esta en la lista");
        }
        for (int i = 0; i < amount; i++) {
            videoGames.add(videoGame);
        }
    }

    public int getAmountOf(int idFind) {
        int cont = 0;
        for (VideoGame videoGame : videoGames) {
            if (videoGame.getId() == idFind) {
                cont++;
            }
        }
        return cont;
    }

    public VideoGame searchGame(int idFind) {
        for (VideoGame videoGame : videoGames) {
            if (videoGame.getId() == idFind) {
                return videoGame;
            }
        }
        return null;
    }

    public void deleteVideoGame(int idFind) {
        VideoGame videoGame = searchGame(idFind);
        if (videoGame != null) {
            videoGames.remove(videoGame);
        } else {
            throw new IllegalArgumentException("El videojuego que busca no esta ");
        }
    }

    // calcular la venta total multiplicando la cantidad de unidades por el precio
    // del videojuego
    public float totalPurchase() {
        float total = 0;
        for (VideoGame videoGame : videoGames) {
            total += videoGame.calculateSellingPrice();
        }
        return total;
    }

}
