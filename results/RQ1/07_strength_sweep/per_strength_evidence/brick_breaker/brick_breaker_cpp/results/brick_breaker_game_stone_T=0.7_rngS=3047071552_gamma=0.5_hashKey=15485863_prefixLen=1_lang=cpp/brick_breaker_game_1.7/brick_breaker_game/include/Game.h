#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

class Game {
private:
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;

public:
    Game() = default;
    ~Game() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Game(const Game&) = delete;
    Game& operator=(const Game&) = delete;
    
    void run();
};

#endif // GAME_H