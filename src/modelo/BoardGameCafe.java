package modelo;

import java.util.ArrayList;

public class BoardGameCafe {

    private Administrador administrador;
    private ArrayList<Cliente> clientes;
    private ArrayList<Empleado> empleados;
    private ArrayList<Mesa> mesas;
    private ArrayList<JuegoDeMesa> juegos;
    private ArrayList<Prestamo> prestamos;
    private ArrayList<Venta> ventas;
    private ArrayList<Alimento> menu;
    private Inventario inventarioPrestamo;
    private ArrayList<InventarioVenta> inventarioVenta;

    public BoardGameCafe(Administrador administrador) {
        this.administrador = administrador;
        this.clientes = new ArrayList<Cliente>();
        this.empleados = new ArrayList<Empleado>();
        this.mesas = new ArrayList<Mesa>();
        this.juegos = new ArrayList<JuegoDeMesa>();
        this.prestamos = new ArrayList<Prestamo>();
        this.ventas = new ArrayList<Venta>();
        this.menu = new ArrayList<Alimento>();
        this.inventarioPrestamo = new Inventario();
        this.inventarioVenta = new ArrayList<InventarioVenta>();
    }

    // ================================================================
    // BUSCAR COSAS
    // ================================================================

    public Cliente buscarCliente(String idCliente) {
        for (Cliente c : clientes) {
            if (c.getIdUsuario().equals(idCliente)) {
                return c;
            }
        }
        return null;
    }

    public Empleado buscarEmpleado(String idEmpleado) {
        for (Empleado e : empleados) {
            if (e.getIdUsuario().equals(idEmpleado)) {
                return e;
            }
        }
        return null;
    }

    public Mesa buscarMesa(String idMesa) {
        for (Mesa m : mesas) {
            if (m.getIdMesa().equals(idMesa)) {
                return m;
            }
        }
        return null;
    }

    public JuegoDeMesa buscarJuego(String idJuego) {
        for (JuegoDeMesa j : juegos) {
            if (j.getIdJuego().equals(idJuego)) {
                return j;
            }
        }
        return null;
    }

