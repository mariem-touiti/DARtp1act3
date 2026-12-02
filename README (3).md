# TP1 – Activité 2 : Service de calculatrice


## Objectif

Étendre l'application Client/Serveur de l'Activité 1 pour ajouter un calcul côté serveur :
le client envoie un entier `x`, le serveur calcule `x * 5` et renvoie le résultat.

## Structure du projet

```
src/
 ├── serverPackage/
 │     └── Server.java
 └── clientPackage/
       └── Client.java
```

## Fonctionnement

### Côté Client
1. Le client tape un entier `x` au clavier.
2. Il envoie `x` au serveur avec `writeInt()`.
3. Il reçoit le résultat avec `readInt()` et l'affiche.
4. Il recommence tant que `x` est différent de `0`. Avec `0`, la communication s'arrête.

### Côté Serveur
1. Il attend la connexion d'un client sur le port `1234`.
2. Il reçoit l'entier `x` et calcule `x * 5`.
3. Il renvoie le résultat au client.
4. S'il reçoit `0`, il ferme proprement les flux et les sockets.

### Flux utilisés
On utilise `DataInputStream` et `DataOutputStream`. Ils envoient l'entier sur 4 octets,
ce qui permet de gérer correctement les **entiers négatifs** et les valeurs supérieures à 255.

```java
DataInputStream in = new DataInputStream(socket.getInputStream());
DataOutputStream out = new DataOutputStream(socket.getOutputStream());
```

## Exécution

1. Lancer d'abord `Server`.
2. Lancer ensuite `Client`.

### Démarrage du serveur


Le serveur attend la connexion d'un client.

### Exécution du client


Le client envoie plusieurs entiers et reçoit le bon résultat pour chacun :
`5 * 5 = 25` et `2 * 5 = 10`. La saisie de `0` termine la communication des deux côtés.

## Conclusion

Le serveur offre un premier service de calcul. L'échange d'entiers avec `DataInputStream` /
`DataOutputStream` gère les nombres positifs et négatifs, et la boucle permet d'envoyer
plusieurs valeurs jusqu'à la saisie de `0`.
