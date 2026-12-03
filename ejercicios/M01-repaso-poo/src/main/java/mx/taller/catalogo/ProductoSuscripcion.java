package mx.taller.catalogo;

import java.math.BigDecimal;

/**
 * Servicio que se paga por mes (almacenamiento en la nube, antivirus). El precio base
 * es el <b>precio mensual</b>. No se envía, así que <b>no</b> implementa {@link Enviable}.
 *
 * <p>Regla del <b>precio final</b>:
 * <ul>
 *   <li>Precio base × meses.</li>
 *   <li>Si {@code meses >= 12} ({@link #MESES_PARA_DESCUENTO}), se aplica un 10 % de
 *       descuento sobre ese total: se cobra el 90 % ({@link #FACTOR_CON_DESCUENTO}).</li>
 * </ul>
 * Ejemplos: 100 al mes por 6 meses = 600; 50 al mes por 12 meses = 600 × 0.90 = 540.
 *
 * <p>Por implementar en la práctica guiada: {@link #precioFinal()}.
 */
public class ProductoSuscripcion extends Producto {

    /** A partir de cuántos meses de contrato se aplica el descuento. */
    public static final int MESES_PARA_DESCUENTO = 12;

    /** Factor por el que se multiplica el total cuando hay descuento (se cobra el 90 %). */
    public static final BigDecimal FACTOR_CON_DESCUENTO = new BigDecimal("0.90");

    private final int meses;

    /**
     * @param precioBase precio mensual de la suscripción
     * @param meses      meses contratados; debe ser al menos 1
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ProductoSuscripcion(String sku, String nombre, BigDecimal precioBase, int meses) {
        super(sku, nombre, precioBase);
        if (meses < 1) {
            throw new IllegalArgumentException("Los meses deben ser al menos 1");
        }
        this.meses = meses;
    }

    public int getMeses() {
        return meses;
    }

    /**
     * Precio final = precio base × meses, con 10 % de descuento si meses &gt;= 12.
     */
    @Override
    public BigDecimal precioFinal() {
        // throw new UnsupportedOperationException("Por implementar en la práctica guiada");
        return getPrecioBase().multiply(new BigDecimal(meses))
                .multiply(meses >= MESES_PARA_DESCUENTO ? FACTOR_CON_DESCUENTO : BigDecimal.ONE);

    }
}
