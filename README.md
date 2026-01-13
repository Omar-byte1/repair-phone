# repair-phone

Une application de gestion des demandes de réparation de téléphones.

## 📦 Aperçu

- Backend : Spring Boot (Java)
- Frontend : React (dans le dossier `frontend`)

## ✅ Prérequis

- Java 8
- Maven
- Node.js (14+) et npm

## 🔧 Installation & exécution

### Backend

- Démarrage en développement :
  - Windows: `mvnw.cmd spring-boot:run` ou `mvn spring-boot:run`
  - Ou build et exécution : `mvn clean package` puis `java -jar target/*.jar`

### Frontend

- Deplacer dans le dossier frontend : `cd frontend`
- Installer : `npm install`
- Lancer en dev : `npm start`
- Build de production : `npm run build`

### Commandes utiles

- Tests backend : `mvn test`
- Tests frontend : `cd frontend && npm test`
- Déployer sur Tomcat : utiliser `deploy-tomcat.bat` (Windows)

## 🤝 Contribuer

1. Forker le projet
2. Créer une branche pour votre fonctionnalité : `git checkout -b feat/ma-fonction`
3. Commit et push : `git push origin feat/ma-fonction`
4. Ouvrir une Pull Request

## 📝 Licence

Aucune licence n'est définie pour le moment. Si tu veux, je peux ajouter une `LICENSE` (ex. MIT).

---

Si tu veux que je :

- ajoute une licence (MIT, Apache, ...),
- configure l’accès SSH pour pouvoir pousser via SSH,
- ou améliore la documentation (exemples d’API),
  dis-le et je m’en occupe. 🚀
