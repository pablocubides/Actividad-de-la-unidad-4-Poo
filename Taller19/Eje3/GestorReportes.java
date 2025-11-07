package Taller19.Eje3;

public class GestorReportes {

    
    interface GeneradorReporte {
        void generarReporte(String nombreReporte);
    }

    
    class ReportePDF implements GeneradorReporte {
        @Override
        public void generarReporte(String nombreReporte) {
            System.out.println("Generando reporte PDF: " + nombreReporte);
        }
    }

    class ReporteExcel implements GeneradorReporte {
        @Override
        public void generarReporte(String nombreReporte) {
            System.out.println("Generando reporte Excel: " + nombreReporte);
        }
    }
    private GeneradorReporte generadorReporte;

    public GestorReportes(GeneradorReporte generadorReporte) {
        this.generadorReporte = generadorReporte;
    }

    public void generar(String nombreReporte) {
        generadorReporte.generarReporte(nombreReporte);
    }

    public static void main(String[] args) {
        GestorReportes gestor = new GestorReportes(new GestorReportes(null).new ReportePDF());
        gestor.generar("Reportes Ventas");

        GestorReportes gestorExcel = new GestorReportes(new GestorReportes(null).new ReporteExcel());
        gestorExcel.generar("Reportes Inventario");
    }
}