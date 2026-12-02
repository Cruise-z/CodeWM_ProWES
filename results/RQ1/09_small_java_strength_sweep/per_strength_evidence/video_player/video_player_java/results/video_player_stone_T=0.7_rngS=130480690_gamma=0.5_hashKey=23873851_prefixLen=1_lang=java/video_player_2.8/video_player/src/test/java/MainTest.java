import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without errors
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick with some time should progress the position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not change the position while PAUSED
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Stop should reset position and set state to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek clamping to within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek clamping to lower bound
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek clamping to upper bound
        player.seek(5000);
        assertEquals(2000, player.getPositionMs());

        // Move to next track
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move to previous track when currentIndex is 0
        assertFalse(player.previous());
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);

        // Initial volume and mute state
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());

        // Mute should set effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Setting volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Setting volume below bounds
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Setting volume above bounds
        player.setVolume(110);
        assertEquals(100, player.getVolume());
    }
}