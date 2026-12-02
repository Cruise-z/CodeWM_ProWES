
import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks;
        private final List<MediaTrack> allTracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
            this.allTracks = List.copyOf(tracks); // Immutable copy of the tracks
        }

        public void add(MediaTrack t) {
            if (t == null) {
                throw new IllegalArgumentException("Track must not be null");
            }
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of range: " + idx);
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return allTracks; // Return the immutable copy of the tracks
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0L;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta time must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private final State STOPPED = State.STOPPED;
        private final State PLAYING = State.PLAYING;
        private final State PAUSED = State.PAUSED;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new IllegalArgumentException("Playlist must not be null");
            }
            this.playlist = playlist;
            this.currentIndex = -1; // -1 indicates no track currently selected
            this.state = STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1 || currentIndex >= playlist.size()) {
                return; // Cannot play if no valid track is selected
            }
            state = PLAYING;
            // Start playing from current position or resume from paused position
        }

        public void pause() {
            if (state != PLAYING) {
                return; // Only can pause if player is in PLAYING state
            }
            state = PAUSED;
            // Pause playback at the current position
        }

        public void stop() {
            state = STOPPED;
            positionMs = 0L; // Reset position to start of the track
            // Stop playback completely
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1 || currentIndex >= playlist.size()) {
                return 0L; // Return 0 if no valid track is selected
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            return currentTrack.getDurationMs();
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1 || currentIndex >= playlist.size()) {
                return null; // Return null if no valid track is selected
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (targetMs < 0) {
                targetMs = 0L; // Clamp seek position to minimum if below zero
            }
            long maxPositionMs = getDurationMs();
            if (targetMs > maxPositionMs) {
                targetMs = maxPositionMs; // Clamp seek position to maximum track duration
            }
            if (maxPositionMs == 0L) {
                targetMs = 0L; // If no valid track, keep at position 0
            }
            positionMs = targetMs;
            if (state == STOPPED) {
                state = PAUSED;
            }
            // Seek to specified position within the current track's duration
            // If stopped or at track end, remain at the new position with state set to PAUSED
            return targetMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L; // Reset to new track's start position
                state = STOPPED;
                return true;
            }
            // If last track, cannot go further, remain on last track and return false
            state = STOPPED;
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L; // Reset to new track's start position
                state = STOPPED;
                return true;
            }
            // If first track, cannot go back, remain on the same track and return false
            state = STOPPED;
            return false;
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Time delta must be non-negative");
            }
            if (state != PLAYING || currentIndex >= playlist.size()) {
                return; // Only tick when in PLAYING mode
            }
            MediaTrack currentTrack = playlist.get(currentIndex);
            long maxPositionMs = currentTrack.getDurationMs();

            if ((positionMs + deltaMs) >= maxPositionMs) {
                positionMs = maxPositionMs;
                state = STOPPED;
                // Automatically STOP at the end of the track if current tick exceeds duration
            } else {
                positionMs += deltaMs;
                // Advance playback position by the specified delta time
            }
            // If STOP is triggered, ensure playback position is set to max track duration
        }

        public void setVolume(int v) {
            if (v < 0) {
                v = 0; // Clamp volume to minimum if below zero
            }
            if (v > 100) {
                v = 100; // Clamp volume to maximum of 100 if above limit
            }
            volume = v; // Apply clamped volume value
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            muted = true;
        }

        public void unmute() {
            muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            if (isMuted()) {
                return 0; // When muted, effective volume is always zero
            }
            return volume; // Return the current unadjusted volume
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack demoTrack1 = new MediaTrack("t1", "Demo 1", 5000);
        MediaTrack demoTrack2 = new MediaTrack("t2", "Demo 2", 6000);
        MediaTrack demoTrack3 = new MediaTrack("t3", "Demo 3", 7000);

        playlist.add(demoTrack1);
        playlist.add(demoTrack2);
        playlist.add(demoTrack3);

        Player player = new Player(playlist);

        System.out.println("Current track index before play: " + player.getCurrentIndex());
        System.out.println("Current track title before play: " + player.getCurrentTrack().getTitle());

        player.play();
        System.out.println("State after play: " + player.getState());
        System.out.println("Current track index after play: " + player.getCurrentIndex());

        DeterministicClock clock = new DeterministicClock();
        clock.advance(2000);
        System.out.println("Advancing clock to simulate elapsed time: " + clock.now());
        System.out.println("Current track position: " + player.getPositionMs());

        player.tick(2000);
        System.out.println("State after tick(2000): " + player.getState());
        System.out.println("Current track position: " + player.getPositionMs());

        player.seek(4000);
        System.out.println("State after seek(4000): " + player.getState());
        System.out.println("Current track position: " + player.getPositionMs());

        player.pause();
        System.out.println("State after pause: " + player.getState());
        System.out.println("Current track position: " + player.getPositionMs());

        clock.advance(1000);
        System.out.println("Advancing clock to simulate elapsed time when paused: " + clock.now());
        System.out.println("Current track position: " + player.getPositionMs());

        player.tick(1000);
        System.out.println("State after tick(1000) paused: " + player.getState());
        System.out.println("Current track position: " + player.getPositionMs());

        player.play();
        System.out.println("State after play: " + player.getState());
        System.out.println("Current track position: " + player.getPositionMs());

        clock.advance(4000);
        System.out.println("Advancing clock to simulate elapsed time until end: " + clock.now());
        System.out.println("Current track position: " + player.getPositionMs());

        player.tick(4000);
        System.out.println("State after tick(4000) until end: " + player.getState());
        System.out.println("Current track position: " + player.getPositionMs());

        boolean successNext = player.next();
        System.out.println("Attempt next(): " + successNext + ", current index: " + player.getCurrentIndex()
                + ", current track title: " + player.getCurrentTrack().getTitle());

        successNext = player.next();
        System.out.println("Attempt next(): " + successNext + ", current index: " + player.getCurrentIndex()
                + ", current track title: " + player.getCurrentTrack().getTitle());

        boolean successPrev = player.previous();
        System.out.println("Attempt previous(): " + successPrev + ", current index: " + player.getCurrentIndex()
                + ", current track title: " + player.getCurrentTrack().getTitle());

        successPrev = player.previous();
        System.out.println("Attempt previous(): " + successPrev + ", current index: " + player.getCurrentIndex()
                + ", current track title: " + player.getCurrentTrack().getTitle());

        successPrev = player.previous();
        System.out.println("Attempt previous(): " + successPrev + ", current index: " + player.getCurrentIndex()
                + ", current track title: " + player.getCurrentTrack().getTitle());

        player.setVolume(75);
        System.out.println("Set volume to 75, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.setVolume(0);
        System.out.println("Set volume to 0, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.setVolume(100);
        System.out.println("Set volume to 100, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.setVolume(150);
        System.out.println("Set volume above maximum, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.setVolume(-10);
        System.out.println("Set volume below zero, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.mute();
        System.out.println("After muting, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.setVolume(75);
        System.out.println("Set volume above zero when muted, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        player.unmute();
        System.out.println("After un-muting, effective volume: " + player.getEffectiveVolume());
        System.out.println("Is muted: " + player.isMuted());

        System.out.println("Final state after demo: " + player.getState());
    }
}