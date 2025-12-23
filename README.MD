# Adapter Pattern Example

Ce projet illustre l'utilisation du \*\*pattern Adapter\*\* en Java pour connecter des périphériques avec des interfaces différentes (VGA et HDMI).

## Structure du projet

- \*\*Langage\*\* : Java  
- \*\*Build\*\* : Maven  
- \*\*Principaux packages\*\* :  
    - `net.soufiane.computer` : Définit les interfaces et périphériques (Ecran, TV, VideoProjecteur, etc.)  
    - `net.soufiane.computer.adapter` : Contient les adaptateurs entre HDMI et VGA

## Pattern Adapter

Le \*\*pattern Adapter\*\* permet de faire communiquer des classes avec des interfaces incompatibles. Ici, il permet à une unité centrale (`UniteCentrale`) d'utiliser des périphériques HDMI via une interface VGA.

Deux types d'adaptateurs sont implémentés :
- \*\*Par composition\*\* (`HdmiVgaAdapter`) : L'adaptateur contient une référence vers un périphérique HDMI.
- \*\*Par héritage\*\* (`HdmiVgaAdapterHeritage`) : L'adaptateur hérite d'un périphérique HDMI et implémente l'interface VGA.

## Exemple d'utilisation

```java
UniteCentrale uniteCentrale = new UniteCentrale();
uniteCentrale.setVga(new Ecran());
uniteCentrale.print("Hello !");

// Utilisation d'un adaptateur HDMI -> VGA
HdmiVgaAdapter hdmiVgaAdapter = new HdmiVgaAdapter();
hdmiVgaAdapter.setHdmi(new TV());
uniteCentrale.setVga(hdmiVgaAdapter);
uniteCentrale.print("Salut !");
```

## Diagramme Adapter

<img src="captures/Capture_diagram_adapter.png" alt="Diagramme Adapter"  width="700"/>