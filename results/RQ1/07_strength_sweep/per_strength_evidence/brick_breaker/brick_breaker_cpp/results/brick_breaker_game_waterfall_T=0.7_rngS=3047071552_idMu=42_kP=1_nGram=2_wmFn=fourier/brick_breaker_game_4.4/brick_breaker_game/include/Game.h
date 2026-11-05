#ifndef GAME_H
#define GAME_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <vector>
#include <memory>

class Game {
private:
    Ball ball;
    Paddle paddle;
    std::vector<Brick> bricks;
    Collision collision;
    Score score;
    
public:
    Game();
    ~Game() = default;
    
    void run();
    void update();
    void render();
    void handleInput();
    void checkCollisions();
};

#endif // GAME_H