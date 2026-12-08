# US 3 — Identifier une ouverture imminente (`OUVERTURE`)

**En résumé :** Un lutin veut savoir quand la température va monter fortement pour pouvoir se préparer à une ouverture imminente.
*Condition donnée :* 3 températures qui montent fortement et dépassent un seuil critique → **OUVERTURE**.

## Règles
1. Chaque mesure est **plus grande** que la précédente (hausse continue).
2. L'écart total entre le début et la fin dépasse un **seuil critique**.

## Exemples
- `-4 → 0 → 6` ⇒ **OUVERTURE** *(monte de `+4` puis `+6`, soit `+10` au total)*
- `-12 → -8 → -4` ⇒ **RÉVEIL** *(contre-exemple : `+8` au total, pas assez fort pour une ouverture)*

## Questions ouvertes
- Quelle est la valeur exacte du **seuil critique** (entre `8` et `10`) ?
- Est-ce que l'accélération compte (`+4` puis `+6`), ou uniquement l'écart total (`+10`) ?
- Si la température fait un grand bond puis stagne (ex. `-10 → 5 → 5`), est-ce une `OUVERTURE` ou pas (puisque la hausse n'est pas continue) ?
