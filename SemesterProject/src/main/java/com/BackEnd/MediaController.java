package com.BackEnd;
public class MediaController extends MediaPlayerBase {
            private  PlayList playList;
                String currentSong;

    public PlayList getPlayList() {

        return playList;
    }

    public void setPlayList(PlayList playList) {
        this.playList = playList;
    }

    public MediaController(String filePath, int playlistSize) {
                super(filePath);
                playList = new PlayList(playlistSize);

            }

                            @Override
                            public void play() {
                                            try {
                                                if (getFilePath() == null) {
                                                    throw new NullPointerException("No file founded.");
                                                }

                                                if (getFilePath().endsWith(".mp3") || getFilePath().endsWith(".wav")) {
                                                    playAudio();
                                                } else if (getFilePath().endsWith(".mp4") || getFilePath().endsWith(".mkv")) {
                                                    playVideo();
                                                } else {
                                                    System.out.println("Not a valid audio or video format");

                                                }
                                            }   catch (NullPointerException e ){
                                                System.out.println(e.getMessage());
                                            }

                            }


    @Override
    public void pause() {
        if (getFilePath().endsWith(".mp3") || getFilePath().endsWith(".wav")) {
            pauseAudio();
        }
        else if (getFilePath().endsWith(".mp4") || getFilePath().endsWith(".mkv")) {
            pauseVideo();
        }
        else {
            System.out.println("Not a valid audio or video format");
        }
    }


                          @Override
                          public void stop() {
                              if (getFilePath().endsWith(".mp3") || getFilePath().endsWith(".wav")) {
                                  stopAudio();
                              }
                              else if (getFilePath().endsWith(".mp4") || getFilePath().endsWith(".mkv")) {
                                  stopVideo();
                              }
                              else {
                                  System.out.println("Not a valid audio or video format");
                              }
                          }

                            public void playAudio() {
                                System.out.println("Playing Audio");
                            }
                            public void playVideo () {
                                System.out.println("Playing Video");
                            }
                                public void stopAudio(){
                                    System.out.println("Stopping Audio");
                                }
                                public void pauseAudio() {
                                    System.out.println("Pausing Audio");
                                }
                                    public void stopVideo() {
                                        System.out.println("Stopping Video");
                                    }

                                    public void pauseVideo() {
                                        System.out.println("Pausing Video");
                                    }


                                   public  void addToPlaylist(String path) {
                                                playList.addSong(path);
                                   }
                                   public  void removeFromPlaylist(int index) {
                                                playList.removeSong(index);
                                   }
                                   public void display(){
                                        playList.displayPlaylist();
                                   }
                                    public void shuffle(){
                                        playList.shuffleAll();
                                    }
                                    public String setCurrentSong(){
                                       return playList.currentSong();
                                    }
                                    public String setNextSong(){
                                       return   playList.nextSong();
                                    }
                                    public String setPreviousSong(){
                                         return    playList.previousSong();
                                    }
                                    public void playBySongName(String name ){
                                             int index= playList.searchByName(name);
                                            if(index!=-1){
                                              currentSong=  playList.playLists[index]  ;
                                                playList.currentIndex=  index;
                                                setFilePath(currentSong);

                                            }
                                    }


    public void autoPlay(){
        currentSong =playList.currentSong();
        while (true){

            if (currentSong == null) {
                System.out.println("Invalid song in playlist!");
                break;
            }

                this.setFilePath(currentSong);
            System.out.println("Now playing " + currentSong);

            if(playList.hasNextSong()){
                currentSong= playList.nextSong();
            }
            else {
                System.out.println("Reached the end of playlist!");
                break;
            }
        }
    }
                public void repeat(){
                        playList.playRepat();
                }
                    public void randomSong(){
                                 playList.playRandomSong();
                    }

                    public void alphabeticalOrder(){
                                playList.sortAlphabetically();
                    }
                            public void totalSongs(){
                                    playList.showTotal();
                            }

                          }






