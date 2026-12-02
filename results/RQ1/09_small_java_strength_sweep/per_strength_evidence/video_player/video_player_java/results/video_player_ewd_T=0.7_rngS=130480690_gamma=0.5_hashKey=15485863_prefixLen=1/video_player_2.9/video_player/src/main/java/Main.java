import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks to the playlist
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        
        // Create a player with the playlist
        Player player = new Player(playlist);
        
        // Play the playlist
        player.play();
        
        // Advance the playback
        player.tick(500);
        
        // Stop the playback
        player.stop();
        
        // End of the main method; the program will terminate gracefully
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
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
            } else {
                throw new IndexOutOfBoundsException("Track index out of bounds");
            }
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
            this.volume = 100;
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
                state = State.PLAYING;
            }
        }

        void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        void stop() {
            state = State.STOPPED;
            currentIndex = -1;
            positionMs = 0L;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            } else {
                return 0L;
            }
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            } else {
                return null;
            }
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        boolean next() {
            if (currentIndex >= 0 && currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state == State.STOPPED) {
                    play();
                }
                return true;
            } else {
                stop();
                return false;
            }
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state == State.STOPPED) {
                    play();
                }
                return true;
            } else {
                stop();
                return false;
            }
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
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
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}