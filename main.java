import java.awt.*;

/**
 * Ventana demostrativa del examen.
 *
 * Solo se usa java.awt, que viene incluido en el JDK. No hay librerias externas
 * ni dependencias que descargar. Los eventos se manejan con expresiones lambda,
 * asi que no hace falta importar java.awt.event.
 *
 * Los datos viven en un arreglo de personas. La lista, los detalles y el
 * historial se alimentan de ese arreglo; atras y siguiente solo mueven un
 * indice de adelante hacia atras.
 */
public class main extends Frame {

    // Datos
    Persona[] personas = new Persona[10];
    int cantidad = 0;
    int indice = 0;

    // Componentes
    List listaPersonas = new List();
    TextArea detalles = new TextArea("", 0, 0, TextArea.SCROLLBARS_NONE);
    TextArea historial = new TextArea("", 0, 0, TextArea.SCROLLBARS_VERTICAL_ONLY);
    TextArea resumen = new TextArea("", 0, 0, TextArea.SCROLLBARS_NONE);

    Button borrar = new Button("borrar");
    Button actualizar = new Button("actualizar");
    Button atras = new Button("atras");
    Button siguiente = new Button("siguiente");
    Button eliminar = new Button("Eliminar");

    Panel contenido;

    Label estado = new Label(" ", Label.LEFT);
    boolean pintando = false;

    public main() {
        setTitle("Ventana");

        // Tamano que se adapta a la pantalla, con un maximo comodo
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(Math.min(1240, pantalla.width - 80),
                Math.min(680, pantalla.height - 120));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Lienzo con borde. Todo se organiza con BorderLayout.
        contenido = new PanelBorde();
        contenido.setLayout(new BorderLayout(14, 14));
        add(contenido, BorderLayout.CENTER);

        // Estilo de los componentes
        listaPersonas.setFont(new Font("Arial", Font.PLAIN, 16));

        detalles.setFont(new Font("Monospaced", Font.PLAIN, 12));
        detalles.setBackground(Color.WHITE);
        detalles.setEditable(true);

        historial.setFont(new Font("Monospaced", Font.PLAIN, 12));
        historial.setBackground(Color.WHITE);
        historial.setEditable(false);

        resumen.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resumen.setBackground(Color.WHITE);
        resumen.setEditable(false);

        Button[] botones = {borrar, actualizar, atras, siguiente, eliminar};
        for (int i = 0; i < botones.length; i++) {
            botones[i].setFont(new Font("Arial", Font.PLAIN, 16));
        }

        // Oeste: lista de personas
        Panel cajaPersonas = caja();
        cajaPersonas.setPreferredSize(new Dimension(210, 0));
        cajaPersonas.add(listaPersonas, BorderLayout.CENTER);

        // Este: historial de transacciones
        Panel cajaHistorial = caja();
        cajaHistorial.setPreferredSize(new Dimension(380, 0));
        cajaHistorial.add(titulo("historial de transacciones"), BorderLayout.NORTH);
        cajaHistorial.add(historial, BorderLayout.CENTER);

        // Centro: detalles arriba y botones/resumen abajo
        Panel central = new Panel(new BorderLayout(14, 14));

        Panel cajaDetalles = caja();
        cajaDetalles.setPreferredSize(new Dimension(0, 320));
        cajaDetalles.add(titulo("detalles"), BorderLayout.NORTH);
        cajaDetalles.add(detalles, BorderLayout.CENTER);
        central.add(cajaDetalles, BorderLayout.NORTH);

        Panel inferior = new Panel(new BorderLayout(14, 0));

        Panel rejilla = new Panel(new GridLayout(2, 2, 20, 15));
        rejilla.add(borrar);
        rejilla.add(actualizar);
        rejilla.add(atras);
        rejilla.add(siguiente);

        Panel filaEliminar = new Panel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        filaEliminar.add(eliminar);

        Panel botonesPanel = new Panel(new BorderLayout(0, 12));
        botonesPanel.add(rejilla, BorderLayout.CENTER);
        botonesPanel.add(filaEliminar, BorderLayout.SOUTH);

        Panel cajaResumen = caja();
        cajaResumen.setPreferredSize(new Dimension(200, 0));
        cajaResumen.add(titulo("Resumen"), BorderLayout.NORTH);
        cajaResumen.add(resumen, BorderLayout.CENTER);

        inferior.add(botonesPanel, BorderLayout.CENTER);
        inferior.add(cajaResumen, BorderLayout.EAST);
        central.add(inferior, BorderLayout.CENTER);

        contenido.add(cajaPersonas, BorderLayout.WEST);
        contenido.add(central, BorderLayout.CENTER);
        contenido.add(cajaHistorial, BorderLayout.EAST);

        // Barra de estado en la parte inferior
        estado.setFont(new Font("Arial", Font.PLAIN, 12));
        estado.setForeground(new Color(90, 90, 90));
        contenido.add(estado, BorderLayout.SOUTH);

        // Avisa cuando el usuario esta editando los datos
        detalles.addTextListener(e -> {
            if (!pintando && cantidad > 0) {
                estado.setForeground(new Color(170, 95, 0));
                estado.setText("Editando datos de " + personas[indice].nombre
                        + ". Pulse actualizar para guardar.");
            }
        });

        cargarDatos();
        eventos();
        mostrar(0);
    }

