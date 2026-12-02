
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 42000)); // 42 seconds
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 60000)); // 60 seconds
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
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(5000); // 5 seconds
        assertEquals(5000, player.getPositionMs());

        player.tick(60000); // 60 seconds
        assertEquals(42000, player.getPositionMs()); // Bound to track duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        player.play();
        player.seek(60000); // 1 minute
        assertEquals(42000, player.getPositionMs()); // Bound to track duration

        assertTrue(player.next());
        assertEquals(60000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(42000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Cannot go previous
        assertFalse(player.next()); // Cannot go next as the above previous resets the index

        player.setVolume(60);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(60);
        assertEquals(60, player.getVolume());

        player.setVolume(150); // Bound to max volume 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Bound to min volume 0
        assertEquals(0, player.getVolume());

        player.setVolume(60);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testBoundaryConditionsWithSingleTrack() {
        Main.Playlist singleTrackPlaylist = new Main.Playlist();
        singleTrackPlaylist.add(new Main.MediaTrack("track1", "Single Track", 42000)); // 42 seconds
        Main.Player singleTrackPlayer = new Main.Player(singleTrackPlaylist);

        singleTrackPlayer.play();
        singleTrackPlayer.tick(60000); // 60 seconds
        assertEquals(42000, singleTrackPlayer.getPositionMs()); // Bound to track duration
        assertEquals(Main.State.STOPPED, singleTrackPlayer.getState());
    }

    @Test
    public void testBoundaryConditionsWithEmptyPlaylist() {
        Main.Playlist emptyPlaylist = new Main.Playlist();
        Main.Player emptyPlaylistPlayer = new Main.Player(emptyPlaylist);

        emptyPlaylistPlayer.play();
        assertEquals(Main.State.STOPPED, emptyPlaylistPlayer.getState());

        emptyPlaylistPlayer.seek(60000); // 60 seconds
        assertEquals(0, emptyPlaylistPlayer.getPositionMs());

        assertFalse(emptyPlaylistPlayer.next());
        assertFalse(emptyPlaylistPlayer.previous());
    }
}