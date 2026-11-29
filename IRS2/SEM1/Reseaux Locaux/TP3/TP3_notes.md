# TP3 — Spanning Tree

Ces notes accompagnent [solutions_TP3.pdf](solutions_TP3.pdf) et [solutions_TP3.tex](solutions_TP3.tex).

## Valeurs à relever dans Packet Tracer

La racine STP, les ports désignés et le port bloqué dépendent des MAC des commutateurs et du câblage exact. L'énoncé précise lui-même que les résultats peuvent varier. Avant de répondre aux questions 7 à 15, exécutez `show spanning-tree vlan 1` sur Comm1, Comm2 et Comm3 et consignez :

- la priorité et le Bridge ID de chaque commutateur ;
- le nom de la racine ;
- le rôle et l'état de chaque port ;
- les rôles/états après chaque coupure, réactivation ou changement de coût.

La priorité par défaut est généralement 32768; l'affichage du Bridge ID VLAN 1 inclut l'extension d'ID et montre donc généralement 32769. À priorité égale, l'adresse MAC la plus basse gagne l'élection. Aucun port actif de la racine ne se trouve en état de blocage.

## Vérifications pratiques

- Confirmez les ports réellement reliés avant de désactiver les interfaces inutilisées ou de choisir les trunks.
- `debug spanning-tree events` affiche les événements STP; utilisez `undebug all` pour arrêter le débogage.
- Après un changement de topologie, laissez STP converger puis relancez `show spanning-tree vlan 1`.
- Le coût par défaut dépend de la vitesse du lien. Après l'étape 15, `no spanning-tree cost 18` rétablit ce coût par défaut.

## Plan d'adressage

Comm1/Comm2/Comm3 : `172.17.10.11`, `.12`, `.13`; PC1/PC2/PC3/PC4 : `172.17.10.21`, `.22`, `.23`, `.27`, tous en `/24`. Les PC utilisent `172.17.10.1` comme passerelle selon la fiche, mais la passerelle n'est pas nécessaire pour les communications entre ces hôtes du même sous-réseau.
