# 06-Espera_wait preguntes teòriques

## 1

Un assistent que ja té reserva pot tornar a fer ferReserva i ocupar més d'una plaça. Quan les places arriben a 0, els fils que intenten reservar es queden a wait().
 Si tots els assistents acaben a wait(), ningú pot cridar cancelaReserv, ni fan notifyAll(). El programa queda bloquejat.

## 2

### 70%-30%

```java
if (rnd.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-1 ha fet una reserva. Places disponibles: 3
Assistent-2 ha fet una reserva. Places disponibles: 2
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-4 ha fet una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Les places s'omplen de seguida, el bloqueig arriba abans.

### 30%-70%

```java
if (rnd.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-1 ha fet una reserva. Places disponibles: 4
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-5 ha fet una reserva. Places disponibles: 3
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-8 ha fet una reserva. Places disponibles: 2
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-5 ha cancel·lat una reserva. Places disponibles: 3
Assistent-0 ha fet una reserva. Places disponibles: 2
Assistent-2 ha fet una reserva. Places disponibles: 1
Assistent-1 ha cancel·lat una reserva. Places disponibles: 2
Assistent-8 ha cancel·lat una reserva. Places disponibles: 3
Assistent-8 ha fet una reserva. Places disponibles: 2
Assistent-6 ha fet una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-2 ha cancel·lat una reserva. Places disponibles: 1
```

Quasi sempre hi ha places lliures, y hi ha molts intents de cancel·lar reserves inexistents.

## 3

Amb un enter només sabríem quantes places hi ha ocupades, però no qui les té. Qualsevol assistent podria cancel·lar una reserva que no és seva. 
