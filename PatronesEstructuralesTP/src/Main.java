import Adapter.*;
import Bridge.*;
import Decorator.*;
import Facade.*;
import Proxy.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("====PATRÓN ADAPTER====");
        ImpresoraPDF impresora = new ImpresoraPDF();
        impresora.imprimir("TXT","El Principito");
        impresora.imprimir("pDF", "Harry Potter y el Prisionero de Azkaban");
        System.out.println("");

        System.out.println("====PATRÓN BRIDGE====");
        Notificacion alerta = new Alerta(new Email());
        Notificacion recor = new Recordatorio(new SMS());
        Notificacion promo = new Promocion(new Email());
        alerta.notificar("Quedan 500MB de espacio de almacenamiento en Google Drive");
        recor.notificar("MIÉRCOLES 19HS: Clase de Desarrollo de Software 3K10");
        promo.notificar("Carrefour: 50% de descuento a partir de 3 unidades de compra de Jabón Palmolive ");
        System.out.println("");

        System.out.println("====PATRÓN DECORATOR====");
        PlanBasico suscripcionBasica = new PlanBasico();
        PlanDeSuscripcionDecorador suscripcion1= new HD(suscripcionBasica);
        PlanDeSuscripcionDecorador suscripcion2 = new Descargas(suscripcionBasica);
        PlanDeSuscripcionDecorador suscripcion3 = new UltraHD(suscripcionBasica);
        System.out.println(suscripcion1.descripcion());
        System.out.println(suscripcion1.costo());
        System.out.println(suscripcion2.descripcion());
        System.out.println(suscripcion2.costo());
        System.out.println(suscripcion3.descripcion());
        System.out.println(suscripcion3.costo());
        System.out.println("");

        System.out.println("====PATRÓN FACADE====");
        Producto prod1 = new Producto("Shampoo Plusbelle", 1800);
        Producto prod2 = new Producto("Pañales Pampers", 15000);
        Producto prod3 = new Producto("Coca Cola 2,5L", 3200);
        ArrayList<Producto>productos = new ArrayList<>();
        productos.add(prod1);
        productos.add(prod2);
        productos.add(prod3);
        TiendaFacade fachada = new TiendaFacade();
        fachada.comprar(productos,"Lamadrid 200");
        System.out.println("");

        System.out.println("====PATRÓN PROXY====");
        Usuario user1 = new Usuario("Jorge Pérez");
        Usuario user2 = new Usuario("Laureano Rojas");
        user1.setTipoUsuario("LeCTor");
        user2.setTipoUsuario("Experto de negocio");
        user2.setTipoUsuario("CliENTe");
        ArchivoProxy archivo1 = new ArchivoProxy("PatronesEstructuralesTP",".pdf",user1);
        ArchivoProxy archivo2 = new ArchivoProxy("ElPrincipito", ".docx", user2);
        archivo1.abrirArchivo();
        archivo2.abrirArchivo();
    }
}