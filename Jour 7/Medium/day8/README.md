# Jour 8 — Comprendre les règles des capteurs (Example Mapping)

## Le but de l'exercice
Les capteurs mesurent **3 températures à la suite** (par exemple `-12`, puis `-8`, puis `-4`).
On ne doit **pas encore coder** : on cherche à comprendre **comment** passer d'une suite de 3 températures à un état (`DORMANT`, `RÉVEIL`, `OUVERTURE`, `STABLE` ou `DANGER`), et à repérer **tout ce qui est encore flou**.

---

## Comment lire l'Example Mapping ?
Pour chaque besoin (User Story), on range les informations en 4 couleurs :
-  **La Story** : ce que veut le lutin.
- **Les Règles** : comment ça marche (les conditions).
-  **Les Exemples** : des cas concrets avec des vrais chiffres pour vérifier qu'on a bien compris.
- **Les Questions** : ce qu'on ne sait pas encore (les seuils manquants, les cas bizarres, les contradictions).

---

## Résumé rapide des 5 états

| État | Ce qui se passe | Exemple observé |
| :--- | :--- | :--- |
| **DORMANT** | Température bloquée dans le froid, rien ne bouge | `-12 → -12 → -12` |
| **STABLE** | Température bloquée dans le chaud, rien ne bouge | `6 → 6 → 6` |
| **RÉVEIL** | Ça monte doucement | `-12 → -8 → -4` (`+8` au total) |
| **OUVERTURE** | Ça monte fort et de plus en plus vite | `-4 → 0 → 6` (`+10` au total) |
| **DANGER** | Chute brutale ou retournement de situation | `6 → 0 → -6` (`-12` au total) |

---

## Dossiers
- [donnees/observations.md](donnees/observations.md) — Les relevés bruts des capteurs expliqués simplement.
- `stories/` — Le détail de chaque User Story :
  - [US 1 — DORMANT](stories/us1-dormant.md)
  - [US 2 — RÉVEIL](stories/us2-reveil.md)
  - [US 3 — OUVERTURE](stories/us3-ouverture.md)
  - [US 4 — STABLE](stories/us4-stable.md)
  - [US 5 — DANGER](stories/us5-danger.md)
- [synthese/questions-a-poser.md](synthese/questions-a-poser.md) — Les 4 grandes questions à trancher avant de coder demain.
