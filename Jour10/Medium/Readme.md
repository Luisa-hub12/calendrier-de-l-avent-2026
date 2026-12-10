# Commandes :


```
wc danger.log  
```
** résultat : **
```                              
     499    1499   19735 danger.log
``` 

** commande : **
```
grep "DANGER" surveillance.log
```

** résultat : **

[Consulter le log](danger.log)

** commande : **
```
grep "DANGER" surveillance.log | cut -d' ' -f2 | sort | uniq
```

** résultat : **

[Consulter le log](dangercutsort.txt)

** commande : **

```
grep "DANGER" surveillance.log | cut -d' ' -f2 | sort | uniq -c | sort -nr
```

** résultat : **

[Consulter le log](dangercutsortuniqsort.txt)



** commande : **
```
grep "DANGER" surveillance.log | sort | head -n 1
```

** résultat : **
```
2026-12-10T05:30:21Z HAWKINS-LAB DANGER
```

** commande : **
```
grep "DANGER" surveillance.log | sort | tail -n 1
```
** résultat : **
```
2026-12-10T08:58:53Z SENSOR-HUB DANGER
```
** commande : **
```
grep "DANGER" surveillance.log | sort
```
** résultat : **

[Consulter le log](Dangersort.log)

** commande : **

```
grep -E "ACTIF|DANGER" surveillance.log
```
** résultat : **

[Consulter le log](ACTIFDANGER.log)

