# Mes commandes :

- pwd  
/Users/couetteluisa/Documents/CodaB2/Cours initiaux/Calendrier-de-l-avent/Jour10/Difficile

- date && date -u  
Vérification de l'heure locale et UTC.

- crontab -e  
Ajout de la tâche planifiée tous les jours à 6h00 UTC :

```cron
CRON_TZ=UTC
0 6 * * * cd "/Users/couetteluisa/Documents/CodaB2/Cours initiaux/Calendrier-de-l-avent/Jour10/Difficile" && ./backup.sh >> backup.log 2>&1
```

- crontab -l  
Vérification que la tâche est bien enregistrée.