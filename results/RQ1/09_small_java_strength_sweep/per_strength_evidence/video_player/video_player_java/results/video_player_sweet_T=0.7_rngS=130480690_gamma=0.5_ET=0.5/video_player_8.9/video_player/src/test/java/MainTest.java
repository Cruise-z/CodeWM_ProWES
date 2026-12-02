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
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Seek to 500 ms
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek outside bounds clamps to 0 ms
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek outside bounds clamps to 1000 ms, which is the end of the track
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Move to the next track, which should be stopped
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track, which should be stopped
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Check volume initially set to 50
        assertEquals(50, player.getVolume());

        // Increase volume above max (clipped at 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Decrease volume below min (clipped at 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute player, effective volume becomes 0
        player.unmute(); // Ensure we start unmuted
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Mute player, effective volume becomes 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume returns to actual volume set (75)
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}