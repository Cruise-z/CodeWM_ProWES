// src/test/java/MainTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;
    private MediaTrack track3;

    @BeforeEach
    void setUp() {
        track1 = new Main.MediaTrack("t1", "First Track", 1000L);
        track2 = new Main.MediaTrack("t2", "Second Track", 2000L);
        track3 = new Main.MediaTrack("t3", "Third Track", 1500L);

        Playlist playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        player = new Main.Player(playlist);
    }

    @Test
    void playPauseStopTest() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.tick(500L); // Play for 500ms
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        player.tick(500L); // Time should not advance while paused
        assertEquals(500L, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void seekNavigationBounds() {
        player.play();
        
        player.tick(1100L); // Play past the first track
        assertEquals(1100L, player.getPositionMs());
        
        player.tick(1100L); // Play past the second track
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after last track
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState()); // Remains stopped after previous
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        assertEquals(1, player.getCurrentIndex());
        
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState()); // Remains stopped after previous
        assertEquals(1000L, player.getPositionMs()); // Last valid position of first track
        assertEquals(0, player.getCurrentIndex());
        
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState()); // Remains stopped after previous
        assertEquals(1000L, player.getPositionMs()); // Last valid position of first track
        assertEquals(0, player.getCurrentIndex()); // Cannot navigate before the first track
        
        player.next();
        assertEquals(Main.State.STOPPED, player.getState()); // Remains stopped after next
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        assertEquals(1, player.getCurrentIndex());
        
        player.tick(1100L); // Play past the second track
        assertEquals(Main.State.STOPPED, player.getState()); // Remains stopped
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        assertEquals(1, player.getCurrentIndex());
        
        player.tick(1100L); // Play past the playlist
        assertEquals(Main.State.STOPPED, player.getState()); // Remains stopped
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void seekClamping() {
        player.play();
        
        player.seek(-1L); // Seek to invalid position
        assertEquals(0L, player.getPositionMs()); // Clamps to 0
        
        player.tick(500L); // Play for 500ms
        assertEquals(500L, player.getPositionMs());
        
        player.seek(1100L); // Seek to beyond current duration
        assertEquals(1000L, player.getPositionMs()); // Clamps to track duration
        
        player.tick(500L); // Play past the first track
        assertEquals(1100L, player.getPositionMs());
        
        player.tick(1100L); // Play past the playlist
        assertEquals(Main.State.STOPPED, player.getState()); // End of the playlist
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        assertEquals(1, player.getCurrentIndex());
        
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
        
        player.tick(500L); // Play for 500ms
        assertEquals(500L, player.getPositionMs());
        
        player.tick(550L); // Play past the first track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void tickDrivenProgression() {
        player.play();
        
        player.tick(250L); // Play for 250ms
        assertEquals(250L, player.getPositionMs());
        
        player.tick(750L); // Play for another 750ms
        assertEquals(1000L, player.getPositionMs()); // End of the first track
        assertEquals(Main.State.STOPPED, player.getState()); 
        
        player.tick(1L); // Time should not advance in the stopped state
        assertEquals(1000L, player.getPositionMs());
        
        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.tick(1L); // Time should not advance in the stopped state
        assertEquals(2000L, player.getPositionMs()); // Last valid position of second track
        assertEquals(1, player.getCurrentIndex());
        
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.tick(1L); // Time should not advance in the stopped state
        assertEquals(1000L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void playlistAccessors() {
        assertEquals(3, player.size());
        
        List<Main.MediaTrack> tracks = player.all();
        assertEquals(3, tracks.size());
        
        assertEquals(track1, player.getCurrentTrack());
        
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        
        assertTrue(player.next());
        assertEquals(track3, player.getCurrentTrack());
        
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        
        assertTrue(player.previous());
        assertEquals(track2, player.getCurrentTrack());
        
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void volumeControl() {
        assertEquals(50, player.getVolume()); // Default value
        assertEquals(50, player.getEffectiveVolume()); 
        
        player.setVolume(-1);
        assertEquals(0, player.getVolume()); // Clamps to 0
        assertEquals(0, player.getEffectiveVolume()); 
        
        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Clamps to 100
        assertEquals(100, player.getEffectiveVolume()); 
        
        player.setVolume(75);
        assertEquals(75, player.getVolume()); 
        assertEquals(75, player.getEffectiveVolume()); 
        
        player.mute();
        assertEquals(75, player.getVolume()); 
        assertEquals(0, player.getEffectiveVolume()); 
        
        player.setVolume(100);
        assertEquals(100, player.getVolume()); 
        assertEquals(0, player.getEffectiveVolume()); 
        
        player.unmute();
        assertEquals(100, player.getVolume()); 
        assertEquals(100, player.getEffectiveVolume()); 
        
        player.setVolume(50);
        assertEquals(50, player.getVolume()); 
        
        player.mute();
        assertEquals(50, player.getVolume()); 
        assertEquals(0, player.getEffectiveVolume()); 
        
        player.setVolume(100);
        assertEquals(100, player.getVolume()); 
        
        player.mute();
        assertEquals(100, player.getVolume()); 
        assertEquals(0, player.getEffectiveVolume()); 
        
        player.setVolume(75);
        assertEquals(75, player.getVolume()); 
        
        player.mute();
        assertEquals(75, player.getVolume()); 
        assertEquals(0, player.getEffectiveVolume()); 
        
        player.unmute();
        assertEquals(75, player.getVolume()); 
        assertEquals(75, player.getEffectiveVolume()); 
        
    }

    @Test
    void playlistCreation() {
        assertEquals(3, player.size());
        
        List<Main.MediaTrack> tracks = player.all();
        assertEquals(3, tracks.size());
        
        assertEquals(track1, player.getCurrentTrack());
        
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        
        assertTrue(player.next());
        assertEquals(track3, player.getCurrentTrack());
        
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        
        assertTrue(player.previous());
        assertEquals(track2, player.getCurrentTrack());
        
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void playlistAddTrack() {
        assertEquals(3, player.size());
        
        MediaTrack newTrack = new Main.MediaTrack("t4", "Fourth Track", 1800L);
        player.add(newTrack);
        
        assertEquals(4, player.size());
        
        assertTrue(player.next());
        assertTrue(player.next());
        assertTrue(player.next());
        
        assertTrue(player.next());
        assertEquals(newTrack, player.getCurrentTrack());
        
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }
}