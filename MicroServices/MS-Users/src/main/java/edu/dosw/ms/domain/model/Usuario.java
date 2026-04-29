package edu.dosw.ms.domain.model;


import edu.dosw.ms.domain.exceptions.DomainException;
import edu.dosw.ms.domain.valueobjects.Email;
import edu.dosw.ms.domain.valueobjects.Identificacion;
import edu.dosw.ms.domain.valueobjects.Rol;
import edu.dosw.ms.domain.valueobjects.VehiculoInfo;
import lombok.Getter;

@Getter
public class Usuario {
    private Long id;
    private String nombreCompleto;
    private Email email;
    private String password;
    private Identificacion identificacion;
    private Rol rol;
    private String fotoPerfil;
    private boolean activo;
    private VehiculoInfo vehiculo;

    public Usuario(String nombreCompleto, Email email, String password,
                   Identificacion identificacion, Rol rol) {
        this(nombreCompleto, email, password, identificacion, rol, null);
    }

    public Usuario(String nombreCompleto, Email email, String password,
                   Identificacion identificacion, Rol rol, VehiculoInfo vehiculo) {
        validarReglasNegocio(nombreCompleto, rol, vehiculo);
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.password = password;
        this.identificacion = identificacion;
        this.rol = rol;
        this.vehiculo = vehiculo;
        this.activo = true;
    }

    public Usuario(Long id, String nombreCompleto, Email email, String password,
                   Identificacion identificacion, Rol rol, String fotoPerfil,
                   boolean activo, VehiculoInfo vehiculo) {
        validarReglasNegocio(nombreCompleto, rol, vehiculo);
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.password = password;
        this.identificacion = identificacion;
        this.rol = rol;
        this.fotoPerfil = fotoPerfil;
        this.activo = activo;
        this.vehiculo = vehiculo;
    }

    private void validarReglasNegocio(String nombreCompleto, Rol rol, VehiculoInfo vehiculo) {
        if (nombreCompleto == null || nombreCompleto.trim().length() < 3) {
            throw new DomainException("El nombre completo debe tener al menos 3 caracteres");
        }

        if (rol == Rol.CONDUCTOR && vehiculo == null) {
            throw new DomainException("Un conductor debe tener un vehículo asociado");
        }

        if (rol == Rol.PASAJERO && vehiculo != null) {
            throw new DomainException("Un pasajero no puede tener vehículo asociado");
        }
    }

    // Métodos de negocio (comportamiento)

    public void desactivar() {
        if (!this.activo) {
            throw new DomainException("El usuario ya está desactivado");
        }
        this.activo = false;
    }

    public void activar() {
        if (this.activo) {
            throw new DomainException("El usuario ya está activo");
        }
        this.activo = true;
    }

    public void actualizarFotoPerfil(String fotoUrl) {
        if (fotoUrl == null || fotoUrl.isBlank()) {
            throw new DomainException("La URL de la foto no puede estar vacía");
        }
        this.fotoPerfil = fotoUrl;
    }

    public void actualizarNombre(String nuevoNombre) {
        if (nuevoNombre == null || nuevoNombre.trim().length() < 3) {
            throw new DomainException("El nombre debe tener al menos 3 caracteres");
        }
        this.nombreCompleto = nuevoNombre;
    }

    public void cambiarPassword(String nuevaPassword) {
        if (nuevaPassword == null || nuevaPassword.length() < 6) {
            throw new DomainException("La contraseña debe tener al menos 6 caracteres");
        }
        this.password = nuevaPassword;
    }

    public void asociarVehiculo(VehiculoInfo nuevoVehiculo) {
        if (this.rol != Rol.CONDUCTOR) {
            throw new DomainException("Solo los conductores pueden tener vehículo");
        }
        if (this.vehiculo != null) {
            throw new DomainException("El conductor ya tiene un vehículo asociado");
        }
        this.vehiculo = nuevoVehiculo;
    }

    public void actualizarVehiculo(VehiculoInfo nuevoVehiculo) {
        if (this.rol != Rol.CONDUCTOR) {
            throw new DomainException("Solo los conductores pueden tener vehículo");
        }
        if (nuevoVehiculo == null) {
            throw new DomainException("El vehículo no puede ser nulo");
        }
        this.vehiculo = nuevoVehiculo;
    }

    public boolean esConductor() {
        return this.rol == Rol.CONDUCTOR;
    }

    public boolean esPasajero() {
        return this.rol == Rol.PASAJERO;
    }

    public boolean tieneVehiculo() {
        return this.vehiculo != null;
    }
}
