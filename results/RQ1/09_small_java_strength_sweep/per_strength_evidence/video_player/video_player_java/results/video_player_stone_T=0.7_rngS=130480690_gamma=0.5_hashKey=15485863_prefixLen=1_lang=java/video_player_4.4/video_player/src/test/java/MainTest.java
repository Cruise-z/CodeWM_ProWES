// src/test/java/MainTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;
    private MediaTrack track3;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
        track3 = new MediaTrack("t3", "Demo Track 3", 1500L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.play();
        assertEquals(Player.State.PLAYING, player.getState());

        player.tick(500L); // 500ms into the first track
        assertEquals(500L, player.getPositionMs());
        
        player.pause();
        assertEquals(Player.State.PAUSED, player.getState());
        
        player.tick(100L); // Time should not advance
        assertEquals(500L, player.getPositionMs());
        
        player.resume(); // resume method doesn't exist, so we play again
        assertEquals(Player.State.PLAYING, player.getState());
        
        player.tick(500L); // 1s total into the first track
        assertEquals(1000L, player.getPositionMs());
        
        player.stop(); // End of the first track, auto-stop
        assertEquals(Player.State.STOPPED, player.getState());
    }

    @Test
    public void testTickWithBounds() {
        player.play();
        
        player.tick(1100L); // Beyond the first track's length, auto-stop
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.seek(500L); // Seek to 0.5s of the first track
        assertEquals(500L, player.getPositionMs());

        player.tick(550L); // 0.1s after end, auto-stop
        assertEquals(Player.State.STOPPED, player.getState());
    }

    @Test
    public void testNextPrevious() {
        player.play();
        
        player.tick(1100L); // Move to the next track
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.next(); // Move to the next track manually
        assertEquals(Player.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        
        player.tick(1600L); // Move to the next track
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.previous(); // Move back to the previous track
        assertEquals(Player.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        
        player.previous(); // Move back to the first track
        assertEquals(Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.previous()); // Can't move back further
        assertEquals(Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        
        player.tick(1100L); // End of the first track, auto-stop
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.seek(-1L); // Seek to invalid position (clamps to 0)
        assertEquals(0L, player.getPositionMs());

        player.tick(500L); // 0.5s of the first track
        assertEquals(500L, player.getPositionMs());
        
        player.seek(1101L); // Seek to beyond end (clamps to max)
        assertEquals(1000L, player.getPositionMs());

        player.tick(5L); // End of the first track, auto-stop
        assertEquals(Player.State.STOPPED, player.getState());

        player.next(); // Move to the next track
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.tick(1601L); // Beyond the end of the second track (clamps to max)
        assertEquals(Player.State.STOPPED, player.getState());
        
        player.previous(); // Move back to the first track
        assertEquals(Player.State.STOPPED, player.getState());
    }

    @Test
    public void testInitialSetup() {
        assertEquals(0, player.getCurrentIndex());
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        
        MediaTrack track = player.getCurrentTrack();
        assertEquals(track1.getId(), track.getId());
        
        assertEquals(1000L, player.getDurationMs());
        
        player.stop(); // Initial state is stopped
        assertEquals(Player.State.STOPPED, player.getState());
    }
}