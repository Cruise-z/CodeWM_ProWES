
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize default playlist with media tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 4000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 6000));

        // Initialize player with the above playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());

        player.tick(2500);
        assertEquals(4000L, player.getPositionMs()); // Reached the end of first track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        player.play();
        player.seek(6000); // Outside duration bound, clamps to track duration
        assertEquals(4000L, player.getPositionMs());

        assertTrue(player.next()); // Move to track 2
        assertEquals(6000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous after stopped at the first track
        assertEquals(6000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        player.setVolume(60);
        assertEquals(60, player.getVolume());

        player.setVolume(110); // Outside valid volume range, clamps to 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Outside valid volume range, clamps to 0
        assertEquals(0, player.getVolume());

        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}