// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "DemoTrack1", 1000));
        playlist.add(new MediaTrack("t2", "DemoTrack2", 2000));
        Player player = new Player(playlist);

        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        // Play the player, check if state and track position changes correctly
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals("t1", player.getCurrentTrack().id);

        // Advance the player position using tick
        player.tick(500);
        assertEquals(State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Advance the player position until it reaches end and stops automatically
        player.tick(1000000000);
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Still on the same track
        assertEquals(1000, player.getPositionMs()); // At track end position

        // Pause the player, check if state and track position changes correctly
        player.seek(0);
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Back at the start
        assertEquals(0, player.getPositionMs());

        // Pause the player, check if state and track position changes correctly after tick
        player.tick(1000000000);
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Still on the same track
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "DemoTrack1", 1000));
        playlist.add(new MediaTrack("t2", "DemoTrack2", 2000));
        Player player = new Player(playlist);

        // Initial check before any actions
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // By default, first track
        assertEquals(0, player.getCurrentIndex());

        // Seeking within track boundaries and beyond
        assertEquals(0, player.seek(0));
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Still on the same track

        assertEquals(1000, player.seek(1000));
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Still on the same track

        assertEquals(1000, player.seek(1000000000));
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Still on the same track

        // Navigation with next/previous
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t2", player.getCurrentTrack().id); // Should have navigated to the next track

        assertTrue(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().id); // Should have navigated to the previous track

        // Navigation at the edges (out of bounds checks)
        assertEquals(false, player.previous());

        assertTrue(player.next());
        assertTrue(player.next());
        assertEquals(false, player.next());
    }

    @Test
    void testVolumeControl() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "DemoTrack1", 1000));
        playlist.add(new MediaTrack("t2", "DemoTrack2", 2000));
        Player player = new Player(playlist);

        // Initial check before any actions
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume()); // Same if unmuted

        // Mute and unmute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective should go to 0 when muted

        // Change the volume while muted, effective volume must remain 0 when muted, actual value should change anyway
        player.setVolume(99);
        assertEquals(true, player.isMuted());
        assertEquals(99, player.getVolume());
        assertEquals(0, player.getEffectiveVolume()); 

        // Unmute, effective volume must equal set volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(99, player.getVolume());
        assertEquals(99, player.getEffectiveVolume()); 

        // Change the volume while playing, effective volume must update accordingly
        player.setVolume(105);
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getVolume()); // Must be clamped to 100 when setting
        assertEquals(100, player.getEffectiveVolume()); 

        // Change the volume while playing, effective volume must update accordingly
        player.setVolume(-5);
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getVolume()); 
        assertEquals(0, player.getEffectiveVolume()); 
    }

    @Test
    void testPlayerMainMethod() {
        // This test just ensures that running Main.main completes cleanly without exceptions.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }
}