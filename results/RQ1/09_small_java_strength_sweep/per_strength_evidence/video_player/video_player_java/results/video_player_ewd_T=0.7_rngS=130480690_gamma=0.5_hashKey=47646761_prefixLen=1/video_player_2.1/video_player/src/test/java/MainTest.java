
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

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
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);
        player.play();

        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Clamped to duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(1500);
        assertEquals(1000L, player.getPositionMs()); // Clamped to duration

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());

        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());

        assertFalse(player.previous()); // At the start of the playlist
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next()); // At the end of the playlist
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeAndMuteControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume()); // Default volume

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Clamped to max

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to min

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is 0 when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume remains 0 after unmute

        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume()); // Effective volume equals volume when not muted
    }
}