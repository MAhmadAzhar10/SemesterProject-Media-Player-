

    package com.BackEnd;
public abstract class MediaPlayerBase {


           private String filePath;
           private int volume;

    public MediaPlayerBase( String filePath) {
        this.filePath = filePath;
    }
        public abstract void play() ;
         public  abstract void pause();
                public abstract void stop();

                public int getVolume() {
                            return volume;
                }
                public void setVolume(int v){
                        this.volume=v;
                    System.out.println("Volume : " + v);
                }


    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;

    }
}
