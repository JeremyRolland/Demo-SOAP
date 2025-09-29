## Demo SOAP — Tutoriel pas à pas (français)

Ce dépôt contient une petite application Spring Boot qui illustre comment consommer et exposer des services SOAP en Java. Le but est pédagogique : expliquer les concepts et fournir un projet que vous puissiez reprendre dans quelques années.

## A quoi sert ce projet

- Montrer comment créer un client SOAP en Java (avec Spring-WS et JAXB).
- Exposer une petite façade REST qui appelle le service SOAP (pour démonstration et tests rapides).
- Illustrer l'usage de WSDL et des classes Java générées à partir des WSDL.

## Prérequis

- JDK 11+ installé
- Maven (ou utiliser le wrapper fourni)
- Windows PowerShell (ou un terminal de votre choix)

Remarque : Le projet contient un wrapper Maven (`mvnw`, `mvnw.cmd`) — sur Windows lancez `mvnw.cmd` si vous n'avez pas Maven installé.

## Structure importante

- `src/main/resources/*.wsdl` — les WSDL embarqués (ex : `countries.wsdl`, `importManualData.wsdl`, ...)
- `src/main/java/com/example/demo/ConsumingWebServiceApplication.java` — point d'entrée Spring Boot
- `src/main/java/com/example/demo/client/CountryClient.java` — client SOAP (hérite de `WebServiceGatewaySupport`)
- `src/main/java/com/example/demo/config/CountryConfiguration.java` — configuration du `Jaxb2Marshaller` et du `CountryClient`
- `src/main/java/com/example/demo/CountryRunner.java` — `CommandLineRunner` qui exécute un appel au démarrage (ex: `getCountry("Spain")`)
- `src/main/java/com/example/demo/controller/CountryController.java` — petit contrôleur REST exposant `/country?name=...`
- `target/` — répertoire de sortie (classes compilées et sources générées)

## Comment ça marche (vue simplifiée)

1. Les WSDL sont fournis dans `src/main/resources` et des classes Java ont été générées (sous `com.example.demo.wsdl.*`).
2. `CountryConfiguration` configure un `Jaxb2Marshaller` qui sait marshaller/demarshaller les objets Java <-> XML basés sur le package `com.example.demo.wsdl.countries`.
3. `CountryClient` utilise la `WebServiceTemplate` de Spring-WS pour envoyer une requête marshalled (objet Java) vers une URL SOAP (`defaultUri`).
4. `CountryRunner` montre un appel automatique au démarrage. Le contrôleur REST permet d'exposer l'appel SOAP via HTTP GET (`/country?name=France`).

## Points à noter dans ce projet

- Par défaut `src/main/resources/application.properties` contient :

```
spring.application.name=demo
server.port=8081
```

Donc l'application Spring Boot écoute sur le port 8081.

- `CountryConfiguration#countryClient` définit `client.setDefaultUri("http://localhost:8080/ws")`. Cela peut être :
  - L'adresse d'un service SOAP distant réel
  - L'adresse d'un autre service que vous exécutez localement

  Vérifiez/ajustez cette URL selon votre environnement (par exemple `http://localhost:8081/ws` si vous testez un endpoint SOAP dans la même JVM mais exposé sur 8081).

## Lancer le projet

- Depuis la racine du projet (Windows PowerShell) :

