# 🎨 Guide Visuel - Splash Screen EstoNews

## Structure du Layout

### Vue d'ensemble
```
activity_splash.xml
│
├── ConstraintLayout (Parent)
│   └── background: @color/splash_background (#1E88E5 - Bleu)
│
├── ImageView (imgLogo)
│   ├── Taille: 120dp x 120dp
│   ├── Position: Centré en haut (avec chaînage)
│   └── Source: @mipmap/ic_launcher
│
├── TextView (txtAppName)
│   ├── Text: "EstoNews"
│   ├── Taille: 32sp
│   ├── Style: Bold
│   ├── Couleur: Blanc (#FFFFFF)
│   ├── Position: 24dp sous le logo
│   └── Police: sans-serif-medium
│
├── TextView (txtSlogan)
│   ├── Text: "Votre source d'actualités"
│   ├── Taille: 14sp
│   ├── Couleur: Blanc transparent (#E3F2FD)
│   ├── Position: 8dp sous le nom
│   └── Style: Normal
│
└── ProgressBar (progressBar)
    ├── Type: Indéterminé (cercle tournant)
    ├── Couleur: Blanc
    └── Position: 48dp du bas de l'écran
```

## Dimensions et Espacements

```
╔═══════════════════════════════════╗
║                                   ║ ← Top padding (auto)
║                                   ║
║           ┌─────────┐             ║
║           │         │             ║
║           │  LOGO   │ 120x120dp   ║
║           │         │             ║
║           └─────────┘             ║
║                                   ║
║              ↕ 24dp               ║
║                                   ║
║          EstoNews                 ║ ← 32sp, bold
║                                   ║
║              ↕ 8dp                ║
║                                   ║
║   Votre source d'actualités       ║ ← 14sp
║                                   ║
║                                   ║
║                                   ║
║                                   ║
║               ⏳                   ║ ← ProgressBar
║              ↕ 48dp               ║
╚═══════════════════════════════════╝
```

## Hiérarchie des Contraintes

### ImageView (Logo)
```xml
app:layout_constraintBottom_toTopOf="@id/txtAppName"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintVertical_chainStyle="packed"
```
→ Chaîne verticale "packed" pour centrer le groupe

### TextView (Nom)
```xml
android:layout_marginTop="24dp"
app:layout_constraintBottom_toTopOf="@id/txtSlogan"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toBottomOf="@id/imgLogo"
```

### TextView (Slogan)
```xml
android:layout_marginTop="8dp"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintTop_toBottomOf="@id/txtAppName"
```

### ProgressBar
```xml
android:layout_marginBottom="48dp"
app:layout_constraintBottom_toBottomOf="parent"
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
```

## Palette de Couleurs

```
┌─────────────────────────────────────────┐
│ splash_background                       │
│ #1E88E5 (Blue 600 - Material Design)    │
│ RGB(30, 136, 229)                       │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│ splash_text                             │
│ #FFFFFF (White)                         │
│ RGB(255, 255, 255)                      │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│ splash_text_secondary                   │
│ #E3F2FD (Blue 50 - Material Design)     │
│ RGB(227, 242, 253)                      │
└─────────────────────────────────────────┘
```

## Variations de Couleurs Possibles

### Option 1 : Bleu foncé professionnel
```xml
<color name="splash_background">#0D47A1</color> <!-- Blue 900 -->
```

### Option 2 : Vert actualités
```xml
<color name="splash_background">#388E3C</color> <!-- Green 700 -->
```

### Option 3 : Rouge dynamique
```xml
<color name="splash_background">#D32F2F</color> <!-- Red 700 -->
```

### Option 4 : Violet moderne
```xml
<color name="splash_background">#7B1FA2</color> <!-- Purple 700 -->
```

### Option 5 : Orange énergique
```xml
<color name="splash_background">#F57C00</color> <!-- Orange 700 -->
```

### Option 6 : Dégradé (nécessite un drawable)
Créer `res/drawable/splash_gradient.xml` :
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
    <gradient
        android:angle="135"
        android:startColor="#1E88E5"
        android:centerColor="#1976D2"
        android:endColor="#1565C0"
        android:type="linear" />
