// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));
        Player player = new Player(playlist);

        // Initial state check
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play the first track
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals("Demo Track", player.getCurrentTrack().getTitle());

        // Advance the player 500ms
        player.tick(500);
        assertEquals(State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Automatically stop if reached the end of the track
        player.tick(1000);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Play the next track
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("Second Track", player.getCurrentTrack().getTitle());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play and pause the second track
        player.play();
        assertEquals(State.PLAYING, player.getState());
        player.tick(100);
        assertEquals(State.PLAYING, player.getState());
        assertEquals(100, player.getPositionMs());
        player.pause();
        assertEquals(State.PAUSED, player.getState());
        assertEquals(100, player.getPositionMs());
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));
        Player player = new Player(playlist);
        player.play();

        // Seek within track
        assertEquals(0, player.seek(500));
        assertEquals(State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Attempt to seek past end of track
        assertEquals(1000, player.seek(1200));
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Go to the next track
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("Second Track", player.getCurrentTrack().getTitle());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("Demo Track", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to go previous beyond the start of playlist
        assertFalse(player.previous());

        // Attempt to go next beyond the end of playlist
        assertTrue(player.next());
        assertTrue(player.next());
        assertEquals("Third Track", player.getCurrentTrack().getTitle());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));
        Player player = new Player(playlist);
        assertEquals(50, player.getVolume()); // Initial volume
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Effective volume when unmuted

        // Mute and unmute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is 0 when muted
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Effective volume returns to volume when unmuted

        // Change volume within range
        assertEquals(100, player.setVolume(120));
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        assertEquals(0, player.setVolume(-5));
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    void testDemoWiringInMainMethod() {
        // This test checks the overall behavior wired in Main.main()
        // Since the main method runs a demo, we need to verify its output through player state and actions
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));
        Player player = new Player(playlist);
        Main.main(new String[0]);

        // Verify initial and expected state after demo execution
        assertEquals(State.STOPPED, player.getState());
        assertEquals("Second Track", player.getCurrentTrack().getTitle());
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Second Track", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(false, player.isMuted());
        assertEquals(false, player.isMuted());
    }
}