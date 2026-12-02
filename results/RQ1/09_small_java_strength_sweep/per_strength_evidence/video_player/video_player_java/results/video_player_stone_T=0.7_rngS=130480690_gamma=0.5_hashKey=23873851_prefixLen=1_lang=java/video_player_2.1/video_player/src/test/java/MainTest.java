import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Demo Track 2", 3000));

        // Initialize the player with the playlist
        player = new Main.Player(playlist);

        // Initialize the deterministic clock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        clock.advance(500);
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        clock.advance(1000);
        player.tick(1000);
        assertEquals(1500, player.getPositionMs());

        clock.advance(6000);
        player.tick(6000);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(2500);
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals("track2", player.getCurrentTrack().getTitle());
        assertEquals(1, player.getCurrentIndex());

        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals("track2", player.getCurrentTrack().getTitle());
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals("track1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getCurrentIndex());

        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals("track1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(101);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was previously set to 0
    }

    @Test
    public void testMainEntry() {
        // This test ensures that the main method runs without errors
        Main.main(new String[]{});
    }
}