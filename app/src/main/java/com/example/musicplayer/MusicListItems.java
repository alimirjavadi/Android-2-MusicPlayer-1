package com.example.musicplayer;

public class MusicListItems {
    private final String[] name = {
            "Rihanna",
            "HAYED",
            "MAHASTI",
            "SHAYE",
            "Adele",
            "Beyoncé",
            "Taylor Swift",
            "YAS",
            "Ariana Grande"
    };
    private final int[] avatar = {
            R.drawable.user2,
            R.drawable.user3,
            R.drawable.user1,
            R.drawable.user4,
            R.drawable.user5,
            R.drawable.user6,
            R.drawable.user7,
            R.drawable.user8,
            R.drawable.user9,
    };

    private final int[] songResId = {
            //for exxample :
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost,
            R.raw.niviro_the_ghost
    };

    public String[] getName(){
        return name;
    }
    public int[] getAvatar(){
        return avatar;
    }

    public int[] getSongResId() {
        return songResId;
    }
}