    /** Cierra la ventana al pulsar la X, sin importar java.awt.event. */
    public void processWindowEvent(java.awt.event.WindowEvent evento) {
        if (evento.getID() == java.awt.event.WindowEvent.WINDOW_CLOSING) {
            System.exit(0);
        }
        super.processWindowEvent(evento);
    }

    /** Llena el arreglo con personas y transacciones ficticias. */
    private void cargarDatos() {
        personas[0] = new Persona("Ana Perez", "V-12345678", 28, "Maracaibo",
                "0414-1234567", new Transaccion[]{
                new Transaccion("05/11/2026", "Pago de servicio", -120.00),
                new Transaccion("12/11/2026", "Deposito", 850.00),
                new Transaccion("20/11/2026", "Transferencia", -300.00),
                new Transaccion("02/12/2026", "Compra", -95.50)
        });

        personas[1] = new Persona("Luis Gomez", "V-23456789", 35, "Caracas",
                "0412-7654321", new Transaccion[]{
                new Transaccion("03/11/2026", "Nomina", 1200.00),
                new Transaccion("10/11/2026", "Pago de tarjeta", -430.00),
                new Transaccion("25/11/2026", "Retiro", -200.00)
        });

        personas[2] = new Persona("Marta Diaz", "V-34567890", 42, "Valencia",
                "0424-1122334", new Transaccion[]{
                new Transaccion("07/11/2026", "Deposito", 500.00),
                new Transaccion("15/11/2026", "Servicios", -180.00),
                new Transaccion("28/11/2026", "Transferencia", 250.00),
                new Transaccion("01/12/2026", "Pago de alquiler", -400.00)
        });

        cantidad = 3;
        refrescarLista();
    }

    /** Conecta la lista y los botones. */
    private void eventos() {
        atras.addActionListener(e -> mover(-1));
        siguiente.addActionListener(e -> mover(1));
        actualizar.addActionListener(e -> actualizarDatos());
        borrar.addActionListener(e -> borrarCliente());
        eliminar.addActionListener(e -> eliminarTodo());

        listaPersonas.addItemListener(e -> {
            int seleccion = listaPersonas.getSelectedIndex();
            if (seleccion >= 0) {
                mostrar(seleccion);
            }
        });
    }

    /** Mueve el indice hacia adelante o hacia atras dentro del arreglo. */
    private void mover(int paso) {
        mostrar(indice + paso);
    }

    /** Muestra en pantalla los datos de la persona indicada. */
    private void mostrar(int i) {
        if (cantidad == 0) {
            indice = 0;
            limpiar();
            estado.setForeground(new Color(90, 90, 90));
            estado.setText("No hay clientes registrados.");
            return;
        }

        if (i < 0) {
            i = 0;
        }
        if (i > cantidad - 1) {
            i = cantidad - 1;
        }
        indice = i;

        if (listaPersonas.getSelectedIndex() != i) {
            listaPersonas.select(i);
        }

        Persona p = personas[i];

        pintando = true;
        detalles.setText(String.format(
                "Nombre:   %s%n"
                        + "Cedula:   %s%n"
                        + "Edad:     %d%n"
                        + "Ciudad:   %s%n"
                        + "Telefono: %s%n",
                p.nombre, p.cedula, p.edad, p.ciudad, p.telefono));
        pintando = false;

        estado.setForeground(new Color(90, 90, 90));
        estado.setText("Mostrando " + (i + 1) + " de " + cantidad + ": " + p.nombre);

        StringBuilder lista = new StringBuilder();
        lista.append(String.format("%-10s %-17s %9s%n", "FECHA", "DESCRIPCION", "MONTO"));
        lista.append("--------------------------------------").append(System.lineSeparator());

        double ingresos = 0;
        double egresos = 0;

        for (int j = 0; j < p.transacciones.length; j++) {
            Transaccion t = p.transacciones[j];
            lista.append(String.format("%-10s %-17.17s %9.2f%n",
                    t.fecha, t.descripcion, t.monto));

            if (t.monto >= 0) {
                ingresos += t.monto;
            } else {
                egresos -= t.monto;
            }
        }
        historial.setText(lista.toString());

        resumen.setText(String.format(
                "%s%n"
                        + "%d anos, %s%n"
                        + "Movimientos: %d%n"
                        + "Ingresos: %9.2f%n"
                        + "Egresos:  %9.2f%n"
                        + "Saldo:    %9.2f%n",
                p.nombre, p.edad, p.ciudad, p.transacciones.length,
                ingresos, egresos, ingresos - egresos));
    }

