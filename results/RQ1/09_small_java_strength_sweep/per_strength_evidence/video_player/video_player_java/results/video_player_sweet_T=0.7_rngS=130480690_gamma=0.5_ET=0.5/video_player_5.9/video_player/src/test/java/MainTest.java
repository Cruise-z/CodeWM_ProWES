import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMain() {
        // This test ensures that Main.main runs without exceptions and returns cleanly
        Main.main(new String[] {});
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Reach the end of the track
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Seek to 0 and verify clamping
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek to the end and verify clamping and stopping
        player.seek(2500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs());

        // Navigate to the next track and verify index and state reset
        assertFalse(player.next());

        // Navigate back to the previous track and verify index and state reset
        assertFalse(player.previous());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Increase volume above max and verify clamping
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Decrease volume below min and verify clamping
        player.setVolume(-20);
        assertEquals(0, player.getVolume());

        // Mute player and verify effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and verify effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Still zero because setVolume was called previously
    }
}