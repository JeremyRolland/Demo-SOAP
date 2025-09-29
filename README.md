# Vue d'ensemble du projet

Ce dépôt est une petite application **Spring Boot** qui consomme des services **SOAP** via des clients générés et expose (ou orchestre) l'appel via des composants Java.

---

## 📂 Structure importante (chemins relatifs)
resources/ ├── importManualData.wsdl ├── countries.wsdl ├── updatealert.wsdl # définitions WSDL des services SOAP └── application.properties # configuration (URL des endpoints SOAP, etc.)

config/ ├── ImportManualDataConfiguration.java ├── CountryConfiguration.java └── UpdateAlertConfiguration.java # configuration Spring des marshallers / WebServiceTemplate / endpoints

client/ ├── ImportManualDataClient.java ├── CountryClient.java └── UpdateAlertClient.java # classes clientes qui appellent les services SOAP

controller/ ├── ImportManualDataController.java └── CountryController.java # contrôleurs exposant une API REST déclenchant l'appel SOAP

dto/ └── ManualDataDto.java # DTO REST ↔ SOAP

wsdl/ (généré lors du build) └── classes JAXB issues des WSDL (requests, responses, types)


En résumé :  
- Les **WSDL** décrivent le contrat SOAP.  
- On génère des classes Java (JAXB/wsimport) à partir du WSDL.  
- On configure Spring pour marshaller/demarshaller ces objets.  
- On crée un client (utilisant `WebServiceTemplate`) qui appelle le service SOAP.  
- On expose un controller REST qui reçoit une requête HTTP et appelle le client SOAP.

---

## 🧾 Qu'est‑ce que SOAP et WSDL ?

- **SOAP** (*Simple Object Access Protocol*) est un protocole XML pour appeler des opérations à distance (RPC ou messages) sur un service web.  
- **WSDL** (*Web Services Description Language*) est un fichier XML qui décrit un service SOAP :
  - opérations exposées (ex: `ImportManualData`),
  - messages et types (schémas XSD),
  - endpoint (URL du service),
  - bindings (SOAP 1.1 / SOAP 1.2).

👉 En Java, on utilise `wsimport` (ou un plugin Maven) pour générer des classes Java à partir du WSDL.

---

## 🔄 Exemple pas‑à‑pas : du WSDL `importManualData.wsdl` jusqu'au `ImportManualDataController`

1. **Le WSDL (contrat)**  
   - Définit l’opération `ImportManualData`, les messages `ImportManualDataRequest` et `ImportManualDataResponse`.  
   - C’est la vérité formelle : il décrit exactement le XML attendu.

2. **Génération des classes Java (build)**  
   - Lors du build Maven, les plugins (`jaxws-maven-plugin`, `maven-jaxb2-plugin`…) génèrent :
     - `ImportManualDataRequest`, `ImportManualDataResponse`  
     - classes JAXB pour les types XSD.  
   - Générées sous `target/generated-sources/wsdl/...`.

3. **Configuration Spring**  
   - `ImportManualDataConfiguration.java` :
     - déclare un `Jaxb2Marshaller` pour le package généré,  
     - configure un `WebServiceTemplate`,  
     - lit l’URL du service depuis `application.properties`.

4. **Client SOAP**  
   - `ImportManualDataClient.java` :
     - construit la requête (`ImportManualDataRequest`),  
     - appelle `webServiceTemplate.marshalSendAndReceive(...)`,  
     - traite la réponse (`ImportManualDataResponse`).  

5. **Controller REST**  
   - `ImportManualDataController.java` :
     - expose une API REST (ex. `POST /import-manual-data`),  
     - reçoit un JSON (`ManualDataDto`),  
     - appelle le client SOAP,  
     - renvoie une réponse JSON.

---

## ✅ Contrat minimal

- **Entrées** : JSON (ex. `ManualDataDto`) → transformé en `ImportManualDataRequest`.  
- **Sorties** : JSON avec statut + message/identifiant.  
- **Erreurs possibles** :
  - 400 : champs manquants,  
  - 502/504 : erreur réseau,  
  - 500 : SOAP Fault ou unmarshalling.  
- **Succès** : requête REST → SOAP valide → réponse traitée → HTTP 200/201.

---

## ⚠️ Cas limites à garder en tête

- Validation des champs obligatoires côté REST.  
- Timeout réseau (SOAP peut bloquer).  
- Gestion des **SOAP Faults** (erreurs métier vs transport).  
- Si le WSDL change → régénérer les classes JAXB.

---

## 🧪 Tests inclus

- `DemoApplicationTests.java` → test d’intégration Spring.  
- `ImportManualDataClientTest.java` → test du client SOAP.  
- `UpdateAlertClientTest.java` → test d’un autre client SOAP.  

👉 Rapports générés dans `target/surefire-reports/`.

---

## ⚙️ Commandes Maven (Windows PowerShell)

Exécuter tous les tests :

```powershell
.\mvnw.cmd test
```

Exécuter un seul test :

```powershell
.\mvnw.cmd -Dtest=ImportManualDataClientTest test
```

Construire le projet (compile + génération des sources WSDL + tests) :

```powershell
.\mvnw.cmd clean package
```

Lancer l’application Spring Boot :

```powershell
.\mvnw.cmd spring-boot:run
```
Ou après build :

```powershell
java -jar target\demo-0.0.1-SNAPSHOT.jar
```