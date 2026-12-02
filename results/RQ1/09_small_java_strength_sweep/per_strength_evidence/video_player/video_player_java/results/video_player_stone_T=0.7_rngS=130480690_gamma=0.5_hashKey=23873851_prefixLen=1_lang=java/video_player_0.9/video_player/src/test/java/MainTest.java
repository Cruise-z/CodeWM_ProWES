import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDeterministicDemo() {
        // This test ensures that Main.main runs deterministically without IO or exits
        Main.main(new String[0]);
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick clamps position at duration
        player.tick(1501);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Position resets on stop
        player.play();
        player.tick(1000);
        player.stop();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);

        // Seek clamps to [0, duration]
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Next moves to next track and resets position
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous moves to previous track and resets position
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot move beyond playlist bounds
        assertFalse(player.previous());
        assertFalse(player.next());
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Volume clamps to [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}