#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x position is within paddle's x range
    bool xCollision = (ballPos.first >= paddlePos.first && 
                       ballPos.first <= paddlePos.first + 100);  // Paddle width is 100
    
    // Check if ball's y position is within paddle's y range
    bool yCollision = (ballPos.second >= paddlePos.second && 
                       ballPos.second <= paddlePos.second + 20);  // Paddle height is 20
    
    return xCollision && yCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x position is within brick's x range
    bool xCollision = (ballPos.first >= brickPos.first && 
                       ballPos.first <= brickPos.first + 80);  // Brick width is 80
    
    // Check if ball's y position is within brick's y range
    bool yCollision = (ballPos.second >= brickPos.second && 
                       ballPos.second <= brickPos.second + 20);  // Brick height is 20
    
    return xCollision && yCollision;
}