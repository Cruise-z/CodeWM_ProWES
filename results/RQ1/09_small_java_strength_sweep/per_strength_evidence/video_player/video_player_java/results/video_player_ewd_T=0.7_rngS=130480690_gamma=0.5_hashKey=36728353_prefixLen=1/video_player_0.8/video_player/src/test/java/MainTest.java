import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs()); // Position should not change in paused state

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(2000);
        assertEquals(3000, player.getPositionMs()); // Reached end of track

        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after end of track
    }

    @Test
    public void testSeekNavigation() {
        player.play();
        player.tick(2000);

        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(4000); // Beyond track duration
        assertEquals(3000, player.getPositionMs()); // Clamped to end of track

        player.seek(-1000); // Below zero
        assertEquals(0, player.getPositionMs()); // Clamped to start of track

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(101); // Above max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Below min
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(30, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // Ensure that main does not throw exceptions and returns cleanly
    }
}