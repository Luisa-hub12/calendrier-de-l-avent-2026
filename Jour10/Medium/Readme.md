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