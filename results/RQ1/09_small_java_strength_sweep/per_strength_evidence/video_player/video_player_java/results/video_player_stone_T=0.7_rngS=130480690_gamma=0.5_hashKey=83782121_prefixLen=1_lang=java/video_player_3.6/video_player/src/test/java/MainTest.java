import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Song One", 5000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Song Two", 7000);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStopStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(2500); // Advance 2.5 seconds
        assertEquals(2500L, player.getPositionMs());

        player.tick(2500); // Advance another 2.5 seconds
        assertEquals(5000L, player.getPositionMs());

        assertEquals(5000L, player.getDurationMs());
        assertEquals(5000L, player.getPositionMs()); // Should be clamped at durationMs

        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(5000L, player.getPositionMs()); // Should stay clamped at durationMs after stop
    }

    @Test
    public void testSeekClampBounds() {
        assertEquals(5000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());

        player.seek(-1L);
        assertEquals(0L, player.getPositionMs());

        player.seek(3000L);
        assertEquals(3000L, player.getPositionMs());

        player.seek(6000L);
        assertEquals(5000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigationBounds() {
        assertEquals(5000L, player.getTrackDuration(0));
        assertEquals(7000L, player.getTrackDuration(1));

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertEquals(5000L, player.getTrackDuration(player.getCurrentIndex()));
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Volume clamp to [0..100]
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(30); // Volume clamp to [0..100]
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertEquals(30, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(120); // Volume clamp to [0..100]
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(30); // Volume clamp to [0..100]
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.seek(5000); // Should be clamped at durationMs
        assertEquals(5000L, player.getPositionMs());
        assertEquals(5000L, player.getTrackDuration(player.getCurrentIndex()));
    }

    @Test
    public void testMainMethod() {
        Main.main(new String[]{});
    }

    private long getTrackDuration(int index) {
        Main.MediaTrack track = playlist.get(index);
        return track != null ? track.getDurationMs() : 0;
    }
}