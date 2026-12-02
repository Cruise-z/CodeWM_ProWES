import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicOperations() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Play operation
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick operation
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Seek operation
        player.seek(750);
        assertEquals(750L, player.getPositionMs());

        // Seek past end of track
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // End of playlist navigation
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Volume up and down
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(25, player.getEffectiveVolume());

        // Mute operation
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute operation
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());
    }

    @Test
    void testPlayerEdgeCases() {
        Main.Playlist playlist = new Main.Playlist();

        Main.Player player = new Main.Player(playlist);

        // No tracks
        assertEquals(Main.State.STOPPED, player.getState());
        assertFalse(player.next());
        assertFalse(player.previous());
        player.play();
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());

        // Adding a track
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Play with no position
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek negative
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Seek past track
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Position after end
        player.play();
        player.tick(500);
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Mute with volume 0
        player.setVolume(0);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}