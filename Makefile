all: doc test livrable2
	@#@echo "All done, to launch the program either use \"make exec\" or \"make jar\""
	@echo "All done, to launch the jar livrable2 use \"java -jar Livrable2.jar <sizeOfMap>\""
	@echo "All done, to launch the jar livrable3Ares use \"java -jar Livrable3Ares.jar <sizeOfMap>\""
	@echo "All done, to launch the jar livrable3Demeter use \"java -jar Livrable3Demeter.jar <sizeOfMap>\""

jar: generateJar
	@echo "execute jar"
	@java -jar Mita.jar

generateJar: compile
	@echo "compiling jar file"
	@jar cfe Mita.jar Launcher -C classes .

doc:
	@echo "generation of the docs"
	@javadoc -sourcepath src -subpackages assets utils region region.building -d docs

compile:
	@javac -sourcepath src src/*.java src/*/*.java -d classes

exec: compile
	@echo "execution of the program"
	@java -classpath classes Launcher

test: compile
	@javac -classpath junit-console.jar:classes test/region/*.java
	@javac -classpath junit-console.jar:classes test/extension/*.java
	@javac -classpath junit-console.jar:classes test/assets/*.java
	@javac -classpath junit-console.jar:classes test/assets/action/*.java
	@java -jar junit-console.jar -classpath test:classes -scan-classpath --reports-dir=test-results

livrable2: compile
	@jar cvfe Livrable2.jar Livrable2 -C classes .

livrable3ares: compile
	@jar cvfe Livrable3Ares.jar Livrable3Ares -C classes .

livrable3demeter: compile
	@jar cvfe Livrable3Demeter.jar Livrable3Demeter -C classes .