    /** Lee los detalles editados y actualiza todos los datos del cliente. */
    private void actualizarDatos() {
        if (cantidad == 0) {
            return;
        }

        Persona p = personas[indice];

        if (!confirmar("Actualizar los datos de " + p.nombre + "?")) {
            return;
        }

        String[] lineas = detalles.getText().split("\\R");

        if (lineas.length >= 5) {
            p.nombre = valor(lineas[0]);
            p.cedula = valor(lineas[1]);
            p.ciudad = valor(lineas[3]);
            p.telefono = valor(lineas[4]);

            try {
                p.edad = Integer.parseInt(valor(lineas[2]));
            } catch (NumberFormatException e) {
                // Si la edad no es un numero, se conserva la anterior.
            }
        }

        if (!p.nombre.isEmpty()) {
            listaPersonas.replaceItem(p.nombre, indice);
        }

        mostrar(indice);
        estado.setForeground(new Color(20, 120, 40));
        estado.setText("Datos de " + p.nombre + " actualizados correctamente.");
    }

    /** Toma el texto que aparece despues de los dos puntos. */
    private String valor(String linea) {
        int posicion = linea.indexOf(':');
        return posicion >= 0 ? linea.substring(posicion + 1).trim() : linea.trim();
    }

    /** Borra solo el cliente seleccionado. */
    private void borrarCliente() {
        if (cantidad == 0) {
            return;
        }
        if (!confirmar("Borrar a " + personas[indice].nombre + "?")) {
            return;
        }

        for (int i = indice; i < cantidad - 1; i++) {
            personas[i] = personas[i + 1];
        }
        cantidad--;
        personas[cantidad] = null;

        refrescarLista();
        mostrar(Math.min(indice, cantidad - 1));
        estado.setForeground(new Color(90, 90, 90));
        estado.setText(cantidad == 0
                ? "No quedan clientes."
                : "Cliente eliminado. Quedan " + cantidad + ".");
    }

    /** Borra todos los clientes. */
    private void eliminarTodo() {
        if (cantidad == 0) {
            return;
        }
        if (!confirmar("Eliminar todos los clientes?")) {
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            personas[i] = null;
        }
        cantidad = 0;
        indice = 0;
        listaPersonas.removeAll();
        limpiar();
        estado.setForeground(new Color(90, 90, 90));
        estado.setText("Todos los clientes fueron eliminados.");
    }

    /** Vuelve a llenar la lista con los clientes que quedan. */
    private void refrescarLista() {
        listaPersonas.removeAll();
        for (int i = 0; i < cantidad; i++) {
            listaPersonas.add(personas[i].nombre);
        }
    }

    /** Limpia los paneles de informacion. */
    private void limpiar() {
        detalles.setText("");
        historial.setText("");
        resumen.setText("");
    }

    /** Muestra un dialogo de confirmacion y devuelve true si acepta. */
    private boolean confirmar(String mensaje) {
        final boolean[] respuesta = {false};

        Dialogo dialogo = new Dialogo(this, "Confirmar", true);
        dialogo.setLayout(null);
        dialogo.setSize(360, 170);
        dialogo.setResizable(false);

        Label texto = new Label(mensaje, Label.CENTER);
        texto.setFont(new Font("Arial", Font.PLAIN, 14));
        texto.setBounds(10, 45, 340, 30);

        Button si = new Button("Si");
        Button no = new Button("No");
        si.setBounds(70, 105, 90, 32);
        no.setBounds(200, 105, 90, 32);

        si.addActionListener(e -> {
            respuesta[0] = true;
            dialogo.dispose();
        });
        no.addActionListener(e -> dialogo.dispose());

        dialogo.add(texto);
        dialogo.add(si);
        dialogo.add(no);
        dialogo.setLocation(
                getX() + (getWidth() - dialogo.getWidth()) / 2,
                getY() + (getHeight() - dialogo.getHeight()) / 2);
        dialogo.setVisible(true);

        return respuesta[0];
    }

    /** Caja con borde y distribucion interna. */
    private Panel caja() {
        Panel caja = new PanelBorde();
        caja.setLayout(new BorderLayout(8, 8));
        caja.setBackground(Color.WHITE);
        return caja;
    }

    /** Titulo de cada seccion. */
    private Label titulo(String texto) {
        Label titulo = new Label(texto, Label.LEFT);
        titulo.setFont(new Font("Arial", Font.PLAIN, 18));
        return titulo;
    }

    public static void main(String[] args) {
        // Mantiene las coordenadas tal cual, sin escalado por DPI.
        System.setProperty("sun.java2d.uiScale", "1");
        new main().setVisible(true);
    }
}
