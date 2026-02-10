# Guide de Test - EstoNews

## Étapes de vérification

### 1. Vérification de la configuration
✓ build.gradle.kts contient les 4 dépendances
✓ AndroidManifest.xml contient la permission INTERNET
✓ HomeActivity est définie comme LAUNCHER

### 2. Lancement de l'application

#### Dans Android Studio :
1. Ouvrir le projet
2. Attendre la fin de la synchronisation Gradle (barre de progression en bas)
3. Vérifier qu'il n'y a pas d'erreurs de compilation
4. Sélectionner un appareil/émulateur
5. Cliquer sur "Run" (icône ▶️)

### 3. Tests fonctionnels à effectuer

#### Test 1 : Affichage des articles
- [ ] L'application démarre sans crash
- [ ] Une liste d'articles s'affiche
- [ ] Les images se chargent progressivement
- [ ] Les titres sont en gras et noirs
- [ ] Le corps du texte est gris

#### Test 2 : Scroll
- [ ] Je peux scroller vers le bas
- [ ] Je peux scroller vers le haut
- [ ] Les images se chargent au fur et à mesure

#### Test 3 : Gestion des erreurs
Pour tester la gestion d'erreur :
1. Désactiver le WiFi/données mobiles
2. Relancer l'application
3. Un Toast "Erreur réseau" doit apparaître

#### Test 4 : Performance
- [ ] Le scroll est fluide
- [ ] Pas de lag visible
- [ ] Les images ne clignotent pas

### 4. Vérifications techniques

#### Dans Logcat, filtrer par "EstoNews" :
- Pas d'exception NetworkOnMainThreadException
- Pas d'erreur de parsing JSON
- Les requêtes HTTP se terminent avec succès

#### Points à vérifier dans le code :
```java
// URL correcte
"https://jsonplaceholder.typicode.com/posts"

// RecyclerView initialisé avec LinearLayoutManager
recyclerView.setLayoutManager(new LinearLayoutManager(this));

// Volley utilisé en Singleton
VolleyHelper.getInstance(this).addToRequestQueue(request);
```

### 5. Tests avancés (optionnels)

#### Test de rotation d'écran
1. Afficher la liste d'articles
2. Tourner l'écran (Ctrl + F11 dans l'émulateur)
3. Vérifier que les articles se réaffichent

#### Test de nombreux articles
- L'API renvoie 100 articles
- Scroller jusqu'au dernier article (id = 100)
- Vérifier que tous les articles sont affichés

### 6. Résolution de problèmes courants

| Problème | Solution |
|----------|----------|
| Erreur de compilation Glide/Gson | Sync Gradle, Clean Project |
| Application crash au démarrage | Vérifier permission INTERNET |
| Images ne se chargent pas | Vérifier connexion Internet |
| Liste vide | Vérifier Logcat pour erreurs réseau |
| Build très long | Utiliser `./gradlew assembleDebug` |

### 7. Commandes Gradle utiles

```powershell
# Nettoyer le projet
.\gradlew clean

# Construire en mode debug (plus rapide)
.\gradlew assembleDebug

# Installer sur l'appareil connecté
.\gradlew installDebug

# Voir les dépendances
.\gradlew app:dependencies
```

### 8. Capture d'écran attendue

```
┌─────────────────────────────────┐
│  EstoNews                       │
├─────────────────────────────────┤
│ ┌─────┐                         │
│ │ IMG │ Titre de l'article 1    │
│ └─────┘ Lorem ipsum dolor sit...│
├─────────────────────────────────┤
│ ┌─────┐                         │
│ │ IMG │ Titre de l'article 2    │
│ │     │ Consectetur adipiscing..│
│ └─────┘                         │
├─────────────────────────────────┤
│ ┌─────┐                         │
│ │ IMG │ Titre de l'article 3    │
│ └─────┘ Sed do eiusmod tempor...│
└─────────────────────────────────┘
```

## ✅ Checklist finale

Avant de considérer le TP terminé :
- [ ] L'application compile sans erreur
- [ ] L'application se lance sans crash
- [ ] Les articles s'affichent dans un RecyclerView
- [ ] Les images se chargent via Glide
- [ ] Le scroll est fonctionnel
- [ ] Les erreurs réseau sont gérées
- [ ] Le code suit les patterns demandés (Singleton, ViewHolder)
- [ ] Tous les packages sont correctement organisés

## 📝 Notes importantes

- **API limitée** : JSONPlaceholder peut être lent, c'est normal
- **Images aléatoires** : picsum.photos génère des images différentes à chaque lancement
- **100 articles** : L'API renvoie exactement 100 posts
- **Pas d'userId** : On n'utilise que id, title et body

Bon test ! 🧪✨

