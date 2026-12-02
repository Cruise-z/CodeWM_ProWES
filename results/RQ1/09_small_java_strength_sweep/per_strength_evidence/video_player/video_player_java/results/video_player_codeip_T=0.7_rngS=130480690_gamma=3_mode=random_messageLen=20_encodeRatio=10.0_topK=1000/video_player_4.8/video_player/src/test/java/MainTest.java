// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));

        Player player = new Player(playlist);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getDurationMs());

        // Play the first track
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Advance the player 500ms
        player.tick(500);
        assertEquals(State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Automatically stop if reached the end of the track
        player.tick(1000);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Pause does nothing if already stopped
        player.pause();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Play the next track
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(800, player.getDurationMs());

        // Play the next next track
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1200, player.getDurationMs());

        // Cannot move next when at the end of the list
        assertFalse(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1200, player.getDurationMs());

        // Play the previous track
        assertTrue(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(800, player.getDurationMs());

        // Play the previous previous track
        assertTrue(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Cannot move previous when at the beginning of the list
        assertFalse(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
    }

    @Test
    void testSeekAndClamping() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));

        Player player = new Player(playlist);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Play the first track
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Attempt to seek past end of track
        assertEquals(1000, player.seek(1100));
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Attempt to seek below beginning of track
        assertEquals(0, player.seek(-500));
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Successful seek
        assertEquals(500, player.seek(500));
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Advance the player 700ms
        player.tick(700);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
    }

    @Test
    void testVolumeControlAndMuting() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));

        Player player = new Player(playlist);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Effective volume when unmuted

        // Mute volume
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume when muted

        // Un-mute volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Effective volume when unmuted

        // Attempt to set volume too high, clamp to 100%
        assertEquals(100, player.setVolume(120));
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume()); // Effective volume when unmuted

        // Attempt to set volume too low, clamp to 0%
        assertEquals(0, player.setVolume(-5));
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume when unmuted

        // Successful setting volume within range
        assertEquals(30, player.setVolume(30));
        assertEquals(30, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(30, player.getEffectiveVolume()); // Effective volume when unmuted
    }

    @Test
    void testPlaylistNavigation() {
        Playlist playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new MediaTrack("t2", "Second Track", 800));
        playlist.add(new MediaTrack("t3", "Third Track", 1200));

        Player player = new Player(playlist);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Play the second track
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(800, player.getDurationMs());

        // Play the third track
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1200, player.getDurationMs());

        // Cannot move next when at the end of the list
        assertFalse(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1200, player.getDurationMs());

        // Play the previous track
        assertTrue(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(800, player.getDurationMs());

        // Play the previous previous track
        assertTrue(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Cannot move previous when at the beginning of the list
        assertFalse(player.previous());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
    }

}