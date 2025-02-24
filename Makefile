all: doc test exec

jar: generateJar
	java -jar Mita.jar

generateJar: compile
	jar cvfe Mita.jar Launcher -C classes .

doc:
	@echo "generation of the docs"
	@javadoc -sourcepath src -subpackages assets utils region -d docs

compile:
	@javac -sourcepath src src/*.java src/*/*.java -d classes

exec: compile
	@echo "execution of the program"
	@java -classpath classes Launcher

test: compile
	@javac -classpath junit-console.jar:classes test/region/*.java
	@java -jar junit-console.jar -classpath test:classes -scan-classpath
