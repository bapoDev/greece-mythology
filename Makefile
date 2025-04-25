all: doc tests livrable2
	@#@echo "All done, to launch the program either use \"make exec\" or \"make jar\""
	@echo "All done, to launch the jar livrable2 use \"java -jar Livrable2.jar <sizeOfMap>\""
	@echo "All done, to launch the jar livrable3Ares use \"java -jar Livrable3Ares.jar <sizeOfMap>\""
	@echo "All done, to launch the jar livrable3Demeter use \"java -jar Livrable3Demeter.jar <sizeOfMap>\""

jar: generateJar
	@echo "execute jar"
	@java -jar jar/Mita.jar

generateJar: cls
	@mkdir -p jar
	@echo "compiling jar file"
	@jar cfe jar/Mita.jar core.Launcher -C classes .

doc:
	@echo "generation of the docs"
	@javadoc -sourcepath src -subpackages assets utils region region.building -d docs

cls:
	@javac -sourcepath src src/*.java src/*/*.java -d classes

exec: cls
	@echo "execution of the program"
	@java -classpath classes Launcher

tests: cls
	@javac -classpath junit-console.jar:classes tests/region/*.java
	@javac -classpath junit-console.jar:classes tests/extension/*.java
	@javac -classpath junit-console.jar:classes tests/assets/*.java
	@javac -classpath junit-console.jar:classes tests/assets/action/*.java
	@java -jar junit-console.jar -classpath tests:classes -scan-classpath --reports-dir=tests-results

livrable2: cls
	@mkdir -p jar
	@jar cvfe jar/Livrable2.jar Livrable2 -C classes .

livrable3ares: cls
	@mkdir -p jar
	@jar cvfe jar/Livrable3Ares.jar Livrable3Ares -C classes .

livrable3demeter: cls
	@mkdir -p jar	
	@jar cvfe jar/Livrable3Demeter.jar Livrable3Demeter -C classes .


clean:
	@echo "Removing temporary files..."
	@rm -rf classes
	@rm -rf docs
	@rm -rf tests-results
