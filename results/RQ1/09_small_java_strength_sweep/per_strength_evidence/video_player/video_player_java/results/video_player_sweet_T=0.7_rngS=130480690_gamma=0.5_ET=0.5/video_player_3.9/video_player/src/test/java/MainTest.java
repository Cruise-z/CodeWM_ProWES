import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDeterministicDemo() {
        // This test ensures that Main.main runs without side effects and returns cleanly
        Main.main(new String[]{});
        // Since Main.main does not modify global state or perform IO, we simply assert it runs without exceptions
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Clamps position at duration bound
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Moves to next track and stops at end-of-track
        player.tick(1); // This should cause a transition to the next track and auto-stop
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex()); // Current index resets
        assertEquals(0, player.getPositionMs()); // Position resets
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek within bounds clamps position
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());
        player.seek(2500);
        assertEquals(2000, player.getPositionMs()); // Clamps to track duration

        // Next and previous navigate correctly
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets when changing tracks
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets when changing tracks

        // Navigation bounds checked
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex()); // Stays in last track
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Volume is initially 50 and un-muted
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Volume clamps between 0 and 100
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Muted state overrides volume settings
        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}