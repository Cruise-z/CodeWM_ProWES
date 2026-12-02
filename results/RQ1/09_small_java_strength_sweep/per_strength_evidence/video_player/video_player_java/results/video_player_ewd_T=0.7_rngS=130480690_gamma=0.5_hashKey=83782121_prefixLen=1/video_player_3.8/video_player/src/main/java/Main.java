import java.util.ArrayList;
import java.util.List;

class Main {

    public static class MediaTrack {
        public final String id;
        public final String title;
        public final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }
    }

    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds for playlist size " + tracks.size());
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Advance delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static enum State {
        STOPPED, PLAYING, PAUSED
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.currentIndex = -1;  // Indicates no track is selected initially
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50;  // Default volume is 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex == -1) {
                if (!playlist.all().isEmpty()) {
                    currentIndex = 0;
                }
            } else {
                if (playlist.all().get(currentIndex).durationMs <= positionMs) {
                    stop();
                    currentIndex++;
                    play();
                }
            }
            if (currentIndex != -1 && state != State.PLAYING) {
                this.state = State.PLAYING;
                this.positionMs = Math.min(positionMs, playlist.all().get(currentIndex).durationMs); // Clamp position
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            if (currentIndex != -1) {
                this.positionMs = playlist.all().get(currentIndex).durationMs;
            }
            currentIndex = -1;  // Reset to indicate no track is selected
            this.state = State.STOPPED;
            this.positionMs = 0;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex == -1) {
                return 0;
            }
            return playlist.all().get(currentIndex).durationMs;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null;
            }
            return playlist.all().get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex == -1) {
                return positionMs;  // No current track to seek in
            }
            if (targetMs < 0) {
                this.positionMs = 0;
            } else {
                this.positionMs = Math.min(targetMs, playlist.all().get(currentIndex).durationMs); // Clamp position
            }
            return this.positionMs;
        }

        public boolean next() {
            if (currentIndex == -1 || currentIndex >= playlist.size() - 1) {
                stop();
                return false;
            } else {
                stop();
                currentIndex++;
                play();
                return true;
            }
        }

        public boolean previous() {
            if (currentIndex == -1 || currentIndex <= 0) {
                stop();
                return false;
            } else {
                stop();
                currentIndex--;
                play();
                return true;
            }
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Tick delta must be non-negative");
            }
            if (state == State.PLAYING) {
                this.positionMs += deltaMs;
                if (this.positionMs >= getDurationMs()) {
                    stop();
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                this.volume = 0;
            } else if (v > 100) {
                this.volume = 100;
            } else {
                this.volume = v;
            }
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            if (!muted) {
                this.muted = true;
            }
        }

        public void unmute() {
            if (muted) {
                this.muted = false;
            }
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Track 1", 10000); // 10s track
        MediaTrack track2 = new MediaTrack("2", "Track 2", 5000);  // 5s track

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        System.out.println("Initial State: " + player.getState());
        System.out.println("Initial Position: " + player.getPositionMs());

        player.tick(3000); // Advance 3 seconds
        System.out.println("After 3 seconds, State: " + player.getState());
        System.out.println("After 3 seconds, Position: " + player.getPositionMs());

        player.pause(); // Pause playback
        System.out.println("After pausing, State: " + player.getState());

        player.seek(5000); // Seek to 5 seconds
        System.out.println("After seek to 5s, Position: " + player.getPositionMs());

        player.next(); // Next track
        System.out.println("After going to next track, Current Track Title: " + player.getCurrentTrack().title);

        player.stop(); // Stop player
        System.out.println("After stopping, State: " + player.getState());
        System.out.println("After stopping, Current Track: " + player.getCurrentTrack());
        System.out.println("After stopping, Current Index: " + player.getCurrentIndex());

        System.exit(0); // Return cleanly
    }
}