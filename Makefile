all: doc exec


doc:
	@echo "generation of the docs"
	@javadoc -sourcepath src -subpackages assets extension region -d docs

compile:
	@javac -sourcepath src src/*.java src/*/*.java -d classes

exec: compile
	@echo "execution of the program"
	@java -classpath classes Launcher
