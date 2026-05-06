@echo off
if not exist classes mkdir classes
javac -d classes -sourcepath sources sources\ua\edu\sumdu\j2se\pr2\DiceGame.java
java -classpath classes ua.edu.sumdu.j2se.pr2.DiceGame
pause
