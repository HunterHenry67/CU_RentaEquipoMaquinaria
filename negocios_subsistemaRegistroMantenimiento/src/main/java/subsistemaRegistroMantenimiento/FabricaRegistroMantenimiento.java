package subsistemaRegistroMantenimiento;

public final class FabricaRegistroMantenimiento {
    private FabricaRegistroMantenimiento() {}

    public static ISubsistemaRegistroMantenimiento crearSubsistema() {
        return new SubsistemaRegistroMantenimiento();
    }
}
