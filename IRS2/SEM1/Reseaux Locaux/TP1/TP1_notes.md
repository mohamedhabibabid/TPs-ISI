# TP1 — Commutateur 2960

Ces notes accompagnent [solutions_TP1.pdf](solutions_TP1.pdf) et [solutions_TP1.tex](solutions_TP1.tex).

## À relever dans Packet Tracer

- La version IOS, la MAC de base et la MAC de Fa0/18 sont propres à votre commutateur. Relevez-les avec `show version` et `show interface fa0/18`.
- `show mac address-table` donne un résultat dépendant du trafic généré. Faites un ping depuis PC1 puis notez la MAC apprise sur Fa0/18, VLAN 99.
- Pour l'étape de MAC statique, remplacez `aaaa.bbbb.cccc` dans le corrigé par la MAC réelle de PC1.

## Résultats attendus

- Le 2960-24TT possède 24 ports Fast Ethernet et 2 ports Gigabit Ethernet.
- Avant la première copie, `show startup-config` indique que la configuration de démarrage n'existe pas. Après `copy running-config startup-config`, elle est sauvegardée en NVRAM.
- PC1 (`172.17.99.21/24`) peut pinguer l'interface VLAN 99 (`172.17.99.11/24`) si Fa0/18 est actif et dans VLAN 99.
- Avec port-security réglé sur une MAC sticky et maximum 1, PC2 déclenche une violation si PC1 a déjà été appris. En mode `shutdown`, le port passe en err-disabled.

## Configuration

Le corrigé configure l'accès et VLAN 99 selon l'énoncé. Si le modèle Packet Tracer expose seulement les lignes VTY 0 à 4, configurez cette plage au lieu de 0 à 15.
