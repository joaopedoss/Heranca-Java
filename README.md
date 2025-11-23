# Sistema de Relógios com Herança e Polimorfismo (Java)

Este projeto demonstra os conceitos fundamentais de **herança**, **polimorfismo**, **sobrescrita de métodos**, **classe abstrata**, e diferentes lógicas de funcionamento com base no tipo de relógio.

A aplicação contém uma hierarquia de classes capaz de representar relógios brasileiros (formato 24h) e americanos (formato 12h), além de um método abstrato para atualização de horário entre diferentes relógios.

---

## Conteúdos Demonstrados
- Classe abstrata  
- Herança  
- Polimorfismo  
- Sobrescrita de métodos (`@Override`)  
- Regras específicas de funcionamento por tipo de relógio  
- Validações de horário  
- Conversão entre relógios diferentes  

---

## Estrutura de Classes

Relogio (abstract)
├── RelogioBrasileiro
└── RelogioAmericano
---

## Superclasse: `Relogio`

Possui:
- `hora`
- `minuto`
- `segundo`
- Método `getHorario()` → retorna no formato `HH:MM:SS`
- Validações de 0 a 23 (hora) e 0 a 59 (minutos/segundos)
- Método abstrato `atualizarHorario(Relogio outroRelogio)` que deve ser implementado pelas subclasses

---

## Relógio Brasileiro (24h)

- Usa o horário normal de **0 a 23**
- A implementação do método `atualizarHorario` simplesmente copia o horário de outro relógio

---

## Relógio Americano (12h)

- Converte automático para formato de **12 horas**
- Exemplos:
  - 13 → 1  
  - 14 → 2  
  - 0 → 12  
  - 12 → 12  
- O método `atualizarHorario` converte a hora recebida para o formato americano

---

## Exemplo de Uso

```java
public class Main {
    public static void main(String[] args) {

        RelogioBrasileiro br = new RelogioBrasileiro();
        br.setHora(18);
        br.setMinuto(45);
        br.setSegundo(12);

        System.out.println("Brasileiro: " + br.getHorario());

        RelogioAmericano us = new RelogioAmericano();
        us.atualizarHorario(br);

        System.out.println("Americano: " + us.getHorario());
    }
}
