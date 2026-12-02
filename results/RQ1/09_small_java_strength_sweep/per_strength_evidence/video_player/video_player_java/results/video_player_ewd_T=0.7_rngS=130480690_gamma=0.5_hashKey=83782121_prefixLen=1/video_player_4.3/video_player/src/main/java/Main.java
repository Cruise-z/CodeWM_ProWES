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
            tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            tracks.add(t);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException();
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
            nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Advance value must be non-negative");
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

        public Player(Playlist pl) {
            if (pl == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            playlist = pl;
            currentIndex = -1;  // No current track initially
            state = State.STOPPED;
            positionMs = 0;
            volume = 50;  // Default volume is 50%
            muted = false;
        }

        public State getState() {
            return state;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex == -1) {
                return null;
            }
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public int getVolume() {
            return volume;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }

        public boolean isMuted() {
            return muted;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack == null ? 0 : currentTrack.durationMs;
        }

        public void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex != -1) {
                state = State.PLAYING;
            } else {
                stop();
            }
        }

        public void stop() {
            state = State.STOPPED;
            currentIndex = -1;  // Reset track index
            positionMs = 0;
        }

        public void pause() {
            if (currentIndex != -1) {
                state = State.PAUSED;
            } else {
                stop();
            }
        }

        public void seek(long targetMs) {
            if (currentIndex != -1) {
                MediaTrack currentTrack = playlist.get(currentIndex);
                if (targetMs < 0) {
                    positionMs = 0;
                } else if (targetMs > currentTrack.durationMs) {
                    positionMs = currentTrack.durationMs;
                } else {
                    positionMs = targetMs;
                }
            } else {
                stop();
            }
            if (state == State.PLAYING) {
                stop();
            }
            state = State.PAUSED;  // Pause after seek to allow manual resume
        }

        public boolean next() {
            if (currentIndex != -1 && currentIndex + 1 < playlist.size()) {
                currentIndex++;
                resetTrackState();
                return true;
            } else {
                stop();
                return false;
            }
        }

        public boolean previous() {
            if (currentIndex != -1 && currentIndex - 1 >= 0) {
                currentIndex--;
                resetTrackState();
                return true;
            } else {
                stop();
                return false;
            }
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Delta must be non-negative");
            }
            if (currentIndex != -1 && state == State.PLAYING) {
                MediaTrack currentTrack = playlist.get(currentIndex);
                if (positionMs + deltaMs <= currentTrack.durationMs) {
                    positionMs += deltaMs;
                } else {
                    stop();  // Auto-stop at end of track
                }
            } else {
                stop();
            }
        }

        public void setVolume(int v) {
            if (v < 0 || v > 100) {
                throw new IllegalArgumentException("Volume must be [0..100]");
            }
            volume = v;
        }

        public void mute() {
            muted = true;
        }

        public void unmute() {
            muted = false;
        }

        private void resetTrackState() {
            state = State.PAUSED;  // Pause on next/previous to allow manual resume
            positionMs = 0;
        }
    }

    public static void main(String[] args) {
        Playlist pl = new Playlist();
        MediaTrack track1 = new MediaTrack("track001", "Track 1", 10000); // 10 sec
        MediaTrack track2 = new MediaTrack("track002", "Track 2", 15000); // 15 sec
        MediaTrack track3 = new MediaTrack("track003", "Track 3", 5000); // 5 sec
        pl.add(track1);
        pl.add(track2);
        pl.add(track3);

        Player player = new Player(pl);
        System.out.println(player.getState());

        player.play();
        System.out.println(player.getCurrentTrack().title);

        DeterministicClock clock = new DeterministicClock();
        System.out.println(player.getCurrentIndex());

        System.out.println(player.getState());
        System.out.println(player.getCurrentTrack().title);

        System.out.println(player.tick(5000));
        System.out.println(player.tick(5000));
        System.out.println(player.tick(5000));

        System.out.println(player.seek(12500));
        System.out.println(player.tick(2500));

        System.out.println(player.next());
        System.out.println(player.tick(5000));

        System.out.println(player.previous());
        System.out.println(player.tick(5000));

        System.out.println(player.stop());
        System.out.println(player.tick(5000));

        System.out.println(player.setVolume(123));   // Should fail, volume out of range
        System.out.println(player.setVolume(123));

    }
}