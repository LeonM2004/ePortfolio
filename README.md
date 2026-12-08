# ePortfolio

## CS 499 - Computer Science Capstone

### Professional Self-Assessment

Throughout the two years I have spent in SNHU’s Computer Science Bachelor program, I have learned more about the interconnected nature of computers along with the numerous intricacies and nuances that go beyond programming and the like. While I already had the basic awareness of antivirus programs and the like, the CS program helped me gain a better understanding surrounding the importance of handling sensitive data and how simple oversights can cause many issues throughout, with coding flaws being one of them.

Not to mention, the course also helped me better within the realms of implementing different means of programming like object-oriented programming while also further refining my skills in Java all while teaching me more about C++, Python, and database software such as SQL and MongoDB to name a few, along with being able to use external tools such as OpenGL along with Gradle offered by Android Studio to create interactive rendering and mobile applications respectively. I have been able to learn more about and implement different kinds of algorithm structures throughout the cycle of this very program and even implementing a Quick-Sorting algorithm method for my second enhancement.

In terms of collaborating within team environments, I used a good portion of the knowledge I have gained to highlight the necessity of cybersecurity measures within any career path such as banking, along with the many events where negligence has proven detrimental for companies in the past due to a breach of sensitive data. I feel that my skills in communicating about my plans for a specific project along with showcasing how the product operates along with the sacrifices I had to make in the process to ensure it operates smoothly have been improved throughout my experience, especially within the Capstone term.

The artifacts that I have chosen to enhance for this very Capstone overall help to highlight the skills that I have learned throughout the term along with emphasizing the cruciality of efficient coding methods and approaches to ensure the safety of the program’s data while maintaining its overall efficiency, which is especially evident with how I have accomplished all five of the course outcomes.
 
Course Outcome 1 – I have employed strategies to build collaborative environments which help to enable various audiences with organizational decision-making through the means I have implemented changes in the Second Enhancement of CS-360 Weight Tracking App. I implemented quick sort onto the algorithm’s database in a manner that is legible from a descending order which makes it easier for users of any background to track their weight progress. This also applies to my Code Review of all three artifacts as I tried going into brief but clear detail highlighting the issues the programs were facing along with their overall functionality.
 
Course Outcome 2 – With the changes I have made to the overall application for the Second Enhancement of CS 360’s Weight Tracking App, I do feel that the changes that were implemented along with the current setup of the application are designed in a manner that’s easy to follow through ways of visually communicating the information that’s present. I also relied on code that I have already implemented beforehand to ensure that the ActivityTracker.java does not get too overloaded on actions and can call upon different files to perform its actions more efficiently.
 
Course Outcome 3 – I was able to design and evaluate computing solutions to solve the security problems for my Third Enhancement which plagued the original CS 360 Weight Tracking App project in the form of improving the program’s initially flawed CRUD system. I transferred the means to which information was displayed from a mere cursor which did not update to a custom-made array adapter, which in turn allowed more data to be created and read, along with enhancing the program’s update and deletion methods for data that is no longer necessary.
 
Course Outcome 4 – I used my OpenGL rendering and C++ skills learned back in CS 330 and used innovative techniques to expand upon the original program’s complexity while simultaneously reducing its reliance on a singular file (maincode.cpp). I have used an Object-Oriented Programming approach along with taking inspiration from Full-Stack Development I’s MVC routing to appropriately dedicate separate code for establishing the parameters of the brick’s, circle, and paddle (Model), another to create code that serves to render the game’s visual effects (View), and had the MainCode be used to display the game’s window, along with managing the user inputs, or the controls (Controller).
 
Course Outcome 5 – I developed a security mindset through the means of implementing a password hashing/salting method within my CS 360 Weight Tracking Application as my Third Enhancement. Since the original program lacked any proper security measures, I figured that hashing and salting my password values within the database was helpful in ensuring and minimizing the potential risks of shady actors using the lax security measures to extract every user’s sensitive data within the application.
 
