#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

class Game {
public:
    Game();
    ~Game();
    
    void run();

private:
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;
};

#endif // GAME_H