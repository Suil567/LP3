package observer;

// Sistema de notificaciones para múltiples usuarios
public class AppNotificaciones {

    public static void main(String[] args) {
        TiendaOnline tienda = new TiendaOnline("TecnoShop");

        Cliente ana = new Cliente("Ana");
        Cliente luis = new Cliente("Luis");
        Cliente carlos = new Cliente("Carlos");

        // Los tres clientes se suscriben
        tienda.attach(ana);
        tienda.attach(luis);
        tienda.attach(carlos);

        System.out.println("1) Promoción para todos los suscritos:");
        tienda.lanzarPromocion("Teclado mecánico", 20);

        // Luis se da de baja
        tienda.detach(luis);
        System.out.println("\n2) Luis se dio de baja. Reposición de stock:");
        tienda.reponerStock("Mouse inalámbrico");

        // Luis vuelve a suscribirse
        tienda.attach(luis);
        System.out.println("\n3) Luis volvió a suscribirse. Actualización de producto:");
        tienda.actualizarProducto("Aplicación móvil", "2.0");
    }
}