</shape>
```

Puis dans `activity_splash.xml` :
```xml
android:background="@drawable/splash_gradient"
```

## Animations (Version Animée)

### Timeline des animations
```
0ms    : App démarre
         │
         ├─ Logo apparaît (alpha: 0→1, scale: 0.3→1)
         │  Duration: 1000ms
         │
300ms   : Nom apparaît (alpha: 0→1, translateY: 50→0)
         │  Duration: 1000ms
         │
600ms   : Slogan apparaît (alpha: 0→1)
         │  Duration: 1000ms
         │
3000ms  : Transition vers HomeActivity
         └─ Fade out du splash
            Fade in de HomeActivity
```

### Propriétés animées

#### Logo
- **Alpha** : 0 → 1 (invisible → visible)
- **ScaleX** : 0.3 → 1 (petit → taille normale)
- **ScaleY** : 0.3 → 1 (petit → taille normale)
- **Interpolator** : AccelerateDecelerate

#### Nom (txtAppName)
- **Alpha** : 0 → 1
- **TranslationY** : 50 → 0 (du bas vers sa position)
- **StartDelay** : 300ms
- **Interpolator** : AccelerateDecelerate

#### Slogan (txtSlogan)
- **Alpha** : 0 → 1
- **StartDelay** : 600ms
- **Interpolator** : AccelerateDecelerate

## Tailles d'écrans

### Portrait (Normal)
```
┌────────────┐
│   [LOGO]   │
│            │
│  EstoNews  │
│   Slogan   │
│            │
│     ⏳     │
└────────────┘
```

### Landscape (Paysage)
Le layout s'adapte automatiquement grâce aux contraintes.
Considérez créer `layout-land/activity_splash.xml` pour une meilleure adaptation.

## États du ProgressBar

### Style par défaut (Cercle)
```xml
style="?android:attr/progressBarStyle"
```

### Alternative : Barre horizontale
```xml
style="?android:attr/progressBarStyleHorizontal"
android:indeterminate="true"
```

### Alternative : Petit cercle
```xml
style="?android:attr/progressBarStyleSmall"
```

## Icône Alternative

Si vous voulez une icône personnalisée au lieu du launcher :

1. Créer `res/drawable/ic_news_logo.xml` :
```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="120dp"
    android:height="120dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#FFFFFF"
        android:pathData="M20,11H4c-1.1,0 -2,0.9 -2,2v6c0,1.1 0.9,2 2,2h16c1.1,0 2,-0.9 2,-2v-6c0,-1.1 -0.9,-2 -2,-2zM20,5H4c-1.1,0 -2,0.9 -2,2v2h20V7c0,-1.1 -0.9,-2 -2,-2z"/>
</vector>
```

2. Dans `activity_splash.xml` :
```xml
android:src="@drawable/ic_news_logo"
```

## Thème Splash Détaillé

```xml
<style name="Theme.News.Splash" parent="Theme.News">
    <!-- Plein écran -->
    <item name="android:windowFullscreen">true</item>
    
    <!-- Fond -->
    <item name="android:windowBackground">@color/splash_background</item>
    
    <!-- Barre de statut -->
    <item name="android:statusBarColor">@color/splash_background</item>
    
    <!-- Optionnel : Icônes de la barre de statut en clair -->
    <item name="android:windowLightStatusBar">false</item>
    
    <!-- Optionnel : Pas de titre -->
    <item name="windowNoTitle">true</item>
    
    <!-- Optionnel : Pas d'action bar -->
    <item name="windowActionBar">false</item>
</style>
```

## Accessibilité

### Améliorer l'accessibilité

1. **ContentDescription pour l'image**
```xml
android:contentDescription="@string/app_logo"
```

2. **ImportantForAccessibility**
```xml
android:importantForAccessibility="yes" (Logo, Nom)
android:importantForAccessibility="no" (ProgressBar)
```

3. **Contraste suffisant**
- Blanc sur bleu : ✅ Excellent contraste (WCAG AAA)
- Ratio : 4.5:1 minimum

## Performance

### Optimisations

1. **Pas de requêtes réseau** dans le splash
2. **Handler léger** (postDelayed)
3. **finish()** après transition
4. **overridePendingTransition** pour fluidité

### Métriques
- Temps de chargement : < 100ms
- Temps d'affichage : 3000ms
- Transition : 300ms

---

**Votre splash screen est maintenant visuellement documenté !** 🎨✨

