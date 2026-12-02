import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Create a playlist and add tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 6000);
        MediaTrack track3 = new MediaTrack("t3", "Demo Track 3", 7000);

        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        // Create a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickDrivenProgression() {
        player.play();
        player.tick(4000);
        assertEquals(4000, player.getPositionMs());

        player.tick(4000);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(6000);
        assertEquals(6000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(7000);
        assertEquals(7000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());

        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}