    public CopiaJuego buscarCopiaDisponible(String idJuego) {
        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return null;
        }
        for (CopiaJuego copia : juego.getCopias()) {
            if (copia.isDisponible()) {
                return copia;
            }
        }
        return null;
    }

    public Alimento buscarAlimento(String idAlimento) {
        for (Alimento a : menu) {
            if (a.getIdProducto().equals(idAlimento)) {
                return a;
            }
        }
        return null;
    }

    public InventarioVenta buscarInventarioVenta(String idJuego) {
        for (InventarioVenta iv : inventarioVenta) {
            for (JuegoDeMesa j : iv.getJuegos()) {
                if (j.getIdJuego().equals(idJuego)) {
                    return iv;
                }
            }
        }
        return null;
    }

    // Devuelve la mesa que tiene asignada un cliente actualmente
    public Mesa buscarMesaDeCliente(String idCliente) {
        for (Mesa m : mesas) {
            if (m.isOcupada() && m.getIdCliente() != null
                    && m.getIdCliente().equals(idCliente)) {
                return m;
            }
        }
        return null;
    }

    // Cuenta cuántos préstamos activos tiene un cliente en este momento
    public int contarPrestamosActivosCliente(String idCliente) {
        int contador = 0;
        for (Prestamo p : prestamos) {
            if (p.getIdUsuario().equals(idCliente) && p.isActivo()) {
                contador++;
            }
        }
        return contador;
    }

    // Cuenta cuántas personas hay actualmente en el café
    public int contarPersonasEnCafe() {
        int total = 0;
        for (Mesa m : mesas) {
            if (m.isOcupada()) {
                total += m.getNumeroPersonas();
            }
        }
        return total;
    }

    // ================================================================
    // RESERVAR MESA
    // El cliente indica cuántas personas son, si hay niños y jóvenes.
    // Se rechaza si supera la capacidad máxima del café.
    // ================================================================
    public String reservarMesa(String idCliente, String idMesa,
                               int numeroPersonas, int numeroNinos, int numeroJovenes) {

        Cliente cliente = buscarCliente(idCliente);
        if (cliente == null) {
            return "Error: cliente no encontrado.";
        }

        Mesa mesa = buscarMesa(idMesa);
        if (mesa == null) {
            return "Error: mesa no encontrada.";
        }

        if (mesa.isOcupada()) {
            return "Error: la mesa " + idMesa + " ya está ocupada.";
        }

        // Verificar capacidad máxima del café
        int personasActuales = contarPersonasEnCafe();
        if (personasActuales + numeroPersonas > administrador.getCapacidadMaxima()) {
            return "Error: el café está lleno. Capacidad máxima: "
                    + administrador.getCapacidadMaxima() + " personas.";
        }

        // Crear la reserva
        String idReserva = "R" + (cliente.getReservas().size() + 1);
        Reserva reserva = new Reserva(idReserva, idMesa, idCliente,
                                      numeroPersonas, numeroNinos, numeroJovenes);
        cliente.getReservas().add(reserva);

        // Ocupar la mesa
        mesa.setOcupada(true);
        mesa.setIdCliente(idCliente);
        mesa.setNumeroPersonas(numeroPersonas);
        mesa.setNumeroNinos(numeroNinos);
        mesa.setNumeroJovenes(numeroJovenes);

        return "Reserva exitosa. Mesa " + idMesa + " asignada a " + cliente.getNombre() + ".";
    }

    // ================================================================
    // LIBERAR MESA
    // El cliente se va. Se devuelven los juegos prestados.
    // ================================================================
    public String liberarMesa(String idCliente) {

        Mesa mesa = buscarMesaDeCliente(idCliente);
        if (mesa == null) {
            return "Error: el cliente no tiene una mesa asignada.";
        }

        // Devolver todos los préstamos activos de esa mesa
        for (Prestamo p : prestamos) {
            if (p.isActivo() && mesa.getIdMesa().equals(p.getIdMesa())) {
                for (CopiaJuego copia : p.getCopias()) {
                    copia.setDisponible(true);
                }
                p.setActivo(false);
                p.setFechaDevolucion(obtenerFechaActual());
            }
        }

        // Limpiar la mesa
        mesa.setOcupada(false);
        mesa.setIdCliente(null);
        mesa.setNumeroPersonas(0);
        mesa.setNumeroNinos(0);
        mesa.setNumeroJovenes(0);

        return "Mesa " + mesa.getIdMesa() + " liberada. Juegos devueltos correctamente.";
    }

    // ================================================================
    // PEDIR PRÉSTAMO DE JUEGO (cliente)
    // Máximo 2 juegos simultáneos. Verifica edad, número de jugadores y disponibilidad. Advierte si el juego es difícil sin mesero. 
    // ================================================================
    public String pedirPrestamoCliente(String idCliente, String idJuego) {

        Cliente cliente = buscarCliente(idCliente);
        if (cliente == null) {
            return "Error: cliente no encontrado.";
        }

        // El cliente necesita una mesa
        Mesa mesa = buscarMesaDeCliente(idCliente);
        if (mesa == null) {
            return "Error: necesitas una mesa para pedir un préstamo.";
        }

        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return "Error: juego no encontrado.";
        }

        // Verificar que el juego sea apto para el número de personas
        if (mesa.getNumeroPersonas() < juego.getMinJugadores()
                || mesa.getNumeroPersonas() > juego.getMaxJugadores()) {
            return "Error: el juego '" + juego.getNombre() + "' necesita entre "
                    + juego.getMinJugadores() + " y " + juego.getMaxJugadores()
                    + " jugadores. Tu mesa tiene " + mesa.getNumeroPersonas() + ".";
        }

        // Verificar restricción de edad
        // edadMinima 5 = no apto para niños menores de 5
        // edadMinima 18 = solo adultos
        if (juego.getEdadMinima() >= 18 && (mesa.getNumeroNinos() > 0 || mesa.getNumeroJovenes() > 0)) {
            return "Error: el juego '" + juego.getNombre() + "' es solo para adultos.";
        }
        if (juego.getEdadMinima() >= 5 && mesa.getNumeroNinos() > 0) {
            return "Error: el juego '" + juego.getNombre() + "' no es apto para niños menores de 5 años.";
        }

        // Verificar que no haya bebida caliente si el juego es de Acción
        if (juego.getCategoria().equals("ACCION") && mesaTieneBebidaCaliente(mesa.getIdMesa())) {
            return "Error: no se puede prestar un juego de Acción a una mesa con bebida caliente.";
        }

        // Verificar disponibilidad
        CopiaJuego copia = buscarCopiaDisponible(idJuego);
        if (copia == null) {
            return "El juego '" + juego.getNombre() + "' está en el catálogo pero no hay copias disponibles ahora.";
        }

        // Registrar el préstamo
        String idPrestamo = "P" + (prestamos.size() + 1);
        Prestamo prestamo = new Prestamo(idPrestamo, obtenerFechaActual(), idCliente, mesa.getIdMesa());
        prestamo.getCopias().add(copia);
        copia.setDisponible(false);

        prestamos.add(prestamo);
        mesa.getPrestamos().add(prestamo);
        administrador.getHistorialPrestamos().add(prestamo);

        // Advertencia si el juego es difícil y no hay mesero capacitado
        String advertencia = "";
        if (juego.isEsDificil()) {
            boolean hayMeseroCapacitado = false;
            for (Empleado e : empleados) {
                if (e.getTipo().equals("MESERO") && e.isEnTurno()
                        && e.getJuegosAprendidos().contains(idJuego)) {
                    hayMeseroCapacitado = true;
                    break;
                }
            }
            if (!hayMeseroCapacitado) {
                advertencia = " ADVERTENCIA: no hay mesero capacitado para este juego. Puede ser difícil de entender.";
            }
        }

        return "Préstamo registrado: " + juego.getNombre() + " (copia " + copia.getIdCopia() + ")." + advertencia;
    }

    // ================================================================
    // PEDIR PRÉSTAMO DE JUEGO (empleado)
    // Solo puede si no está en turno y no hay clientes en el café.
    // No necesita mesa.
    // ================================================================
    public String pedirPrestamoEmpleado(String idEmpleado, String idJuego) {

        Empleado empleado = buscarEmpleado(idEmpleado);
        if (empleado == null) {
            return "Error: empleado no encontrado.";
        }

        if (empleado.isEnTurno()) {
            return "Error: no puedes pedir un préstamo mientras estás en turno.";
        }

        // Verificar que no haya clientes en el café
        boolean hayClientes = false;
        for (Mesa m : mesas) {
            if (m.isOcupada()) {
                hayClientes = true;
                break;
            }
        }
        if (hayClientes) {
            return "Error: hay clientes en el café. No puedes pedir préstamos en este momento.";
        }

        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return "Error: juego no encontrado.";
        }

        CopiaJuego copia = buscarCopiaDisponible(idJuego);
        if (copia == null) {
            return "El juego '" + juego.getNombre() + "' no tiene copias disponibles.";
        }

        // Registrar el préstamo (sin mesa)
        String idPrestamo = "P" + (prestamos.size() + 1);
        Prestamo prestamo = new Prestamo(idPrestamo, obtenerFechaActual(), idEmpleado, null);
        prestamo.getCopias().add(copia);
        copia.setDisponible(false);

        prestamos.add(prestamo);
        empleado.getPrestamos().add(prestamo);
        administrador.getHistorialPrestamos().add(prestamo);

        return "Préstamo registrado: " + juego.getNombre() + " para empleado " + empleado.getNombre() + ".";
    }

    // ================================================================
    // DEVOLVER JUEGO (empleado)
    // ================================================================
    public String devolverPrestamoEmpleado(String idEmpleado, String idPrestamo) {

        Empleado empleado = buscarEmpleado(idEmpleado);
        if (empleado == null) {
            return "Error: empleado no encontrado.";
        }

        Prestamo prestamo = null;
        for (Prestamo p : empleado.getPrestamos()) {
            if (p.getIdPrestamo().equals(idPrestamo) && p.isActivo()) {
                prestamo = p;
                break;
            }
        }

        if (prestamo == null) {
            return "Error: préstamo no encontrado o ya fue devuelto.";
        }

        for (CopiaJuego copia : prestamo.getCopias()) {
            copia.setDisponible(true);
        }
        prestamo.setActivo(false);
        prestamo.setFechaDevolucion(obtenerFechaActual());

        return "Juego devuelto correctamente.";
    }

    // ================================================================
    // PEDIR ALIMENTO
    // Verifica restricciones: alcohólico con menores, bebida caliente
    // con juego de Acción. Informa alérgenos en pastelería.
    // ================================================================
    public String pedirAlimento(String idUsuario, String idAlimento, String idMesa) {

        Alimento alimento = buscarAlimento(idAlimento);
        if (alimento == null) {
            return "Error: alimento no encontrado en el menú.";
        }

        Mesa mesa = buscarMesa(idMesa);

        String advertenciaAlergenos = "";

        if (alimento.getTipo().equals("BEBIDA")) {

            // Bebida alcohólica no puede ir a mesa con menores
            if (mesa != null && alimento.isEsAlcoholica()
                    && (mesa.getNumeroNinos() > 0 || mesa.getNumeroJovenes() > 0)) {
                return "Error: no se puede servir una bebida alcohólica a una mesa con menores de edad.";
            }

            // Bebida caliente no puede ir a mesa con juego de Acción
            if (mesa != null && alimento.isEsCaliente() && mesaTieneJuegoAccion(idMesa)) {
                return "Error: no se puede servir una bebida caliente a una mesa con un juego de Acción.";
            }

        } else if (alimento.getTipo().equals("PASTELERIA")) {
            if (!alimento.getAlergenos().isEmpty()) {
                advertenciaAlergenos = " ADVERTENCIA: este producto contiene alérgenos: "
                        + alimento.getAlergenos().toString();
            }
        }

        return "Alimento '" + alimento.getNombre() + "' pedido correctamente." + advertenciaAlergenos;
    }

    // ================================================================
    // COMPRAR JUEGO (cliente o empleado)
    // Aplica descuento si corresponde. Registra la venta y los puntos.
    // ================================================================
    public String comprarJuego(String idUsuario, String idJuego, boolean usarCodigoEmpleado) {

        InventarioVenta iv = buscarInventarioVenta(idJuego);
        if (iv == null || iv.getCantidadDisponible() == 0) {
            return "Error: el juego no está disponible para la venta.";
        }

        JuegoDeMesa juego = buscarJuego(idJuego);
        double precio = iv.getPrecio();
        double descuento = 0;

        // Verificar si es empleado para aplicar descuento
        Empleado empleado = buscarEmpleado(idUsuario);
        if (empleado != null) {
            descuento = 0.20; // 20% para el empleado
        } else if (usarCodigoEmpleado) {
            descuento = 0.10; // 10% si usó código de un empleado
        }

        double precioFinal = precio * (1 - descuento);
        double iva = precioFinal * 0.19;
        double total = precioFinal + iva;
        double puntos = total * 0.01;

        // Registrar la venta
        String idVenta = "V" + (ventas.size() + 1);
        Venta venta = new Venta(idVenta, obtenerFechaActual(),
                precioFinal, iva, 0, total, puntos, "TIENDA", idUsuario, null);

        String idRegistro = "R" + (ventas.size() + 1);
        RegistroCompras registro = new RegistroCompras(idRegistro, idVenta, idJuego, 1);
        venta.getRegistros().add(registro);

        ventas.add(venta);
        iv.setCantidadDisponible(iv.getCantidadDisponible() - 1);

        // Agregar puntos al cliente si corresponde
        Cliente cliente = buscarCliente(idUsuario);
        if (cliente != null) {
            cliente.setPuntosFidelidad(cliente.getPuntosFidelidad() + puntos);
            cliente.getVentas().add(venta);
        } else if (empleado != null) {
            empleado.getVentas().add(venta);
        }

        return "Compra exitosa: " + juego.getNombre()
                + ". Total: $" + String.format("%.0f", total)
                + " (IVA incluido). Puntos ganados: " + String.format("%.0f", puntos) + ".";
    }

    // ================================================================
    // AGREGAR JUEGO FAVORITO
    // ================================================================
    public String agregarFavorito(String idUsuario, String idJuego) {

        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return "Error: juego no encontrado.";
        }

        JuegoFavorito favorito = new JuegoFavorito(idUsuario, idJuego);

        Cliente cliente = buscarCliente(idUsuario);
        if (cliente != null) {
            cliente.getJuegosFavoritos().add(favorito);
            return juego.getNombre() + " agregado a favoritos de " + cliente.getNombre() + ".";
        }

        Empleado empleado = buscarEmpleado(idUsuario);
        if (empleado != null) {
            empleado.getJuegosFavoritos().add(favorito);
            return juego.getNombre() + " agregado a favoritos de " + empleado.getNombre() + ".";
        }

        return "Error: usuario no encontrado.";
    }

    // ================================================================
    // SOLICITAR CAMBIO DE TURNO (empleado)
    // Verifica que el cambio no deje al café sin personal mínimo.
    // ================================================================
    public String solicitarCambioTurno(String idEmpleado, String idTurno) {

        Empleado empleado = buscarEmpleado(idEmpleado);
        if (empleado == null) {
            return "Error: empleado no encontrado.";
        }

        // Buscar el turno dentro del empleado
        Turno turno = null;
        for (Turno t : empleado.getTurnos()) {
            if (t.getIdTurno().equals(idTurno)) {
                turno = t;
                break;
            }
        }
        if (turno == null) {
            return "Error: turno no encontrado para este empleado.";
        }

        // Verificar que quitarlo no rompa el mínimo de personal
        if (!cumplePersonalMinimo(turno.getDiaSemana(), idEmpleado)) {
            return "Error: no puedes solicitar este cambio. El café quedaría sin el personal mínimo ("
                    + "1 cocinero y 2 meseros) ese día.";
        }

        String idRegistro = "RT" + (administrador.getRegistroTurnos().size() + 1);
        RegistroTurnos registro = new RegistroTurnos(idRegistro, idEmpleado, idTurno, "CAMBIO", null);
        administrador.getRegistroTurnos().add(registro);
        turno.getRegistros().add(registro);

        return "Solicitud de cambio de turno registrada. Pendiente de aprobación del administrador.";
    }

    // ================================================================
    // SOLICITAR INTERCAMBIO DE TURNO (empleado)
    // ================================================================
    public String solicitarIntercambioTurno(String idEmpleado, String idTurno, String idEmpleadoDestino) {

        Empleado empleado = buscarEmpleado(idEmpleado);
        Empleado destino = buscarEmpleado(idEmpleadoDestino);

        if (empleado == null || destino == null) {
            return "Error: uno de los empleados no fue encontrado.";
        }

        // No pueden intercambiar cocinero con mesero
        if (!empleado.getClass().equals(destino.getClass())) {
            return "Error: un cocinero y un mesero no pueden intercambiar turnos.";
        }

        Turno turno = null;
        for (Turno t : empleado.getTurnos()) {
            if (t.getIdTurno().equals(idTurno)) {
                turno = t;
                break;
            }
        }
        if (turno == null) {
            return "Error: turno no encontrado para este empleado.";
        }

        String idRegistro = "RT" + (administrador.getRegistroTurnos().size() + 1);
        RegistroTurnos registro = new RegistroTurnos(idRegistro, idEmpleado, idTurno, "INTERCAMBIO", idEmpleadoDestino);
        administrador.getRegistroTurnos().add(registro);
        turno.getRegistros().add(registro);

        return "Solicitud de intercambio registrada con " + destino.getNombre() + ". Pendiente de aprobación.";
    }

    // ================================================================
    // APROBAR O RECHAZAR SOLICITUD DE TURNO (admin)
    // ================================================================
    public String resolverSolicitudTurno(String idRegistro, boolean aprobar) {

        RegistroTurnos registro = null;
        for (RegistroTurnos rt : administrador.getRegistroTurnos()) {
            if (rt.getIdRegistro().equals(idRegistro)) {
                registro = rt;
                break;
            }
        }
        if (registro == null) {
            return "Error: solicitud no encontrada.";
        }

        if (!registro.getEstado().equals("PENDIENTE")) {
            return "Error: esta solicitud ya fue procesada.";
        }

        if (!aprobar) {
            registro.setEstado("RECHAZADA");
            return "Solicitud rechazada.";
        }

        // Aprobar: aplicar el cambio
        if (registro.getTipo().equals("CAMBIO")) {
            // Buscar el turno y quitarlo
            for (Empleado e : empleados) {
                for (Turno t : e.getTurnos()) {
                    if (t.getIdTurno().equals(registro.getIdTurno())) {
                        e.getTurnos().remove(t);
                        break;
                    }
                }
            }
        } else if (registro.getTipo().equals("INTERCAMBIO")) {
            // Intercambiar los empleados de los turnos
            Empleado solicitante = buscarEmpleado(registro.getIdEmpleadoSolicitante());
            Empleado destino = buscarEmpleado(registro.getIdEmpleadoDestino());
            Turno turnoSolicitante = null;

            for (Turno t : solicitante.getTurnos()) {
                if (t.getIdTurno().equals(registro.getIdTurno())) {
                    turnoSolicitante = t;
                    break;
                }
            }

            if (turnoSolicitante != null && destino != null) {
                solicitante.getTurnos().remove(turnoSolicitante);
                destino.getTurnos().add(turnoSolicitante);
                turnoSolicitante.setIdEmpleado(destino.getIdUsuario());
            }
        }

        registro.setEstado("APROBADA");
        return "Solicitud aprobada y cambio aplicado.";
    }

    // ================================================================
    // SUGERIR PLATILLO (empleado)
    // ================================================================
    public String sugerirPlatillo(String idEmpleado, String idSugerencia,
                                   String nombrePropuesto, String categoria) {

        Empleado empleado = buscarEmpleado(idEmpleado);
        if (empleado == null) {
            return "Error: empleado no encontrado.";
        }

        Sugerencia sugerencia = new Sugerencia(idSugerencia, nombrePropuesto, categoria, idEmpleado);
        empleado.getSugerencias().add(sugerencia);
        administrador.getSugerencias().add(sugerencia);

        return "Sugerencia '" + nombrePropuesto + "' enviada al administrador.";
    }

    // ================================================================
    // APROBAR O RECHAZAR SUGERENCIA (admin)
    // ================================================================
    public String resolverSugerencia(String idSugerencia, boolean aprobar) {

        for (Sugerencia s : administrador.getSugerencias()) {
            if (s.getIdSugerencia().equals(idSugerencia)) {
                if (!s.getEstado().equals("PENDIENTE")) {
                    return "Error: esta sugerencia ya fue procesada.";
                }
                if (aprobar) {
                    s.setEstado("APROBADA");
                    return "Sugerencia aprobada.";
                } else {
                    s.setEstado("RECHAZADA");
                    return "Sugerencia rechazada.";
                }
            }
        }
        return "Error: sugerencia no encontrada.";
    }

    // ================================================================
    // MARCAR COPIA COMO DESAPARECIDA (admin)
    // Se usa cuando un juego no fue devuelto después de varios días.
    // ================================================================
    public String marcarCopiaDesaparecida(String idJuego, String idCopia) {

        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return "Error: juego no encontrado.";
        }

        for (CopiaJuego copia : juego.getCopias()) {
            if (copia.getIdCopia().equals(idCopia)) {
                copia.setEstado("DESAPARECIDO");
                copia.setDisponible(false);
                return "Copia " + idCopia + " del juego '" + juego.getNombre()
                        + "' marcada como DESAPARECIDA.";
            }
        }
        return "Error: copia no encontrada.";
    }

    // ================================================================
    // ACTUALIZAR ESTADO DE UNA COPIA (admin)
    // ================================================================
    public String actualizarEstadoCopia(String idJuego, String idCopia, String nuevoEstado) {

        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return "Error: juego no encontrado.";
        }

        for (CopiaJuego copia : juego.getCopias()) {
            if (copia.getIdCopia().equals(idCopia)) {
                String estadoAnterior = copia.getEstado();
                copia.setEstado(nuevoEstado);
                return "Estado de la copia " + idCopia + " actualizado: "
                        + estadoAnterior + " → " + nuevoEstado + ".";
            }
        }
        return "Error: copia no encontrada.";
    }


    // ================================================================
    // REPARAR JUEGO (admin)
    // Reemplaza una copia dañada por una del inventario de venta.
    // ================================================================
    public String repararJuego(String idJuego, String idCopiaRota, String idNuevaCopia) {

        JuegoDeMesa juego = buscarJuego(idJuego);
        if (juego == null) {
            return "Error: juego no encontrado.";
        }

        InventarioVenta iv = buscarInventarioVenta(idJuego);
        if (iv == null || iv.getCantidadDisponible() == 0) {
            return "Error: no hay copias en venta disponibles para reemplazar.";
        }

        // Marcar la copia vieja como retirada
        for (CopiaJuego copia : juego.getCopias()) {
            if (copia.getIdCopia().equals(idCopiaRota)) {
                copia.setEstado("RETIRADO");
                copia.setDisponible(false);
                break;
            }
        }

        // Agregar copia nueva desde inventario de venta
        CopiaJuego nuevaCopia = new CopiaJuego(idNuevaCopia, idJuego, "NUEVO", true);
        juego.getCopias().add(nuevaCopia);
        inventarioPrestamo.getCopias().add(nuevaCopia);
        iv.setCantidadDisponible(iv.getCantidadDisponible() - 1);

        return "Juego '" + juego.getNombre() + "' reparado. Copia " + idCopiaRota
                + " retirada, nueva copia " + idNuevaCopia + " disponible.";
    }

    // ================================================================
    // MÉTODOS AUXILIARES INTERNOS
    // ================================================================

    // Verifica si una mesa tiene una bebida caliente pedida
    private boolean mesaTieneBebidaCaliente(String idMesa) {
        for (Venta v : ventas) {
            if (idMesa.equals(v.getIdMesa())) {
                for (RegistroCompras rc : v.getRegistros()) {
                    Alimento a = buscarAlimento(rc.getIdProducto());
                    if (a != null && a.getTipo().equals("BEBIDA") && a.isEsCaliente()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Verifica si una mesa tiene un juego de Acción prestado
    private boolean mesaTieneJuegoAccion(String idMesa) {
        for (Prestamo p : prestamos) {
            if (p.isActivo() && idMesa.equals(p.getIdMesa())) {
                for (CopiaJuego copia : p.getCopias()) {
                    JuegoDeMesa juego = buscarJuego(copia.getIdJuego());
                    if (juego != null && juego.getCategoria().equals("ACCION")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Verifica que al quitar un empleado de un día siga habiendo
    // al menos 1 cocinero y 2 meseros ese día
    private boolean cumplePersonalMinimo(String diaSemana, String idEmpleadoExcluir) {
        int meseros = 0;
        int cocineros = 0;
        for (Empleado e : empleados) {
            if (e.getIdUsuario().equals(idEmpleadoExcluir)) {
                continue;
            }
            for (Turno t : e.getTurnos()) {
                if (t.getDiaSemana().equals(diaSemana)) {
                    if (e.getTipo().equals("MESERO")) meseros++;
                    if (e.getTipo().equals("COCINERO")) cocineros++;
                }
            }
        }
        return meseros >= 2 && cocineros >= 1;
    }

    // Devuelve la fecha actual como String simple
    private String obtenerFechaActual() {
        return new java.util.Date().toString();
    }

    // ================================================================
    // GETTERS del café
    // ================================================================

    public Administrador getAdministrador() { return administrador; }
    public ArrayList<Cliente> getClientes() { return clientes; }
    public ArrayList<Empleado> getEmpleados() { return empleados; }
    public ArrayList<Mesa> getMesas() { return mesas; }
    public ArrayList<JuegoDeMesa> getJuegos() { return juegos; }
    public ArrayList<Prestamo> getPrestamos() { return prestamos; }
    public ArrayList<Venta> getVentas() { return ventas; }
    public ArrayList<Alimento> getMenu() { return menu; }
    public Inventario getInventarioPrestamo() { return inventarioPrestamo; }
    public ArrayList<InventarioVenta> getInventarioVenta() { return inventarioVenta; }
}
