# Greece Mythology
# Team
## Customer
- [Jean-Stéphane Varré](jean-stephane.varre@univ-lille.fr)
- [Imen Sayar](imen.sayar@univ-lille.fr)
## Developers
- [Mathéo CASTRE](matheo.castre.etu@univ-lille.fr)
- [Antoine DIREZ](antoine.direz.etu@univ-lille.fr)
- [Maxence MAGRAS](maxence.magras.etu@univ-lille.fr)
- [Mohamed Saad DIA EDDINE ](mohamedsaad.diaeddine.etu@univ-lille.fr)

# Subject

[The subjet 2025](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2025.pdf)

# Deliverables

Les paragraphes concernant les livrables doivent être rempli avant la date de rendu du livrable. 
A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. 
Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis 
et/ou les modifications apportées à la modélisation du livrable précédent.
Un lien vers une image de l'UML doit être fourni ( une photo d'un diagramme UML fait à la main est suffisant.)

## Deliverable  1

### Achievement of objectives

We've made a Diagram with the world generation and the ressources

<img src="../uml/Livrable1.png" alt="diagram deliverable 1">

### Remaining issues to be resolved
We are missing the Biome and Building class and the class name doesn't match the one in the diagram

## Deliverable  2

### Achievement of objectives
We've decided that we would make an abstract class "Building" to represent the core functions of a building object.  
And then create children class that will implement the Building class.

### UML
<img src="../uml/Livrable2.png" alt="diagram deliverable 2">

### How to launch the game ?  
To compile the source code, the docs and the test, you can type the command :  
        
``` 
make all 
```

The command should tell you how to launch the jar  



### Remaining issues to be resolved


## Deliverable  3

### UML
<img src="../uml/Livrable3.png" alt="diagram deliverable 3">

### Choices and Modelisation
We chose to make the actions in an abstract class that is inherited by all the possible actions in every game
to be able to choose only a few of them on a per-game basis.
For example, we will be able to block the player from using "TradeWithPort" in Ares if we want to.
At first, we tried making game classes (extension) 
but it would've taken too much time, and it actually caused a lot of trouble for the end of the deliverable.
We moved the main game and Player classes in a core package to ease the development with a better structure.
We chose to start a GUI for the Deliverable 4 because it makes the interaction with the player easier, it is now in a
separate branch but will be moved if we have enough time to finish it.
It is entirely made with native JDK libraries to ensure compatibility.
We made a new utility for handling choices (ChoiceControl) which handles choices in the terminal with a min and max value,
we will therefore not need the ListChooser that was provided by email.

### Achievement of objectives
The actions are mostly done, the map is now fixed to show the coordinates and the owner of each tile.

### Remaining issues to be resolved
The tests are not all done, there are some bit of workarounds for now to achieve some required behavior for this deliverable.
The docs are incomplete and will be worked on (will delete when done)

### How to launch the game?
To compile the source code, the docs and the test, you can type the command :

``` 
make all 
make livrable3ares
make livrable3demeter
```

The command should tell you how to launch the jar-

## Deliverable  4

### UML

<img src="../uml/UML.png" alt="diagram final">

### Achievement of objectives

The games work both... but there's a catch!
We've changed the rules (oh no!).
Actually, we made the games actually last so you can use every feature instead of winning in three turns.
So Demeter still works like it should.
Ares on the other hand has a fixed limit of warriors in Armies and Camps (10 and 15 respectively).
The battles can destroy farms so you can regulate the market and now the battle system is a bit different
(but not unbalanced !).

So now we had the instruction to use a ListChooser we were given, but since we're bad students, we made our own version!
On the other hand, we used the same algorithm for the island detection which is now done.
We also made the objectives system for Ares which is literally just predicates that are being run every turn.

The test coverage is pretty good, could be better but there are a lot of getters,
so it definitely underestimates the number of tests.


### Remaining issues to be resolved

We had no time to make the Items work entirely, it might do something unexpected or not work at all... 
Even after all those hours of work (around 30 hours the last 3 days !!!!!!!)
we didn't have time to make all the aspects in the game,
which is why we don't have another system for Ares.

### How to launch the game ???

Well, here we also changed the rules, we made a launcher back in the first few commits,
and we didn't want to change a convenient system for two different executables, this is the same but with a menu...

To launch the game, easy, simply do this once :
```bash
make generateJar
```
This generates the documentation, runs the tests and compiles the whole code and creates the executable.

And then :
```bash
make jar
```
To launch the game :3

### Abandoned parts of the project (outside the subject)
There is still a "proof of concept" of a GUI in another branch if you want to take a look. 


# Logbook

The logbook must be filled out at the end of each supervised session and before leaving the room.

For each week, the following should be included:
- What has been achieved, the difficulties encountered, and how they were overcome (content is expected, not just a sentence like "all objectives were achieved")
- The list of objectives to be completed before the next supervised session

