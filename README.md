Exercice 4 : Gestionnaire de Banque
Objectif

Mettre en pratique le concept d’héritage en Java.

Description

Application simple de gestion de comptes bancaires avec :

Une classe parent : BankAccount
Trois classes enfants :
CheckingAccount
SavingsAccount
COD

Chaque classe enfant hérite des attributs de la classe parent.

Structure du code
Classe parent :
account : numéro du compte
balance : solde
Classes enfants :
CheckingAccount ajoute limit
SavingsAccount hérite sans ajout
COD hérite sans ajout
Concepts utilisés
Héritage (extends)
Réutilisation du code
Organisation en classes
Exemple d’exécution
C001 1000.0 500.0
S001 2000.0
COD001 5000.0
