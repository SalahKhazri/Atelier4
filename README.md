# Application Distribuée JEE - EJB3
# Atelier 4 — Application JEE (EJB / JPA / Servlets)

Ce dépôt contient une petite application d'exemple en Java Enterprise Edition visant à gérer des étudiants, des modules et des notes (suivi).

Principales composantes
- `ejbMaster/` : module EJB contenant les entités JPA (modèles) et un Session Bean (API métier distante).
- `ejbclient/` : application web (Servlets + JSP) consommant les EJB distants.
- `target/` : artefacts de build (EAR généré après compilation).

Technologies utilisées
- Jakarta EE (Servlets, EJB, JPA)
- Hibernate (implémentation JPA)
- Base de données : MySQL (configuration dans `persistence.xml`)
- Conteneur d'applications : WildFly (version recommandée dans la configuration du projet)

Build et déploiement rapide
1. Compiler le projet :

```powershell
cd "<racine-du-projet>"
.\mvnw clean package -DskipTests
```

2. Récupérer l'EAR généré dans `ejb/target/` ou `target/` selon la configuration.
3. Copier l'EAR dans le dossier de déploiement WildFly, par exemple :

```powershell
copy .\target\atelier4-ear-1.0.ear "C:\path\to\wildfly\standalone\deployments\"
```

4. Démarrer WildFly (ou redémarrer s'il est déjà lancé) et vérifier le déploiement via la console d'administration.

Points d'accès (endpoints)
- Page d'accueil : http://localhost:8080/{context-root}/
- Étudiants : http://localhost:8080/{context-root}/etudiant/list
- Modules : http://localhost:8080/{context-root}/module/list
- Suivi/Notes : http://localhost:8080/{context-root}/suivie/list

Remarques et dépannage
- Vérifiez la datasource et les identifiants MySQL dans `ejbMaster/src/main/resources/META-INF/persistence.xml`.
- Si les JSP affichent des erreurs de taglib, assurez-vous que la bibliothèque JSTL est disponible au runtime (inclus normalement avec le conteneur).
- Pour un développement local, utilisez les scripts `mvnw` inclus pour garantir la version Maven compatible.

Contribuer
- Les contributions sont les bienvenues : créez une branche, implémentez les modifications et ouvrez une pull request.

Licence
- (Ajouter la licence du projet si nécessaire)
