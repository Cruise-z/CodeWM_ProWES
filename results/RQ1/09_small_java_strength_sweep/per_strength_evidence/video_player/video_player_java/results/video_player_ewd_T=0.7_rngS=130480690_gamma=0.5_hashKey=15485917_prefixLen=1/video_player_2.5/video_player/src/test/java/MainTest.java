import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 30000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 45000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(15000);
        assertEquals(15000, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        player.tick(20000);
        assertEquals(30000, player.getPositionMs()); // Clamps at end of track 1
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 30000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();

        long newPosition = player.seek(15000);
        assertEquals(15000, newPosition);
        assertEquals(15000, player.getPositionMs());

        newPosition = player.seek(-1000);
        assertEquals(0, newPosition);
        assertEquals(0, player.getPositionMs());

        newPosition = player.seek(35000);
        assertEquals(30000, newPosition);
        assertEquals(30000, player.getPositionMs()); // Clamps at end of track 1
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 30000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 45000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertFalse(player.previous()); // Can't go previous from initial state
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped after next
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        player.previous();
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped after previous
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 30000);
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

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}