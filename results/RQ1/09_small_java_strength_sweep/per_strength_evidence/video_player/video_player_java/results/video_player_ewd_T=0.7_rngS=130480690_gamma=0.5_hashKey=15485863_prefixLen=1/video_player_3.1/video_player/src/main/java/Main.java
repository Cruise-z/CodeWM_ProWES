import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 2000);
        MediaTrack track3 = new MediaTrack("t3", "Demo Track 3", 1500);
        
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);
        
        // Create a player
        Player player = new Player(playlist);
        
        // Play the playlist
        player.play();
        
        // Advance the playback
        player.tick(500);
        
        // Seek to a specific position
        player.seek(1200);
        
        // Move to the next track
        player.next();
        
        // Pause the playback
        player.pause();
        
        // Resume the playback
        player.play();
        
        // Move to the previous track
        player.previous();
        
        // Stop the playback
        player.stop();
        
        // Change volume and check effective volume
        player.setVolume(50);
        player.mute();
        player.unmute();
        
        // Demonstrate end-of-track behavior
        player.tick(player.getDurationMs() + 1);
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs < 0 ? 0 : durationMs;
        }

        String getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new ArrayList<>();
        }

        void add(MediaTrack track) {
            tracks.add(track);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            throw new IndexOutOfBoundsException("Track index out of bounds");
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        DeterministicClock() {
            this.nowMs = 0L;
        }

        long now() {
            return nowMs;
        }

        void reset() {
            nowMs = 0L;
        }

        long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                MediaTrack currentTrack = playlist.get(currentIndex);
                if (currentTrack != null) {
                    if (positionMs == currentTrack.getDurationMs()) {
                        positionMs = 0L;
                    }
                    state = State.PLAYING;
                }
            }
        }

        void pause() {
            state = State.PAUSED;
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            currentIndex = -1;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                MediaTrack currentTrack = playlist.get(currentIndex);
                return currentTrack != null ? currentTrack.getDurationMs() : 0L;
            }
            return 0L;
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0 || targetMs > duration) {
                throw new IllegalArgumentException("Seek target out of track duration bounds");
            }
            positionMs = targetMs;
            return positionMs;
        }

        boolean next() {
            if (currentIndex >= 0 && currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            stop();
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            } else if (currentIndex == 0) {
                currentIndex = -1;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            stop();
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = positionMs + deltaMs;
                long duration = getDurationMs();
                if (newPosition > duration) {
                    positionMs = duration;
                    stop();
                } else {
                    positionMs = newPosition;
                }
            } else {
                throw new IllegalStateException("Player is not playing");
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
        }

        int getVolume() {
            return volume;
        }

        void mute() {
            muted = true;
        }

        void unmute() {
            muted = false;
        }

        boolean isMuted() {
            return muted;
        }

        int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }

        enum State {
            STOPPED,
            PLAYING,
            PAUSED
        }
    }
}