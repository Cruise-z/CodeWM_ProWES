// Import JUnit5 libraries
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class MainTest {

    private MediaTrack track1;
    private MediaTrack track2;
    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "First Demo Track", 1000L);
        track2 = new MediaTrack("t2", "Second Demo Track", 2000L);

        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        
        player.tick(500L); // Play for 500ms
        assertEquals(500L, player.getPositionMs());
        
        player.pause();
        assertEquals(State.PAUSED, player.getState());
        
        player.stop();
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testTickClampingAndEndStop() {
        player.play();
        
        player.tick(1100L); // Play past the end
        assertEquals(State.STOPPED, player.getState());
        
        player.tick(1100L); // Play with player STOPPED
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        
        player.tick(500L); // Play for 500ms
        assertEquals(500L, player.getPositionMs());
        
        player.seek(1100L); // Seek too far ahead
        assertEquals(1000L, player.getPositionMs()); 
        
        player.tick(1L);   // Move to the next track
        assertEquals(State.STOPPED, player.getState());
        
        player.previous();// Go to the previous track
        assertEquals(State.PAUSED, player.getState());
        
        player.tick(1L);   // Play for 1 ms
        assertEquals(1L, player.getPositionMs());
        
        player.seek(-1L);  // Seek too far back
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testNextTrack() {
        player.currentPlayingIndex = 0;
        assertTrue(player.next());
        
        assertSame(track2, player.getCurrentTrack());
        
        assertFalse(player.next());
    }

    @Test
    public void testPrevTrack() {
        player.currentPlayingIndex = 0;
        assertFalse(player.previous());
        
        player.currentPlayingIndex = 1;
        assertTrue(player.previous());
        
        assertSame(track1, player.getCurrentTrack());
        
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControls() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(110); // Above maximum
        assertEquals(100, player.getVolume());

        player.setVolume(-1); // Below minimum
        assertEquals(0, player.getVolume());

        player.setVolume(75);    
        assertEquals(75, player.getEffectivelyVolume());

        player.mute();
        assertEquals(0, player.getEffectivelyVolume());

        player.setVolume(25);    
        player.mute();
        
        assertEquals(25, player.getVolume());  // Internal volume still saved
        assertEquals(0, player.getEffectivelyVolume());

        player.setVolume(5);    
        player.mute();
        
        assertEquals(5, player.getVolume());  // Internal volume still saved
        assertEquals(0, player.getEffectivelyVolume());

        player.unmute(); 
        assertEquals(5, player.getEffectivelyVolume());

        player.setVolume(1);    
        player.mute();
        
        assertEquals(1, player.getEffectivelyVolume());  // Internal volume still saved
        assertEquals(1, player.getEffectivelyVolume());

        player.setVolume(1);
    }

    @Test
    public void testMainEntryPointRunsClean() {
        assertDoesNotThrow(
                () -> Main.main(new String[0]),
            "Expected Main.main() to run clean without exceptions"
            ); 
        assertTrue(player.getState() == State.PAUSED || player.getState() == State.STOPPED,
                 "Player should be in PAUSED or STOPPED state after running Main.main()");
        
        assertEquals(1L, player.getCurrentIndex());
    }
}