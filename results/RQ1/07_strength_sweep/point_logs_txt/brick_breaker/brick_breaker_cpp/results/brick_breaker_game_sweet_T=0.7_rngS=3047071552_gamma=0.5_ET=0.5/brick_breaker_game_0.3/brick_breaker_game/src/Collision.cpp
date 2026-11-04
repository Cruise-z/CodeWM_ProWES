#include "Collision.h"

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    auto paddleDims = paddle.getDimensions();
    
    // Simple axis-aligned bounding box collision detection
    return (ballPos.x + 5.0f >= paddlePos.x && 
            ballPos.x - 5.0f <= paddlePos.x + paddleDims.width &&
            ballPos.y + 5.0f >= paddlePos.y && 
            ballPos.y - 5.0f <= paddlePos.y + paddleDims.height);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    auto brickDims = brick.getDimensions();
    
    // Simple axis-aligned bounding box collision detection
    return (ballPos.x + 5.0f >= brickPos.x && 
            ballPos.x - 5.0f <= brickPos.x + brickDims.width &&
            ballPos.y + 5.0f >= brickPos.y && 
            ballPos.y - 5.0f <= brickPos.y + brickDims.height);
}