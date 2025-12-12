package com.BackEnd;
import java.util.Arrays;
import java.util.Random;
public class PlayList {

    public boolean repeat = false;

    public boolean isRepeat() {
        return repeat;
    }

    public void setRepeat(boolean repeat) {
        this.repeat = repeat;
    }

    public int currentIndex = 0;
    String[] playLists = new  String[50];

    public String[] getPlayLists() {
        return playLists;
    }

    public void setPlayLists(String[] playLists) {
        this.playLists = playLists;
    }

    public int count = 0;


    public PlayList(int count) {
        this.playLists = new String[count];

    }

    public void addSong(String songPath) {
            try {
                if (count == playLists.length) {
                    throw new IllegalStateException("Playlist is full! \n Cannot add more songs in it ");
                }
                playLists[count] = songPath;
                count++;
                System.out.println("Song " + songPath + "  added to PlayList");

            } catch(IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

    public void removeSong(int index) {
            try {
                if (index < 0 || index > count) {
                    throw new IndexOutOfBoundsException("Invalid index!" + index);
                } else {
                    System.out.println("Song#" + playLists[index] + "removed successfully");
                }
                for (int i = index; i < count - 1; i++) {
                    playLists[i] = playLists[i + 1];
                }
                playLists[count - 1] = null;
                count--;
                if (currentIndex >= count) {
                    currentIndex = count - 1;
                }
            }catch (IndexOutOfBoundsException e ){
                System.out.println(e.getMessage());
                }

    }

    public void shuffleAll() {
        Random random = new Random();
        for (int i = count - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            String temp = playLists[i];
            playLists[i] = playLists[j];
            playLists[j] = temp;
        }
        System.out.println("PlayList Shuffled!");
    }

    public void displayPlaylist() {
        System.out.println(" PLaylist is as follow : ");
        for (int i = 0; i < count; i++) {
            System.out.println("Song" + (i + 1) + " : " + playLists[i]);
        }
    }

    public String nextSong() {
                try {
                    if (count == 0) {
                        throw new IllegalStateException("Playlist is empty \n No next Song Available.");

                    }
                    currentIndex++;
                } catch (IllegalStateException e ) {
                    System.out.println(e.getMessage());
                }

                    if (currentIndex >= count) {
                        System.out.println("Reached the end of playList.\n No song available to play next.");
                        currentIndex = count - 1;
                        return null;
                    }

        return playLists[currentIndex];

    }

    public String previousSong() {
        if (count == 0) {
            System.out.println("PlayList is Empty!");
            return null;
        }
        if (currentIndex == 0) {
            System.out.println("Already at First Snng");
            return playLists[currentIndex];
        }
        currentIndex--;
        return playLists[currentIndex];

    }

    public String currentSong() {
        if (currentIndex < 0 || currentIndex >= count) {
            return null;
        }
        return playLists[currentIndex];
    }

    public boolean hasNextSong() {
        return currentIndex + 1 < count;
    }

    public int searchByName(String name) {
        if (count == 0) {
            System.out.println("Playlist is Empty!");
        }
        for (int i = 0; i < count; i++) {
            if (playLists[i].toLowerCase().contains(name.toLowerCase())) {
                System.out.println("Song" + playLists[i] + "founded at " + i + " position.");
                System.out.println("Now playing " + playLists[i]);
                return i;
            }
        }

        System.out.println("Search Failed!");
        return -1;


    }

    public void playRepat() {
        do {

            System.out.println(" Again Playing" + currentSong());

        } while (isRepeat());
    }

    public String playRandomSong() {
        int index = 0;
        if (count == 0) {
            System.out.println("PlayList is Empty!");
            return null;
        }
        Random rand = new Random();
        index = rand.nextInt(count);
        currentIndex = index;
        System.out.println("Playing : " + playLists[index]);
        return playLists[index];
    }

                public void sortAlphabetically(){
                            if(count==0){
                                System.out.println("PlayList cannot be sorted Alphabetically !");
                            }
                                Arrays.sort(playLists, 0 , count , String.CASE_INSENSITIVE_ORDER);
                    System.out.println("PlayList sorted Alphabetically");
                }
                    public int songsCount(){
                               return count;
                        }
                    public void showTotal(){
                        System.out.println(" Total Number of Songs : " + songsCount());
                    }

}












