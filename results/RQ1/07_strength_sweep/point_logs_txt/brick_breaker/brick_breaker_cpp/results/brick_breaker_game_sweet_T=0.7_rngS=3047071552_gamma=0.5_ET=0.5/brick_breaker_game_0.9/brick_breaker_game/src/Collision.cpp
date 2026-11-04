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
 * @return true If collision is detected
 * @return false If no collision is detected
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    int ballLeft = ballPos.first - 10;   // Assuming ball radius is 10
    int ballRight = ballPos.first + 10;
    int ballTop = ballPos.second - 10;
    int ballBottom = ballPos.second + 10;
    
    int paddleLeft = paddlePos.first;
    int paddleRight = paddlePos.first + paddle.getWidth();
    int paddleTop = paddlePos.second;
    int paddleBottom = paddlePos.second + paddle.getHeight();
    
    // Check if rectangles overlap
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick are colliding based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true If collision is detected
 * @return false If no collision is detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    if (brick.isDestroyed()) {
        return false;
    }
    
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    int ballLeft = ballPos.first - 10;   // Assuming ball radius is 10
    int ballRight = ballPos.first + 10;
    int ballTop = ballPos.second - 10;
    int ballBottom = ballPos.second + 10;
    
    int brickLeft = brickPos.first;
    int brickRight = brickPos.first + 50;  // Assuming brick width is 50
    int brickTop = brickPos.second;
    int brickBottom = brickPos.second + 20; // Assuming brick height is 20
    
    // Check if rectangles overlap
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
}