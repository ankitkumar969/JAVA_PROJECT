Music Playlist Management System (Core Java & OOP)
Project Overview
This is a standalone, console-based application I developed using Core Java to demonstrate fundamental Object-Oriented Programming (OOP) principles. My goal was to create a functional system for managing music playlists, effectively modeling real-world music player logic.

What It Does
The system provides essential playlist management functionalities:

Modular Design: I defined two primary classes:
Song: Encapsulates song details (title and artist). I used encapsulation here, keeping data private and providing public getters.
Playlist: Manages the collection of Song objects using a fixed-size array, demonstrating object aggregation (HAS-A relationship).
Add Songs: I implemented a method to add new songs to the playlist up to its fixed capacity.
Display Queue: I used enhanced for-loops to display the current song list in a numbered queue format.
Shuffle: The core functionality involves randomly reordering the songs using the Fisher-Yates shuffle algorithm to ensure a uniform and unbiased random sequence.
Challenges and Solutions
During the development of this project, I faced a few critical challenges related to data management and core algorithm implementation:

1. Challenge: Array Capacity Management
Since I used a fixed-size array to store the songs, there was a risk of runtime errors (ArrayIndexOutOfBoundsException) if I attempted to add more songs than the array could hold.

How I Overcame It: I implemented a count variable within the Playlist class to track the current number of songs. My addSong() method includes a boundary check (if (count < songs.length)) that prevents overflow and prints an informative "Playlist is full!" message if the limit is reached.
2. Challenge: Implementing True Randomization
My initial attempts at shuffling provided less-than-ideal randomization. True random permutation is necessary for a reliable music shuffle feature.

How I Overcame It: I researched and implemented the Fisher-Yates shuffle algorithm. This method guarantees that every possible permutation of the playlist is equally likely, providing a truly random and non-repeating sequence, which was a significant learning curve to integrate.
3. Challenge: Maintaining Data Integrity
I needed to ensure that song data (title, artist) was protected and only modified in a controlled manner.

How I Overcame It: I strictly enforced encapsulation by declaring title and artist as private fields in the Song class. I only allowed access through public getter methods, thereby protecting the integrity of the object's state.
Key Learnings
By completing this project, I achieved a comprehensive understanding and practical application of several crucial software development concepts:

Object-Oriented Design: I learned how to decompose a real-world problem (music organization) into modular, reusable classes and apply core OOP principles.
Aggregation and Composition: I successfully modeled the HAS-A relationship by having the Playlist class aggregate Song objects, demonstrating flexible object collection management.
Algorithm Implementation: I gained hands-on experience implementing a complex, highly efficient randomization algorithm (Fisher-Yates) for a functional utility.
Data Structure Management: I reinforced my skills in managing arrays of objects, including initialization, traversal (using enhanced for-loops), and careful capacity handling.
Future Enhancements
I plan to expand this project to include:

Persistent Storage: Integrate file I/O or a database (e.g., SQLite) to save the playlist data so it is retained after the program closes.
Extended Functionality: Add methods for searching for specific songs and removing songs from the queue.
GUI Interface: Convert the current console application to a graphical user interface using JavaFX or Swing.
