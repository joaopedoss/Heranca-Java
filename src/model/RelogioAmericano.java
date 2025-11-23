package model;

public class RelogioAmericano extends Relogio {

    @Override
    public void setHora(int hora) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("Hora inválida");
        }

        this.hora = (hora == 0 || hora == 12) ? 12 : hora % 12;
    }

    @Override
    public void atualizarHorario(Relogio outroRelogio) {
        setHora(outroRelogio.getHora());
        this.minuto = outroRelogio.getMinuto();
        this.segundo = outroRelogio.getSegundo();
    }
}
