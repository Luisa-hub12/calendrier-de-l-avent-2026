# Les données observées par les capteurs

Chaque capteur donne **3 températures d'affilée**.
Voici les 5 cas observés par les lutins et ce qu'ils en ont déduit :

| Les 3 températures | Ce qu'on voit | État déduit | Détail étape par étape |
| :--- | :--- | :--- | :--- |
| `-12, -12, -12` | Ça ne bouge pas (froid) | **DORMANT** | `+0` puis `+0` (écart total : `0`) |
| `-12, -8, -4` | Ça monte doucement | **RÉVEIL** | `+4` puis `+4` (écart total : `+8`) |
| `-4, 0, 6` | Ça monte fort | **OUVERTURE** | `+4` puis `+6` (écart total : `+10`) |
| `6, 6, 6` | Ça ne bouge pas (chaud) | **STABLE** | `+0` puis `+0` (écart total : `0`) |
| `6, 0, -6` | Ça chute fort | **DANGER** | `-6` puis `-6` (écart total : `-12`) |

> **Attention :** Ces états ne sont que des suppositions des lutins.
