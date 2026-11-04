#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <vector>

class Collision {
public:
    // Detect collision between ball and paddle
    static bool detectBallPaddle(const Ball& ball, const Paddle& paddle);
    
    // Detect collision between ball and brick
    static bool detectBallBrick(const Ball& ball, const Brick& brick);
    
    // Detect collision between ball and walls (left, right, top)
    static bool detectBallWalls(const Ball& ball);
    
    // Handle collision response for ball and paddle
    static void handleBallPaddleCollision(Ball& ball, const Paddle& paddle);
    
    // Handle collision response for ball and brick
    static void handleBallBrickCollision(Ball& ball, Brick& brick);
};

#endif // COLLISION_H