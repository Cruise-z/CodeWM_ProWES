#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

class Game {
private:
    Ball& ball;
    Paddle& paddle;
    Brick& brick;
    Collision& collision;
    Score& score;

public:
    Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s);
    ~Game() = default;
    
    void run();
};

#endif // GAME_H