### Code Review
- When it comes to the field of Computer Science, it is crucial to perform Code Reviews within the programming process, preferably before the product is finalized. For this particular code review, I have gone through the code for my three enhancements from two different classes (rather, projects in this very case) to highlight despite the program's overall functionality, also list any potential shortcomings that are prominent along with plans to how these changes will be addressed.
- [Contents of my Code Review](https://drive.google.com/file/d/11ivFo9uv7nGojPEqUiBPjnwB00QlzvUA/view?usp=sharing)

### Enhancement One: Software Engineering and Design

**1.	Briefly describe the artifact. What is it? When was it created?**

The chosen artifact comes in the form of a brick breaker inspired game. This assignment was the last one for CS 330 – Computational Graphics and Visualization, and it asked me to enhance what would have otherwise been a simple animation of circles and bricks interacting with each other. I used this opportunity to apply the skills I have learned in this class with OpenGL and the other resources offered to me. This came in the form of me implementing logics where the bricks could potentially break if they interacted with the circles, along with a series of circles sporadically spawning throughout, and implementing a paddle with user-input for horizontal movement.


**2.	Justify the inclusion of the artifact in your ePortfolio. Why did you select this item? What specific components of the artifact showcase your skills and abilities in software development? How was the artifact improved?**

I chose the CS-330 Module 8-2 Assignment as the artifact to enhance and implement onto my ePortfolio with the express purposes of highlighting my skills with using OpenGL tools to implement physics and rendering logics to ensure the code was meaningfully changed beyond a simple animation. However, I have noticed that my artifact had notable issues primarily with how it solely used a singular file to perform mandatory tasks which in turn likely overloaded the main program itself, how the bricks and other objects were individually added in the main function, along with the circles being implement sporadically rather than maintaining any consistency and the paddle being a modified brick.

In turn, I improved the artifact with means to showcase how my skills have improved when it comes to Object-Oriented Programming through methods similar to that of MVC routing (with models, views, and the main file serving as the controller), along with testing my skills with OpenGL tools. I was able to make the following meaningful changes: I turned the paddle into its own separate class, along with a method where only one ball was returned, along with using a for loop to create rows of bricks of various types while retaining their unique properties. I separated the functionality of the objects into a modelling file (model.h and model.cpp) while I reserved the rendering for the view file (view.h and view.cpp), while ultimately keeping the original maincode whilst enhancing it to also double as the application’s controller.


**3.	Did you meet the course outcomes you planned to meet with this enhancement in Module One? Do you have any updates to your outcome-coverage plans?**

So far, I have satisfied the fourth course outcome when it comes to the enhancements made with the first artifact. Ultimately, I had to slightly deviate from the original pseudocode in Module One, with which I moved the method for the collision physics into the main file while instead using the view method as a means to render the bricks, the paddle, and the circle, to which includes how they physically appear in-game. However, I do feel as though despite some hiccups, the changes made were more than enough to meaningfully enhance the application.


**4.	Reflect on the process of enhancing and modifying the artifact. What did you learn as you were creating it and improving it? What challenges did you face?**

Regarding the process of the artifact’s modification and enhancement, I have learned many things throughout. First, I was able to better hone my skills with OpenGL’s tools that I have learned back at CS 330 – Computational Graphics and Visualization. I took the skills I have learned with Object-Oriented Programming to turn an originally flat file into something more robust and relatively better performing as a result. However, I do feel as though there are some issues that I am still currently facing with this very assignment.

I initially implemented the interactions between the circle and the different brick classes through if-else statements, which worked with the paddle and the normal brick classes, although the durable and reflective bricks were troublesome in which they either broke immediately (durable) or did not interact (reflective). Of course, I decided to make the necessary changes by refactoring elements in the model.cpp file by establishing an if-else statement comprising of a formula which was designed to prevent the circle from clipping and breaking any bricks in a single hit.

```circle.y = brick.y - (brick.width / 2.0f) - circle.radius - 0.001f;``` (when circle.vy is greater than 0)

I decided to use switch-case statements with the goal of meaningfully segmenting the different circle and brick class interactions, which worked in my favor as the reflective bricks now reflected the circle upon collision, and the durable bricks have more health.

In model.h, I added an extra if statement where the reflective brick's stamina is set to 2.

```if (bt == REFLECTIVE) { stamina = 2; }```

The original version of the CS 330 8-2 Assignment:
[Original-Code](https://github.com/LeonM2004/ePortfolio/tree/artifact-1/Original-Code)

The enhanced version for CS 499's Milestone One:
[Enhancement](https://github.com/LeonM2004/ePortfolio/tree/artifact-1/Enhancement)

Note: These files are required to be located within a Projects folder, along with having Libraries, Utilities, and 3DShapes designated to separate folders.

### CS 330: Computational Graphics and Visualization
- Description
- [Github Repository](https://github.com/LeonM2004/CompGraphicAndVisualization)

### CS 360: Mobile Architecture and Programming
- Description
- [Github Repository](https://github.com/LeonM2004/MobileArchitectAndProgramming)

### Education
- Southern New Hampshire University
