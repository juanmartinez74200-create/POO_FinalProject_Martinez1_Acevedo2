package domain;

import java.io.Serializable;

public class Receipt implements Serializable{
    private int receiptId;
    private Sale sale;
    private static final long serialVersionUID = 1L;

    public Receipt(int receiptId,Sale sale){
        setSale(sale);
        setReceiptId(receiptId);
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        if (sale != null) {
        this.sale = sale;
        } else {
            throw new IllegalArgumentException("el recibo debe estar asociada a una venta");
        }
    }

    public int getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(int receiptId) {
       if (receiptId >= 0) {
        this.receiptId = receiptId;
       }else{
        throw new IllegalArgumentException("el id no puede ser negativo");
       }
    }
    
}
