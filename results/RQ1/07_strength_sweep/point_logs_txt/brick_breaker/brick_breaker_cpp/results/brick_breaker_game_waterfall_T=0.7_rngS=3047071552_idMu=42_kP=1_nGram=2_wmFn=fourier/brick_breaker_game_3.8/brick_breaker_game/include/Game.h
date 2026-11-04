#ifndef GAME_H
#define GAME_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

class Game {
private:
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;

public:
    void run();
};

#endif // GAME_H