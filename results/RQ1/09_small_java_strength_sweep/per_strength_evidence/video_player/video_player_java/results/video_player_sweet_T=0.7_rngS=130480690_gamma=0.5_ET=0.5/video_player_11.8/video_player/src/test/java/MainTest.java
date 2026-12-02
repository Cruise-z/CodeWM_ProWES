import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private static final int DEFAULT_VOLUME = 50;
    private static final int MUTE_VOLUME = 0;    
    private static final int MIN_VOLUME = 0;
    private static final int MAX_VOLUME = 100;    
    private static final int SEEK_POSITION_WITHIN_DURATION = 500;
    private static final int SEEK_POSITION_OUTSIDE_DURATION = 2500;    
    private static final int TICK_DURATION_LESS_THAN_TRACK_DURATION = 200;
    private static final int TICK_DURATION_MORE_THAN_TRACK_DURATION = 2500;    

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    void setUp() {
        track1 = new Main.MediaTrack("track1", "Track 1", 1000);
        track2 = new Main.MediaTrack("track2", "Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testMainDemoWiring() {
        Main.main(new String[] {});
        // This test ensures that the main method initializes and interacts with the Player without errors.
    }

    @Test
    void testPlaybackStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(TICK_DURATION_LESS_THAN_TRACK_DURATION);
        assertEquals(TICK_DURATION_LESS_THAN_TRACK_DURATION, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.play();
        player.tick(TICK_DURATION_MORE_THAN_TRACK_DURATION);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(TICK_DURATION_MORE_THAN_TRACK_DURATION, player.getCurrentTrack().getDurationMs());
    }

    @Test
    void testSeekAndNavigationWithBounds() {
        player.play();

        // Seek within the current track
        player.seek(SEEK_POSITION_WITHIN_DURATION);
        assertEquals(SEEK_POSITION_WITHIN_DURATION, player.getPositionMs());

        // Seek outside the current track
        player.seek(SEEK_POSITION_OUTSIDE_DURATION);
        assertEquals(TICK_DURATION_MORE_THAN_TRACK_DURATION, player.getCurrentTrack().getDurationMs());
        assertEquals(TICK_DURATION_MORE_THAN_TRACK_DURATION, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(SEEK_POSITION_OUTSIDE_DURATION, player.getCurrentTrack().getDurationMs());
        assertEquals(0, player.getPositionMs());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(TICK_DURATION_MORE_THAN_TRACK_DURATION, player.getCurrentTrack().getDurationMs());
        assertEquals(0, player.getPositionMs());

        // Cannot move before the first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(TICK_DURATION_MORE_THAN_TRACK_DURATION, player.getCurrentTrack().getDurationMs());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControlWithBoundsMuteUnmute() {
        player.setVolume(DEFAULT_VOLUME);
        assertEquals(DEFAULT_VOLUME, player.getVolume());
        assertEquals(DEFAULT_VOLUME, player.getEffectiveVolume());

        player.setVolume(MAX_VOLUME);
        assertEquals(MAX_VOLUME, player.getVolume());
        assertEquals(MAX_VOLUME, player.getEffectiveVolume());

        player.setVolume(MUTE_VOLUME);
        assertEquals(MUTE_VOLUME, player.getVolume());
        assertEquals(MUTE_VOLUME, player.getEffectiveVolume());

        player.unmute();
        assertEquals(MUTE_VOLUME, player.getVolume());
        assertEquals(MUTE_VOLUME, player.getEffectiveVolume());

        player.mute();
        assertEquals(MUTE_VOLUME, player.getVolume());
        assertEquals(MUTE_VOLUME, player.getEffectiveVolume());

        player.setVolume(DEFAULT_VOLUME);
        player.mute();
        assertEquals(DEFAULT_VOLUME, player.getVolume());
        assertEquals(MUTE_VOLUME, player.getEffectiveVolume());

        player.unmute();
        assertEquals(DEFAULT_VOLUME, player.getVolume());
        assertEquals(DEFAULT_VOLUME, player.getEffectiveVolume());

        // Clamping the volume within the valid range 0..100
        player.setVolume(MIN_VOLUME - 1);  
        assertEquals(MIN_VOLUME, player.getVolume());
        assertEquals(MIN_VOLUME, player.getEffectiveVolume());

        player.setVolume(MAX_VOLUME + 1);  
        assertEquals(MAX_VOLUME, player.getVolume());
        assertEquals(MAX_VOLUME, player.getEffectiveVolume());
    }
}