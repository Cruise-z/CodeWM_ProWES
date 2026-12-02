import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testSeekAndBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        player.seek(-100); // Seek before start
        assertEquals(0, player.getPositionMs());

        player.seek(1500); // Seek past end
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNextAndPrevious() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        player.next();
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        player.next();
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Volume too high
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Volume too low
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
    }
}