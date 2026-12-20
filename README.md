#### **Requirements**



###### **To use this application, you need the following:**



**Maven:** Make sure to have maven installed, that has at least the version 3.9



**Java/JDK:** Have java installed that is version 25



#### 

#### **Instructions to start the program**





**For Linux/Mac:**

To start the application, please open the terminal and go into the folder of the repository. Now you need to make sure the script file 'run.sh' is runnable. To do that, please use the command:

```

chmod u+x run.sh

``` 

Then, run the script file by using the command:

```

./run.sh

```



**For Windows:**

To start the application, please open the repository folder in explorer. Then, double click the 'run.bat' script file.





##### **Step-by-step**



1. Open http://localhost:8080/bootstrap in your browser once. This saves all 540 seats (rows A-O, seat numbers 1-36) to the database. The page that appears is the normal booking page, with no confirmation message.
\* Do not open /bootstrap more than once, or the seats are saved again as duplicates. To start over, stop the application and delete the data/ folder.
2. Open http://localhost:8080 to use the booking page.
3. Choose a seat number and a row in the two dropdown lists, then click Check availability. The result is shown below the form.





**To check the database:**



1. Open http://localhost:8080/h2-console.
2. Log in with JDBC URL jdbc:h2:file:./data/theater, user *sa*, password *password*.
3. Click the 'Seat' table in the top left corner
4. Click 'Run'. Now you can see all available seats

