# Sentinelle 0.13

Fork modifié de Hypatia (MaintainTeam), branche `stable`, commit c0f9897 (17/05/2026), version 3.18.
Modifié le 26/11/2026. Licence AGPL-3.0 (fichier LICENSE) : si vous distribuez l'application, publiez le code source.
Les crédits et licences des bases de signatures sont dans README.md.

## Ouvrir le projet
1. Décompresser l'archive.
2. Android Studio > Open > dossier `sentinelle`.
3. Laisser la synchronisation Gradle se terminer (Internet nécessaire, JDK 17 ou plus, SDK Android 36).
4. Lancer sur un téléphone de test avec Run.

Au premier lancement : bouton « Mettre à jour la base ». Activez le scanner en temps réel
pour analyser les nouveaux fichiers et applications, et le scanner de liens pour les sites malveillants.

## 0.13
- Alertes de détection et textes restés en anglais traduits et épurés ; l'empreinte complète est montrée avant une recherche VirusTotal
- Corrigé : un chemin contenant « in » entouré d'espaces était tronqué dans l'alerte
- Une analyse très rapide n'affiche plus « 0 secondes @ 0Mo/s »
- Le journal technique indique combien d'empreintes MalwareBazaar a réellement envoyées

## 0.12.1
- Corrigé : « Journal technique » semblait sans effet (il s'affichait sous la page, hors de l'écran) ;
  il s'ouvre maintenant dans une fenêtre
- Le nombre d'empreintes est affiché sous « Ma base Android »

## 0.12 : simplification
- Générateur et « Base complémentaire » (0.10) retirés : peu utiles face à « Ma base Android »
- Empreintes d'échantillons de logiciels espions Android (Echap, CC BY 4.0) intégrées à l'application,
  actualisées avec chaque version. Comme le reste de l'analyse, elles agissent si la base principale est
  installée