```powershell
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

Ou lancer l'artefact jar produit :

```powershell
.\mvnw.cmd package
java -jar target\demo-0.0.1-SNAPSHOT.jar
```

## Tester les fonctions

1) Appel au démarrage

Au démarrage `CountryRunner` appelle `client.getCountry("Spain")` et affiche les valeurs dans la console. C'est un bon moyen de vérifier que le client SOAP peut contacter un endpoint.

2) Appel via REST (proxy vers le SOAP)
## Demo SOAP — Tutoriel pas à pas (français)

Ce dépôt contient une petite application Spring Boot qui illustre comment consommer et exposer un service SOAP en Java. Le guide est volontairement ciblé sur le WSDL `countries.wsdl` — les autres WSDL éventuels présents dans le projet ne sont pas abordés ici.

## Objectifs pédagogiques

- Montrer comment créer un client SOAP en Java (Spring-WS + JAXB).
- Exposer une façade REST simple qui appelle le client SOAP (facilite les tests).
- Expliquer comment générer et utiliser les classes Java à partir d'un WSDL (ici `countries.wsdl`).

## Prérequis

- JDK 11+ installé
- Maven (ou le wrapper `mvnw` fourni)
- Windows PowerShell (ou tout autre terminal)

Note : si vous n'avez pas Maven installé, utilisez `mvnw.cmd` sur Windows.

## Structure importante

- `src/main/resources/countries.wsdl` — le WSDL utilisé par ce tutoriel
- `src/main/java/com/example/demo/ConsumingWebServiceApplication.java` — point d'entrée Spring Boot
- `src/main/java/com/example/demo/client/CountryClient.java` — client SOAP
- `src/main/java/com/example/demo/config/CountryConfiguration.java` — configuration du `Jaxb2Marshaller` et du client
- `src/main/java/com/example/demo/CountryRunner.java` — `CommandLineRunner` qui illustre un appel au démarrage
- `src/main/java/com/example/demo/controller/CountryController.java` — contrôleur REST exposant `/country?name=...`

Les autres fichiers WSDL éventuellement présents dans `src/main/resources` ne sont pas mentionnés ni utilisés dans ce README.

## Fonctionnement (résumé)

1. Le WSDL `countries.wsdl` définit l'interface SOAP (opérations + types).
2. Des classes Java (JAXB) sont générées à partir du WSDL (package `com.example.demo.wsdl.countries`).
3. `CountryConfiguration` déclare un `Jaxb2Marshaller` pour ce package et configure le `CountryClient`.
4. `CountryClient` envoie un `GetCountryRequest` et récupère un `GetCountryResponse` via la `WebServiceTemplate`.
5. `CountryRunner` illustre un appel automatique au démarrage et `CountryController` expose l'appel via REST.

## Configuration importante

Par défaut `src/main/resources/application.properties` contient :

```
spring.application.name=demo
server.port=8081
```

`CountryConfiguration` définit quant à lui l'URI par défaut du client :

```java
client.setDefaultUri("http://localhost:8080/ws");
```

Assurez-vous d'aligner l'URL/port selon votre déploiement (ex. `http://localhost:8081/ws` si le SOAP endpoint est dans la même JVM).

## Démarrage

Depuis la racine du projet (PowerShell) :

```powershell
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

Ou après build :

```powershell
java -jar target\demo-0.0.1-SNAPSHOT.jar
```

## Tester rapidement

- Au démarrage `CountryRunner` exécute `client.getCountry("Spain")` et affiche le résultat dans la console.
- Pour tester via REST :

```powershell
curl 'http://localhost:8081/country?name=France'
```

Cette route REST est un simple proxy vers l'appel SOAP et renvoie le contenu de `GetCountryResponse`.

## Exemple d'enveloppe SOAP (GetCountryRequest)

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:gs="http://spring.io/guides/gs-producing-web-service">
  <soapenv:Header/>
  <soapenv:Body>
    <gs:GetCountryRequest>
      <gs:name>France</gs:name>
    </gs:GetCountryRequest>
  </soapenv:Body>
</soapenv:Envelope>
```

Envoyer cette requête vers l'URI SOAP configurée (ex. `http://localhost:8080/ws`) pour obtenir la réponse.

## Régénérer les classes depuis `countries.wsdl`

Si vous modifiez `countries.wsdl` il faut régénérer les classes Java (JAXB / stubs). Exemples :

```powershell
.\mvnw.cmd generate-sources
```

Ou plus spécifiquement avec `jaxws-maven-plugin` :

```powershell
.\mvnw.cmd com.sun.xml.ws:jaxws-maven-plugin:2.3.2:wsimport -DwsdlUrl=src/main/resources/countries.wsdl
```

Le projet inclut déjà des classes générées dans `target/generated-sources` / `target/classes/com/example/demo/wsdl`.

## Erreurs fréquentes

- URL/port mal alignés entre l'application et le SOAP endpoint.
- `marshaller.setContextPath(...)` ne pointe pas vers le package des classes générées.
- Namespaces mismatches dans la requête SOAP.

## Prochaines améliorations possibles

- Ajouter des tests d'intégration (MockWebServiceServer) pour simuler le service SOAP.
- Gérer proprement les `SOAP Faults` et transformer en réponses REST.
- Sécuriser les échanges (HTTPS, WS-Security) si nécessaire.

---

Si tu souhaites, je peux :
- supprimer les WSDL inutilisés du dépôt,
- ajouter un plugin Maven pour régénérer automatiquement les sources depuis `countries.wsdl`,
- ou fournir un petit script PowerShell pour tester automatiquement l'endpoint.
