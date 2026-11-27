# VATN-WaterGame

*[English version](README.md)*

## 🚀 Présentation
![Aperçu](assets/img/main.png)

**VATN** (du vieux norrois, « eau ») est un jeu de bureau écrit en **Java (Swing)**, conçu pour sensibiliser à la gestion de l'eau. Chaque jour, le joueur prend des décisions face aux grands problèmes liés à l'eau dans son pays, et ces choix font évoluer les paramètres qui déterminent la survie de la nation.

## 🎯 Objectifs
- 💧 **Sensibiliser à la gestion de l'eau** : montrer l'importance de politiques de l'eau durables.
- 🎮 **Des décisions qui comptent** : chaque jour apporte un nouveau défi qui modifie l'état du pays.
- 🏆 **Survie et stratégie** : garder le pays en vie le plus longtemps possible en maintenant sa stabilité.
- 📊 **Suivi de la progression** : visualiser l'évolution des paramètres clés dans des graphiques en jeu.

## 📝 Fonctionnalités
| 🏷️ Fonctionnalité | 🔍 Description |
|----------------|-------------|
| 🌎 **Type de jeu** | Simulation de prise de décision stratégique |
| 📅 **Choix quotidiens** | Chaque jour, le joueur prend des décisions qui touchent les paramètres du pays |
| 📉 **Statistiques dynamiques** | Les indicateurs évoluent selon les actions du joueur |
| 💀 **Fin de partie** | Le pays s'effondre si la population tombe à 0 |
| 📂 **Sauvegarde et chargement** | Reprendre une partie à partir d'un fichier de sauvegarde |
| 🏅 **Classement** | Comparer ses résultats avec les parties locales précédentes |
| 📊 **Bilan graphique** | Suivre l'évolution de l'état du pays au fil du temps |

## 📺 Aperçu du jeu
| 🎮 Menu principal | 📊 Statistiques en jeu | 🏆 Classement final |
|-----------|-----------|-----------|
| <img src="assets/img/main_menu.png"> | <img src="assets/img/main.png"> | <img src="assets/img/rankings.png"> |

## ▶️ Compiler et lancer

Java 11 ou plus récent. Lancer les commandes depuis la racine du dépôt, car le jeu lit ses questions et ses sauvegardes dans `inc/data/`.

```bash
# avec Maven
mvn compile exec:java

# ou avec le JDK seul
javac -d out $(find src -name "*.java")
java -cp out vatn.App
```

## 📁 Structure du projet

```
src/vatn/
├── App.java        # point d'entrée (fenêtre Swing)
├── engine/         # logique du jeu, lecture des questions
├── data/           # gestion des sauvegardes
└── ui/             # écrans Swing
inc/data/
├── questions/      # questions et réponses quotidiennes
└── saves/          # parties sauvegardées
utils/VATN_CPO_S6.pdf   # rapport du projet (ENIB, S6 conception et programmation objet)
```

## 🌟 Licence
Ce projet est open source. Libre à vous de l'utiliser, de le modifier et d'y contribuer ! 🚀
