# Sentinelle

Application Android de protection, libre et non commerciale, dérivée de
[Hypatia](https://github.com/MaintainTeam/Hypatia) (MaintainTeam, d'après Divested Computing Group).

**Version 0.12.1, en cours de test.** Aucune application ne garantit de détecter toutes les menaces.

## Fonctions
- Analyse des fichiers et applications par empreintes de menaces connues
- Détection de logiciels espions connus
- Examen des applications aux accès sensibles et de la sécurité du téléphone
- Analyse de messages et de liens suspects, alerte sur les SMS frauduleux
- Contrôle quotidien et alertes à l'installation, au choix de l'utilisateur

## Limites
- La base de signatures MaintainTeam n'est plus mise à jour pour le moment
  ([annonce](https://github.com/MaintainTeam/HypatiaDatabases/issues/26)).
- Les nouvelles menaces peuvent passer inaperçues.

Détails et historique : [LISEZMOI-SENTINELLE.md](LISEZMOI-SENTINELLE.md).

## Base Android personnelle
Chaque utilisateur peut ajouter les menaces Android récentes de
[MalwareBazaar](https://bazaar.abuse.ch) (abuse.ch) avec sa propre clé, selon leurs
[conditions](https://abuse.ch/terms-of-use/).

## Compilation
Ouvrir le dossier dans Android Studio, puis lancer l'application.

## Licences et sources
- Code : AGPL-3.0 ou ultérieure, voir [LICENSE](LICENSE)
- Indicateurs de logiciels espions : [Echap](https://github.com/AssoEchap/stalkerware-indicators), CC BY 4.0
- Liste [Red Flag Domains](https://red.flag.domains) : CC BY-NC-SA 4.0, usage non commercial,
  téléchargée par l'application et non incluse ici
