# US 5 — Alerter en cas de danger (`DANGER`)

**En résumé :** Un lutin veut être alerté si la température change brutalement (de chaud à froid) pour lancer l'urgence.
*Condition donnée :* Une montée suivie d'une chute brutale (inversion de tendance) → **DANGER**.

## Règles
- **Selon le texte de la story :** Ça monte d'abord, puis ça chute brutalement.
- **Selon l'exemple observé :** Ça chute très fort d'un bout à l'autre (`-12` au total), en passant du positif au négatif.

## Exemples
- `6 → 0 → -6` ⇒ **DANGER** *(l'exemple des capteurs : baisse de `-6` puis `-6`)*
- `0 → 6 → -6` ⇒ **DANGER** *(un exemple qui colle au texte : ça monte de `+6` puis ça chute de `-12`)*

## Questions ouvertes
- **Contradiction à éclaircir :** `6 → 0 → -6` descend tout le temps, alors que la story parle d'une *montée suivie d'une chute*. Qu'est-ce qui déclenche vraiment `DANGER` :
  - Une montée puis une baisse ?
  - Une grosse baisse tout court (même linéaire) ?
  - Le fait de passer de positif à négatif ?
- Que fait-on si ça baisse **doucement** (ex. `6 → 4 → 2`) ? Il n'y a aucun état prévu pour ça !
- Que fait-on si ça baisse puis ça remonte (ex. `4 → -4 → 4`) ?
