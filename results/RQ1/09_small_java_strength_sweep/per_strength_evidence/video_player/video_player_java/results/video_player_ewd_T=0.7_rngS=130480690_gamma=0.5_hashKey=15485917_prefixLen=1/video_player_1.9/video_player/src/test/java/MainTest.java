import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());
    }

    @Test
    public void testNextAndPrevious() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        player.tick(1500);

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.Player.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(Main.Player.State.STOPPED, player.getState());

        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertNull(player.getCurrentTrack());
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();

        assertEquals(0, player.seek(-100));
        assertEquals(0, player.getPositionMs());

        assertEquals(1500, player.seek(1500));
        assertEquals(1500, player.getPositionMs());

        assertEquals(3000, player.seek(3000));
        assertEquals(3000, player.getPositionMs());

        assertEquals(3000, player.seek(3500));
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    }
}