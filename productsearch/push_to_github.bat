@echo off
echo Initializing Git repository...
git init

echo Adding files...
git add .

echo Committing files...
git commit -m "Hibernate HQL Project - Ticket entity with insert and update operations"

echo Adding remote repository...
git remote add origin https://github.com/deekshitha27980/2400030814_fedf_insemexam.git

echo Pushing to GitHub...
git branch -M main
git push -u origin main

echo Done!
pause
