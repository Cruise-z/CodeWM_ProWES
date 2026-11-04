#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball and paddle are colliding based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Ball position (ballPos.first, ballPos.second) represents center
    // Paddle position (paddlePos.first, paddlePos.second) represents top-left corner
    int ballRadius = 10; // Assuming ball radius is 10 for collision detection
    
    // Check if ball's center is within paddle's bounds
    if (ballPos.first + ballRadius > paddlePos.first && 
        ballPos.first - ballRadius < paddlePos.first + 100 &&
        ballPos.second + ballRadius > paddlePos.second && 
        ballPos.second - ballRadius < paddlePos.second + 20) {
        return true;
    }
    
    return false;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick are colliding based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Simple axis-aligned bounding box collision detection
    // Ball position (ballPos.first, ballPos.second) represents center
    // Brick position (brickPos.first, brickPos.second) represents top-left corner
    int ballRadius = 10; // Assuming ball radius is 10 for collision detection
    
    // Check if ball's center is within brick's bounds
    if (ballPos.first + ballRadius > brickPos.first && 
        ballPos.first - ballRadius < brickPos.first + 80 &&
        ballPos.second + ballRadius > brickPos.second && 
        ballPos.second - ballRadius < brickPos.second + 20) {
        return true;
    }
    
    return false;
}