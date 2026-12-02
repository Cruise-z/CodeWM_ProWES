import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "DemoTrack1", 1000L);
        track2 = new Main.MediaTrack("t2", "DemoTrack2", 2000L);
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseAndStop() {
        assertEquals(Main.State.STOPPED, player.getState());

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
    void testTickProgression() {
        player.play();
        player.tick(300L);
        assertEquals(300L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(800L); // should stop at the end of the current track
        assertEquals(1000L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs()); // should move to next track
        assertEquals(0L, player.getPositionMs());
        assertTrue(player.isStoppedOrPaused());

        player.tick(2000L); // should remain at the second track end
        assertEquals(2000L, player.getPositionMs());
        assertTrue(player.isStoppedOrPaused());
        assertTrue(player.isStoppedOrFinished());
    }

    @Test
    void testSeekWithBounds() {
        player.tick(300L); // Simulate playing for 300 milliseconds
        player.seek(250L); // Valid seek
        assertEquals(250L, player.getPositionMs());
        assertFalse(player.isStoppedOrFinished());

        player.tick(750L); // Reach the end of the current track
        assertTrue(player.isStoppedOrFinished());

        player.tick(2000L); // Ensure on the second track
        player.seek(-1); // Under the lower bounds
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isStoppedOrFinished());

        player.tick(2000L); // Ensure on the second track
        player.seek(3000L); // Above the upper bounds
        assertEquals(2000L, player.getPositionMs());
        assertTrue(player.isStoppedOrFinished());
    }

    @Test
    void testNavigationBounds() {
        assertFalse(player.isStoppedOrFinished());

        assertTrue(player.next()); // Move to track 2
        assertFalse(player.isStoppedOrFinished());

        assertFalse(player.next()); // No next track
        assertTrue(player.isStoppedOrFinished());

        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.isStoppedOrFinished());

        assertFalse(player.previous()); // No previous track
        assertTrue(player.isStoppedOrFinished());
        assertTrue(player.isStoppedOrFinished());
    }

    @Test
    void testVolumeAndMute() {
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(-1); // Volume under bounds
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(120); // Volume above bounds
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    private boolean isStoppedOrFinished() {
        return player.getState() == Main.State.STOPPED;
    }

    private boolean isStoppedOrPaused() {
        return player.getState() == Main.State.STOPPED || player.getState() == Main.State.PAUSED;
    }
}