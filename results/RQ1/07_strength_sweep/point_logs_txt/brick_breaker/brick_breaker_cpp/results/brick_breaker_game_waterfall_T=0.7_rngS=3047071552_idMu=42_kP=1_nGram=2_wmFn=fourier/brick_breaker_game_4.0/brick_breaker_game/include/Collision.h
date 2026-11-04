#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <vector>

class Collision {
public:
    Collision() = default;
    ~Collision() = default;
    
    bool detectBallPaddle(const Ball& ball, const Paddle& paddle) const;
    bool detectBallBrick(const Ball& ball, const Brick& brick) const;
    bool detectBallWall(const Ball& ball) const;
    
    void handleBallPaddleCollision(Ball& ball, const Paddle& paddle) const;
    void handleBallBrickCollision(Ball& ball, Brick& brick) const;
};

#endif // COLLISION_H