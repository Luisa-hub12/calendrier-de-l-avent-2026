# US 1 — Comprendre l'état `DORMANT`

**En résumé :** Un lutin analyste veut savoir quand une zone est endormie (pas de danger immédiat).
*Condition donnée :* 3 températures identiques, sans aucune variation → **DORMANT**.

## Règles
1. Les 3 températures sont exactement les mêmes.
2. La température est **basse / froide** (sinon, c'est l'état `STABLE` de l'US 4).

## Exemples
- `-12 → -12 → -12` ⇒ **DORMANT** *(rien ne bouge, et il fait froid)*
- `6 → 6 → 6` ⇒ **STABLE** *(contre-exemple : rien ne bouge, mais il fait chaud, donc ce n'est pas `DORMANT`)*

## Questions ouvertes
- À partir de quelle température considère-t-on qu'il fait « froid » (`DORMANT`) ou « chaud » (`STABLE`) ? Par exemple, `0` ou `2` ?
- Que donne `0 → 0 → 0` : **DORMANT** ou **STABLE** ?
