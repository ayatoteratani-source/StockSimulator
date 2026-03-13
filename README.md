# StockSimulator
A text-based stock market simulation built in Java for a Grade 12 Computer Science culminating project.

About
Stock Market Simulation lets you create an account, deposit money, and trade stocks from five real companies. Your account data saves to a file so you can log back in and pick up where you left off. Stock prices are randomly generated each session to keep things unpredictable.

Files

StockMarketCulminating.java — main class, handles all menus and game logic
User.java — stores user account data (username, password, balance, stocks owned)
StockMarket.java — stores and manages stock names and prices
userinfo.txt — auto-generated save file, created when you save for the first time


How to Run

Open the project in any Java IDE (NetBeans, IntelliJ, Eclipse) under the package stockmarketculminating
Run the StockMarketCulminating main class
Sign up for an account or log in if you already have one

Or via command line:
javac StockMarketCulminating.java
java stockmarketculminating.StockMarketCulminating

Features

Sign up and log in with a username and password
Deposit money into your account at any time
Buy and sell shares in 5 stocks: Microsoft, Apple, Amazon, Google, and Tesla
View your portfolio and current net worth
View a 10-day price history for each stock
Change your password from the main menu
Save your account and return later - progress is stored in userinfo.txt


How to Play

Sign up with a username, password, and an initial deposit
From the main menu, buy stocks you think will go up in value
Check the 10-day stock history to help inform your decisions
Sell stocks to lock in your gains (or cut your losses)
Your net worth is your cash balance plus the current value of all shares you own
Save and exit when done - log back in anytime to continue


Notes

Stock prices are randomly generated at the start of each session
If you log in multiple times, the game loads your most recently saved account version
Do not manually edit userinfo.txt or your account may fail to load


Stock Market Simulation - Ayato - 2024 - Grade 12 Computer Science
