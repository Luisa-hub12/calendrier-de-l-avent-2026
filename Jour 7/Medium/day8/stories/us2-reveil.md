# US 2 — Détecter un réveil progressif (`RÉVEIL`)

**En résumé :** Un lutin veut savoir quand la température va monter doucement pour pouvoir se préparer.
*Condition donnée :* 3 températures qui montent à chaque mesure, avec une hausse modérée → **RÉVEIL**.

## Règles
1. Chaque mesure est **plus grande** que la précédente (ça monte tout le temps).
2. La hausse reste **modérée** (il faut pas que la hausse soit plus importante que `OUVERTURE`).

## Exemples
- `-12 → -8 → -4` ⇒ **RÉVEIL** *(monte de `+4` puis `+4`, soit `+8` au total)*
- `-4 → 0 → 6` ⇒ **OUVERTURE** *(contre-exemple : monte de `+10` au total, c'est trop fort pour être un simple réveil)*

## Questions ouvertes
- Où se situe exactement la limite entre « hausse modérée » (`+8`) et « forte hausse » (`+10`) ? Que donne un écart de `+9` ?
- Comment mesure-t-on la hausse : avec l'écart total entre la 1re et la 3e mesure, ou avec chaque saut entre deux mesures ?
- Que se passe-t-il si ça stagne puis ça monte (ex. `-12 → -12 → -4`) ?
