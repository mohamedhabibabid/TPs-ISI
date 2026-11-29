# TP2 — Routeur 1841

Ces notes accompagnent [solutions_TP2.pdf](solutions_TP2.pdf) et [solutions_TP2.tex](solutions_TP2.tex).

## Câblage et adressage

- PC directement relié au routeur : câble cuivre croisé. Routeur vers commutateur et PC vers commutateur : câble cuivre droit.
- PC1 : `192.168.0.3/24`, passerelle `192.168.0.1`.
- PC2 : `192.168.1.3/24`, passerelle `192.168.1.1`.
- PC3 : `192.168.1.4/24`, passerelle `192.168.1.1`.

## Contradiction sur les mots de passe

L'énoncé demande un minimum de dix caractères, mais sa commande indique `security passwords min-length 8` et son secret `cisco123` ne compte que neuf caractères. Le corrigé met donc le minimum à 10 et utilise `Cisco12345`. Si l'évaluation exige la valeur exacte de l'énoncé, mettez plutôt le minimum à 8 et utilisez `cisco123`.

## Vérifications

- `show ip interface brief` doit afficher Fa0/0 et Fa0/1 en `up/up` après configuration, câblage et `no shutdown`.
- Tester le mot de passe privilégié avec `disable`, puis `enable`.
- Les pings PC2–PC3 restent dans le même sous-réseau. Les pings PC1–PC2 et PC1–PC3 traversent le routeur.
- Le premier ping peut échouer pendant la résolution ARP; répétez-le une fois.
