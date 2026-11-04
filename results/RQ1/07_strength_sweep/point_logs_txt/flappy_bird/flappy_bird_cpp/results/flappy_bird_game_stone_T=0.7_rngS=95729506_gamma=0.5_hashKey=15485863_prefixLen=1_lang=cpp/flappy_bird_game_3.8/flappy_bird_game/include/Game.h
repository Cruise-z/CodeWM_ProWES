#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

class Game {
private:
    Bird& bird;
    Pipe& pipe;
    Score& score;

public:
    Game(Bird& bird, Pipe& pipe, Score& score);
    void run();
};

#endif // GAME_H