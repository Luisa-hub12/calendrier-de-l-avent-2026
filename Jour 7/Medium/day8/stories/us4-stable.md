# US 4 — Reconnaître une stabilité active (`STABLE`)

**En résumé :** Le lutin responsable de l'atelier veut distinguer une zone froide endormie (`DORMANT`) d'une zone chaude, mais maîtrisée (`STABLE`).
*Condition donnée :* 3 températures élevées et identiques → **STABLE**.

## Règles
1. Les 3 températures sont exactement les mêmes.
2. La température est **élevée** (au-dessus du seuil de `DORMANT`).

## Exemples
- `6 → 6 → 6` ⇒ **STABLE** *(rien ne bouge, et il fait chaud)*
- `-12 → -12 → -12` ⇒ **DORMANT** *(contre-exemple : rien ne bouge, mais il fait froid)*

## Questions ouvertes
- À partir de quelle valeur une température est-elle « élevée » (au-dessus de `0` ? `5` ? autre) ?
- L'énoncé dit que « la température brute importe peu », pourtant c'est la seule différence entre `DORMANT` (`-12`) et `STABLE` (`6`). Faut-il bien regarder le niveau de température quand rien ne bouge ?
