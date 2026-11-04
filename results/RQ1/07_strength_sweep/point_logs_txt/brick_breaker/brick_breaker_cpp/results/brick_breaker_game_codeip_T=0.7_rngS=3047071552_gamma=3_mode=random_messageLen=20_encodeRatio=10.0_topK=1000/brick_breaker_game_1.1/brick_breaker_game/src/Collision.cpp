#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Check if ball's x coordinate is within paddle's x boundaries
    bool xCollision = (ballPos.first >= paddlePos.first && 
                       ballPos.first <= paddlePos.first + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y boundaries
    bool yCollision = (ballPos.second >= paddlePos.second && 
                       ballPos.second <= paddlePos.second + paddle.getHeight());
    
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Check if ball's x coordinate is within brick's x boundaries
    bool xCollision = (ballPos.first >= brickPos.first && 
                       ballPos.first <= brickPos.first + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y boundaries
    bool yCollision = (ballPos.second >= brickPos.second && 
                       ballPos.second <= brickPos.second + brick.getHeight());
    
    return xCollision && yCollision;
}