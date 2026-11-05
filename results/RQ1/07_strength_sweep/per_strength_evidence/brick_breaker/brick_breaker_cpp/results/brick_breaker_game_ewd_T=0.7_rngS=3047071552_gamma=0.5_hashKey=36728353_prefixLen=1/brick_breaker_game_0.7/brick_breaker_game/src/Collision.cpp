#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    auto paddleDims = paddle.getDimensions();
    
    // Simple axis-aligned bounding box collision detection
    return (ballPos.x + 10.0f >= paddlePos.x && 
            ballPos.x - 10.0f <= paddlePos.x + paddleDims.width &&
            ballPos.y + 10.0f >= paddlePos.y && 
            ballPos.y - 10.0f <= paddlePos.y + paddleDims.height);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    if (brick.isDestroyed()) {
        return false;
    }
    
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    auto brickDims = brick.getDimensions();
    
    // Simple axis-aligned bounding box collision detection
    return (ballPos.x + 10.0f >= brickPos.x && 
            ballPos.x - 10.0f <= brickPos.x + brickDims.width &&
            ballPos.y + 10.0f >= brickPos.y && 
            ballPos.y - 10.0f <= brickPos.y + brickDims.height);
}