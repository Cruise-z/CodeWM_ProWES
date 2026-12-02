import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndPause() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.tick(600L); // This should move to the next track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        assertEquals(1000L, player.getDurationMs());
        assertEquals(1000L, player.seek(1100L)); // Clamps to duration

        player.stop();
        player.next();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1500L, player.getDurationMs());

        player.previous();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000L, player.getDurationMs());
    }

    @Test
    public void testPlayerVolumeMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume level

        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Clamps to max 100

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamps to min 0

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was clamped to 0
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainMainDeterministicDemo() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}