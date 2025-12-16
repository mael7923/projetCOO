# Vanderhaegen_COO

Vanderhaegen Mael


java -jar junit-console.jar --class-path bin --scan-class-path

intro:

## HowTo


# 1. Récupérer les sources
git clone https://gitlab-etu.fil.univ-lille.fr/mael.vanderhaegen.etu/vanderhaegen_coo
cd vanderhaegen_coo

mkdir -p doc
javadoc -d doc -sourcepath src -subpackages controle:simulation:strategie:user:velo:visiteur -encoding UTF-8 -charset UTF-8


mkdir -p classes
javac -sourcepath src src/Main.java -d classes

# 4. Exécuter les sources
java -classpath classes Main

# 5. Compiler les tests
find test -name "*Test*.java" | xargs javac -cp "classes:junit-console.jar" -sourcepath test -d classes

# 6. Exécuter les tests (exemples)
java -jar junit-console.jar --class-path classes --scan-classpath

# 7. Générer le JAR
echo "Main-Class: Main" > manifest.txt
echo "" >> manifest.txt
jar cvfm vanderhaegen_coo.jar manifest.txt -C classes .
rm manifest.txt

# 8. Exécuter le JAR
java -jar vanderhaegen_coo.jar


## Pr´esentation d’´el´ements de code saillants

* El´ements de conception que vous jugez int´eressants/importants;
* Pr´esentation des principes de conception mis en œuvre;
* Tout point que vous souhaitez mettre en avant pour valoriser votre projet;



## TP2

* modelisation velo et accesoire 
* 

## a faire

* faire les tests 

## modelisation

 
* Singleton pour le centre de controle 

* Factory methode pour les sations -> pas correcte parce que les station sont toujours les meme

* décorateur pour accessoires 

* state état vélo -> deposé retiré volé

* Strategie pour la redistribution 

* visitor pour reparateur et autre metier 


- test 

* Factory methode pour tester les velo

- observeur -> normalement pour le centre de controle mais je n'avais pas vue le prinpe est que le centre de controle doit etre notifier a chaque modification l'implementation d'un observeur aurai etais logique 

- interface velo en interface vehicule pour pouvoir ajouter des trotinette 