## 0.11 : ma base Android
- Réglages > « Ma base Android » : avec une Auth-Key gratuite (https://auth.abuse.ch), reçoit jusqu'aux
  1000 derniers APK référencés par MalwareBazaar et les accumule sur le téléphone. Usage personnel et non
  commercial ; rien n'est republié ; la clé n'est jamais dans le code. N'agit que si la base principale
  est installée. Désactiver efface les empreintes reçues

## 0.9.1 : un interrupteur par fonction
- Réglages : « Alerte logiciel espion » et « Alerte installation à risque » (actives par défaut ; elles
  concernent les notifications, « Mes applications » signale toujours les logiciels espions)
- Réglages : la liste Red Flag Domains peut être désactivée (plus utilisée ni téléchargée) ; elle se met à
  jour avec « Mettre à jour la base », au contrôle quotidien et à sa réactivation

## 0.9 : SMS frauduleux et analyse rapide
- Réglages > « Alerte sur les SMS frauduleux » (désactivé tant que l'accès aux notifications n'est pas
  accordé) : n'examine que les notifications de l'application SMS par défaut, sur le téléphone, sans rien
  enregistrer. Limites : ne voit que le texte affiché dans la notification (pas si le contenu est masqué
  ou la conversation en sourdine sans notification) ; WhatsApp et autres messageries ne sont pas examinées
- Réglages > « Analyse rapide » (activée par défaut) : réutilise les empreintes des fichiers inchangés
  (taille, dates, inode) et les compare quand même aux bases actuelles ; relecture complète tous les 30 jours.
  Concerne l'analyse manuelle et le contrôle quotidien. La désactiver efface la mémoire

## 0.8 : contrôles automatiques
- Réglages > « Contrôle quotidien automatique » (désactivé par défaut) : en Wi-Fi, met à jour les bases,
  cherche les logiciels espions, examine les applications installées depuis le dernier contrôle, et analyse
  les empreintes des applications non système après une nouvelle base ou chaque semaine (pas les fichiers
  personnels). Android choisit l'heure exacte et peut retarder la tâche, surtout avec une économie
  d'énergie stricte
- À l'installation (protection en temps réel activée) : alerte pour un logiciel espion connu, ou pour une
  application hors boutique reconnue qui prévoit accessibilité, lecture des notifications, administration
  de l'appareil ou SMS. Les installations depuis Android Studio comptent comme « hors boutique »

## 0.7.1
- « Mes applications » affiche les raisons du signalement directement dans la liste

## 0.7 : blocage des liens avant ouverture
- Option « Bloquer les liens dangereux » : Sentinelle devient le navigateur par défaut, retient les liens
  suspects (double confirmation pour passer outre) et transmet les autres au navigateur habituel
- Les adresses signalées sont écrites `exemple[.]fr` pour ne pas être touchées par erreur
- Ne couvre pas : adresses tapées dans le navigateur, liens suivis depuis une page, navigateurs intégrés
  à certaines applications, redirections d'un lien raccourci
- Un lien est jugé sur son adresse seule (pas sur le contenu de la page) ; les liens raccourcis passent
- La base de domaines Hypatia n'est consultée que si elle est déjà en mémoire

## 0.6 : liste française anti-hameçonnage
- [Red Flag Domains](https://red.flag.domains) : noms de domaine récents, probablement malveillants
- Licence CC BY-NC-SA 4.0 : **usage non commercial**, citation et partage à l'identique des données
- Téléchargée avec « Mettre à jour la base » ; utilisée par la vérification des messages et l'alerte sur les liens
- Non signée (HTTPS seulement). Les messages analysés ne quittent pas le téléphone
- Avant de diffuser l'application : écrire à hello@red.flag.domains

## 0.5 : détection des logiciels espions
- « Mes applications » compare noms techniques et certificats à la liste
  [Echap stalkerware-indicators](https://github.com/AssoEchap/stalkerware-indicators),
  licence CC BY 4.0, commit 4261561 du 20/10/2026, convertie en `app/src/main/assets/stalkerware.tsv`
- Fonctionne hors ligne ; la liste ne se met à jour qu'avec une nouvelle version de l'application
- Liste incomplète d'après ses auteurs : une absence de résultat ne prouve rien

## 0.4.2 : source LoveLaceAV retirée
- Le nom `lav.axpos.org` n'était plus trouvé le 26/11/2026 (DNS_PROBE_FINISHED_NXDOMAIN)
- Les utilisateurs qui l'avaient choisie reviennent à MaintainTeam ; son dossier local est supprimé
- La base étendue est alors désactivée

## Correctifs 0.4.1
- Les échecs de téléchargement affichent leur cause (serveur, fichier, code ou erreur)
- Une base absente est téléchargée même si le serveur ne fournit pas de date

## Nouveautés de la 0.4
- Nouvelle icône bleue (bouclier), en-tête avec logo, nom « Sentinelle » sans « Debug »
- Illustrations d'état à la place des ronds « ! » et « … »
- Le menu à trois points est remplacé par une page Réglages avec interrupteurs et explications
- Bouton principal qui devient « Télécharger la base » quand elle manque ; échec de téléchargement signalé
- Le journal technique est rangé dans Réglages > Avancé

## Nouveautés de la 0.3
- Bouton « Source » et un dossier de signatures par source

## Nouveautés de la 0.2
- Tableau de bord clair et sombre : état, progression de l'analyse, dernier résultat, âge de la base
  (style inspiré de Material Design, sans la bibliothèque Material)
- Bilan de sécurité : verrouillage, correctif Android, débogage USB, options développeur,
  certificats ajoutés, VPN, services d'accessibilité
- Messages : adresses imitant une marque (« paypa1 »), liens d'installation .apk, plus de marques
- La base de sites malveillants est rechargée avant l'analyse d'un message
- Contrôle des applications : liste cliquable menant aux réglages de chaque application
- Sauvegarde Android des données de l'application désactivée

## Depuis la 0.1
- Analyse d'un message ou d'un lien (aussi via « Partager »)
- Vérification des applications installées selon leurs pouvoirs

## Corrections apportées à Hypatia
- Un indicateur global (`isCache`) pouvait faire supprimer un fichier analysé si un partage arrivait en même temps
- Le nom d'un fichier partagé n'était pas filtré (risque d'écriture hors du cache)
- Les applications nouvellement installées n'étaient pas analysées
- Le scanner de liens manquait des adresses au milieu d'une phrase et du texte mis en forme
- La vérification de signature chargeait chaque base entière en mémoire

Ces défauts ont été repérés à la lecture du code, pas reproduits sur un appareil.

## État des vérifications
- La 0.1 a été compilée et utilisée sur un téléphone
- 0.2, testé sur ordinateur : règles d'arnaques, notation des applications, règles du bilan
- 0.2 : aucune erreur de type contre `android.jar` 35 (bibliothèques AndroidX imitées), XML et références relus
- **0.2 : ressources non compilées (pas d'aapt), interface jamais affichée sur un appareil**

## Compiler sans Android Studio (GitHub Actions)
1. Créer un dépôt GitHub et y envoyer tout le contenu du dossier, y compris le dossier caché `.github`.
2. Onglet Actions > « Compiler l'APK ».
3. À la fin, télécharger l'artefact `sentinelle-debug` (APK de test). En cas d'échec, copier le journal.

## Limites
- Les règles anti-arnaque sont des heuristiques : il y aura des oublis et des fausses alertes
- La liste des marques officielles est courte (ScamAnalyzer.kt), à compléter et vérifier
- Les SMS ne sont pas lus automatiquement
- Les dossiers créés après le démarrage de la surveillance ne sont pas observés (comportement d'origine)
- Google Play restreint plusieurs permissions utilisées (accès à tous les fichiers, accessibilité, liste des applications)
- Changez l'identifiant `fr.sentinelle.antivirus` et vérifiez que le nom est libre avant toute publication
