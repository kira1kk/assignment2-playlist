git pu## What the program does  
The program simulates the work of an easy music app. It stores information about artists and songs, allows to organize them in playlist, play and like each song. It also presents such information as the most played song and total duration of a playlist.

## How to compile and run
Can be compiled with:  
``javac -d out src/*.java``  
Can be run with:  
```
java -cp out src/Main    
java -cp out src/LabTests
```
## UML diagram
![Main output](docs/classes.png)

## Screenshots of tests
![Main output](docs/screenshots/Main.png)
![Main output](docs/screenshots/LabTests.png)


## Q&A
***Why may getArtist() return the object itself, while getSongs() must return a new array?***  
Artist can't be changed after creation, so handing out the object itself is harmless. An array can be changed, so returning the internal array would let outside code break the playlist's data. A copy protects it.
`getArtist()` is safe to return directly because Artist is immutable - all its fields are final and it has no setters  
`getSongs()` must return a new array because an array is mutable. If it returned the internal songs array itself, the caller could write playlist.getSongs()[0] = null or reorder or overwrite cells. The playlist could end up with gaps, a wrong count, and its rules would no longer be guaranteed. Returning a copy means the caller can do whatever they like to their copy, and the original playlist stays intact.  

***Why is the link between Playlist and Song an aggregation?***  
Aggregation is a special form of Association (relationship between two independent classes) that represents a Has-A relationship with weak ownership. The contained object can exist independently of the container object. Class Playlist groups multiple songs together, yet each song can exist independently outside of a playlist.  

***One bug you met and how you fixed it.***  
One bug I met was wrong output format.
```
public String toString() {
        return "Title: " + title + "; Artist: " + artist + "; Duration: " + duration() + "; Played " + plays + " times; Likes: " + likes;
    }
```
Here, it outputs the whole `artist` toString() instead of the name, so I changed it to be:
```
public String toString() {
        return "Title: " + title + "; Artist: " + artist.getName() + "; Duration: " + duration() + "; Played " + plays + " times; Likes: " + likes;
    }
```
So that it only fetches the name, instead of all object fields.