## Week 1: Friday, January 10, 2025
No absent.
The group was created on this day.
### What has been achieved
We established a communication method (Discord) and set up the main ideas for our project.
### Difficulties encountered
We had some difficulties understanding each other at the beginning, especially regarding the project's vision.
This was quickly resolved.
### Objectives for the week
We need to complete the modeling so that we can get started quickly.

## Week 2: Monday, January 13th, 2025
Two absents.
- Antoine DIREZ
- Axelle VIANDIER
### What has been achieved
We thought about a player class to add in the UML and we remade the UML in draw.io.
We modified the generation algorithm to better represent the different islands.
We got an idea on how to represent resources.
We have a map generation algorithm.
We have the Game Launcher algorithm.
### Difficulties encountered
We had difficulties finding a way to manage the game resources and how the buildings behave between games.
### Objectives for the week
Have a final UML for the project.

## Week 3: Monday, January 20th, 2025
One absent.
- Axelle VIANDIER
### What has been achieved
We continued the UML with a new Resource modelization, new Tile moedlization, new Building modelization and a new class for the Map.
### Difficulties encountered
How to modelize the Resources...
### Objectives for the week
Finish the Map and Resource modelization and pseudocode this.

## Week 4 (Deliverable 1): Monday, January 27th, 2025
No absent.
### What has been achieved
Updated the map modelization, made the Resource modelization in an Enum and cleaned up the project. We discussed the UML further.
### Difficulties encountered
We had "difficulties" with the branches.
### Objectives for the week
Make the makefile.


## Week 5: Monday, February 3rd, 2025

One absent.
- Axelle VIANDIER

### What has been achieved
We've remade the classes to make them better fit the diagram
### Difficulties encountered
We've had Java code that didn't fit the requirement anymore, so we had to choose if we wanted to alter the exsiting code or remade it from the ground up 
### Objectives for the week


## Week 6: Monday, February 10th, 2025
Two absents.
- Antoine DIREZ
- Axelle VIANDIER
### What has been achieved
We've continued the rework of the file tree and of the classes
Green-light the UML for the second deliverable
We are currently working on a POC([Proof Of Concept](https://en.wikipedia.org/wiki/Proof_of_concept)) that would include a map generation.
We organized the GitLab for a better collaboration.
### Difficulties encountered
Making the map squared for a nice display is harder than thought.
### Objectives for the week  
Advance on the git issues.  


## Week 7 (Deliverable 2): Monday, February 24th, 2025  
### What has been achieved  
We've approved the merge request for the debugMenu and then, fixed some issue linked to the ascii art  
We've updated the makefile to be able to generate a jar and also the unit tests  
We've started to make the "Livrable2" class that fit the demand that we've received via email  
### Difficulties encountered
Problem with the ascii art in the debugMenu  
The unit test for the MapGeneration revealed an issue in the generation   
Some small issue when we tried to implement the different class in the Livrable2 class  
### Objectives for the week

## Week 8: Monday, March 3rd, 2025
### What has been achieved
Fixed a bit of the Deliverable 2 according to the critics that have been made on it.
Modified the buildings' system.
### Difficulties encountered
None...?
### Objectives for the week
Make the Player class to prepare for Deliverable 3 and start a GUI testing branch.

## Week 9: Monday, March 10th, 2025
### What has been achieved
We started a GUI alternative to display the game.
We made a Player class and started thinking about the actions for Deliverable 3.
### Difficulties encountered
Learning the Swing library in 2 hours...
### Objectives for the week
Make the Game class.

## Week 10: Monday, March 17th, 2025
### What has been achieved
We made a new input class for handling inputs everywhere. We advanced on the Player, Game, Actions and GUI.
### Difficulties encountered
None...?
### Objectives for the week
Finish the terminal display of the map with coordinates, continue the Actions and Game classes to launch the game properly.

## Week 11 (Deliverable 3): Monday, March 24th, 2025
### What has been achieved
We put in common the Actions and Extension classes to be able to use the actions in-game.
We started doing some tests on each extension.
### Difficulties encountered
The merge was difficult due to the work on extensions being done by several people at home. The code wasn't compatible and we didn't have the same ideas.
### Objectives for the week
Finish Deliverable 3.

## Week 12: Monday, March 31st, 2025
### What has been achieved
Repaired the Makefile, continued Demeter and made some missing tests.
### Difficulties encountered
None.
### Objectives to finalize the project
Finish the game classes and fix whatever.

## Week 13 (Educational interruption): Monday, April 7th, 2025
### What has been achieved
### Difficulties encountered
### Objectives to finalize the project

## Week 14 (Educational interruption): Monday, April 14th, 2025
### What has been achieved
### Difficulties encountered
### Objectives to finalize the project

## Week 15 (Exams): Monday, April 21st, 2025
### What has been achieved
### Difficulties encountered
### Objectives to finalize the project

## Week 16 (Deliverable  4): Monday, April 28th, 2025
### What has been achieved
### Difficulties encountered
### Objectives to finalize the project

## Week 17: Monday, May 5th, 2025
### What has been achieved
### Difficulties encountered
### Objectives to finalize the project
