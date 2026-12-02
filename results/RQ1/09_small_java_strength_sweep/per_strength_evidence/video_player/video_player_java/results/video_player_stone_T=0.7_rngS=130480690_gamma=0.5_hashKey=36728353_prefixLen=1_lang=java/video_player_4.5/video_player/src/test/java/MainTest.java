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
        assertTrue(player.getState() == Main.State.STOPPED);
        
        player.play();
        assertTrue(player.getState() == Main.State.PLAYING);

        player.pause();
        assertTrue(player.getState() == Main.State.PAUSED);

        player.stop();
        assertTrue(player.getState() == Main.State.STOPPED);
    }

    @Test
    void testTickDrivenProgression() {
        assertTrue(player.getState() == Main.State.STOPPED);
        
        player.play();
        assertTrue(player.getState() == Main.State.PLAYING);

        player.tick(200L);
        assertEquals(200L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(800L);
        assertTrue(player.getPositionMs() == 1000L); // Reached end of track1
    }

    @Test
    void testSeekBounds() {
        assertTrue(player.getState() == Main.State.STOPPED);
        
        player.play();
        assertTrue(player.getState() == Main.State.PLAYING);

        long seekTo = 500L;
        long positionAfterSeek = player.seek(seekTo);
        assertTrue(positionAfterSeek == seekTo);

        long seekTooLow = -100L;
        positionAfterSeek = player.seek(seekTooLow);
        assertTrue(positionAfterSeek == 0L); 

        long seekTooHigh = 5000L;
        positionAfterSeek = player.seek(seekTooHigh);
        assertTrue(positionAfterSeek == 1000L); // Duration of track1
    }

    @Test
    void testNextPreviousNavigationBounds() {
        assertTrue(player.getState() == Main.State.STOPPED);
        
        assertTrue(player.next()); // Move to track2
        assertTrue(player.getCurrentIndex() == 1);
        
        assertFalse(player.next()); // No next track
        assertTrue(player.getCurrentIndex() == 1); 

        assertTrue(player.previous()); // Move to track1
        assertTrue(player.getCurrentIndex() == 0);

        assertFalse(player.previous()); // No previous track
        assertTrue(player.getCurrentIndex() == 0);
    }

    @Test
    void testVolumeAndMuteRules() {
        assertTrue(player.getState() == Main.State.STOPPED);
        
        int initialVolume = player.getVolume();
        assertTrue(initialVolume == 50);

        int newVolume = 75;
        player.setVolume(newVolume);
        assertTrue(player.getVolume() == newVolume);

        int overMaxVolume = 120;
        player.setVolume(overMaxVolume);
        assertTrue(player.getVolume() == 100);

        int underMinVolume = -20;
        player.setVolume(underMinVolume);
        assertTrue(player.getVolume() == 0);

        assertFalse(player.isMuted());
        assertTrue(player.getEffectiveVolume() == newVolume);

        player.mute();
        assertTrue(player.isMuted());
        assertTrue(player.getEffectiveVolume() == 0);

        player.unmute();
        assertFalse(player.isMuted());
        assertTrue(player.getEffectiveVolume() == newVolume);

    }

    @Test
    void testPlaylistAndMediaTrack() {
        assertTrue(playlist.size() == 2);
        
        assertTrue(playlist.get(0) == track1);
        assertTrue(playlist.get(1) == track2);

        Exception exception = assertThrows(
                IndexOutOfBoundsException.class, 
                () -> playlist.get(2)
        );

        assertTrue(playlist.get(0) != track2);
        
        List<Main.MediaTrack> tracksCopy = playlist.all();
        assertTrue(tracksCopy.equals(playlist.all()));
    }
}