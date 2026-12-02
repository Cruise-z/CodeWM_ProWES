import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMain() {
        // This test ensures that Main.main runs without exceptions, which is the primary contract
        Main.main(new String[] {});
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500 ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance another 600 ms, reaching EOF
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationWithBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        // Seek within the current track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek past the end of the current track
        player.seek(2000);
        assertEquals(1000, player.getPositionMs()); // Clamped to track duration

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2000, player.getDurationMs());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Ensure we handle boundary correctly when moving back from first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Check volume boundaries and effective volume calculation
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute check
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute check
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}