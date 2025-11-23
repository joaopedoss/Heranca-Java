package model;

public class RelogioBrasileiro extends Relogio {

    @Override
    public void atualizarHorario(Relogio outroRelogio) {
        this.hora = outroRelogio.getHora();
        this.minuto = outroRelogio.getMinuto();
        this.segundo = outroRelogio.getSegundo();
    }
}
