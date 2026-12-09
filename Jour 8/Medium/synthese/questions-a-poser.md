# Les 4 grandes questions à poser avant de coder

En faisant l'Example Mapping, on voit que 4 points doivent être clarifiés avec les lutins :

1. **Quel seuil sépare `DORMANT` et `STABLE` ?**
   Les deux ont 3 températures identiques (`-12, -12, -12` vs `6, 6, 6`). Est-ce que la frontière est `0` ? 
    - Que vaut `0, 0, 0` ?

2. **Quel seuil sépare `RÉVEIL` et `OUVERTURE` ?**
   On a observé `+8` pour `RÉVEIL` et `+10` pour `OUVERTURE`. Où est la limite exacte (que vaut `+9` ?) et est-ce qu'on regarde seulement l'écart total ?

3. **Que veut vraiment dire `DANGER` ?**
   La story décrit « une montée suivie d'une chute », mais l'exemple donné (`6, 0, -6`) ne fait que descendre. Est-ce une erreur dans l'exemple, ou est-ce que toute grosse chute déclenche `DANGER` ?

4. **Que faire des cas non prévus ?**
   - Une baisse douce (`8 → 6 → 4`)
   - Une température qui stagne puis bouge (`-12 → -12 → -8`)
   - Une baisse suivie d'une hausse (`4 → -2 → 4`)
