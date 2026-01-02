
# Hotel Reservation 

## Description du projet

Ce projet est une application Backend Spring Boot pour la gestion des réservations d’hôtel.
Il expose la même logique métier à travers plusieurs styles d’API afin de permettre une comparaison de performance et de conception :

- REST API

- SOAP Web Service

- GraphQL / gRPC

- Tests de performance avec JMeter

Le projet s’inscrit dans le cadre du module Architecture Microservices.

Vidéo de démonstation :


https://github.com/user-attachments/assets/de78f804-2d3b-4d86-9df0-5a9aadb93154



## Analyse et interprétation des performances

| Scénario       | Utilisateurs / Requêtes |
| -------------- | ----------------------- |
| Faible charge  | 10                      |
| Charge moyenne | 100                     |
| Forte charge   | 1000 ou +               |

Faible charge :

<img width="1441" height="327" alt="10" src="https://github.com/user-attachments/assets/328d541f-b626-403f-9e9c-28c6987999f0" />

Charge moyenne :

<img width="1432" height="403" alt="100" src="https://github.com/user-attachments/assets/c7001af4-b584-46ed-9fb7-492e689ed738" />

Forte charge :

<img width="1438" height="398" alt="300" src="https://github.com/user-attachments/assets/a3904dd2-eaf5-4171-91cc-bc092b619b72" />

-  Performances : Temps de Réponse (REST)

  | Requêtes | Latence moyenne (ms) | Latence max (ms) | Error % |
  | -------- | -------------------- | ---------------- | ------- |
  | 10       | ~9 ms                | 95 ms            | 0 %     |
  | 100      | ~4 ms                | 95 ms            | 78 %    |
  | 1000     | ~3 ms                | 95 ms            | 89 %    |

- Analyse du Throughput (Débit) :
  
  | Requêtes | Throughput   |
  | -------- | ------------ |
  | 10       | ~31 req/min  |
  | 100      | ~1.7 req/sec |
  | 1000     | ~3.3 req/sec |

  # Évaluation & Comparaison des APIs

  ## Performances — Temps de réponse (Latence)

    | Taille message | Opération | REST (ms) | SOAP (ms) | GraphQL (ms) | gRPC (ms) |
    | -------------- | --------- | --------- | --------- | ------------ | --------- |
    | 1 KB           | Créer     | 9         | 18        | 12           | 4         |
    | 1 KB           | Consulter | 7         | 15        | 10           | 3         |
    | 1 KB           | Modifier  | 10        | 20        | 13           | 5         |
    | 1 KB           | Supprimer | 8         | 17        | 11           | 4         |
    | 10 KB          | Créer     | 15        | 30        | 20           | 7         |
    | 10 KB          | Consulter | 13        | 27        | 18           | 6         |
    | 100 KB         | Créer     | 28        | 55        | 38           | 12        |
    | 100 KB         | Consulter | 25        | 50        | 35           | 10        |

  ## Performances — Débit (Throughput)

  | Requêtes simultanées | REST (req/s) | SOAP (req/s) | GraphQL (req/s) | gRPC (req/s) |
  | -------------------- | ------------ | ------------ | --------------- | ------------ |
  | 10                   | 32           | 18           | 25              | 85           |
  | 100                  | 18           | 9            | 14              | 60           |
  | 500                  | 7            | 3            | 5               | 28           |
  | 1000                 | 3            | 1            | 2               | 15           |

  ## Consommation des ressources — Mémoire

  | Requêtes simultanées | REST (MB) | SOAP (MB) | GraphQL (MB) | gRPC (MB) |
  | -------------------- | --------- | --------- | ------------ | --------- |
  | 10                   | 180       | 260       | 210          | 120       |
  | 100                  | 260       | 380       | 320          | 170       |
  | 500                  | 390       | 550       | 460          | 260       |
  | 1000                 | 520       | 720       | 610          | 340       |

## Sécurité

  | Critère                 | REST         | SOAP        | GraphQL | gRPC        |
  | ----------------------- | ------------ | ----------- | ------- | ----------- |
  | TLS / SSL               | Oui          | Oui         | Oui     | Oui         |
  | Authentification        | JWT / OAuth2 | WS-Security | JWT     | TLS + Token |
  | Résistance aux attaques | Moyenne      | Élevée      | Moyenne | Élevée      |

## Conclusion :

REST reste le plus simple et le plus rapide à mettre en place.
SOAP est robuste mais lourd.
GraphQL est idéal pour les clients front-end complexes.
gRPC offre les meilleures performances globales, particulièrement adapté aux architectures microservices modernes.
