#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball and paddle overlap based on their positions and dimensions
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected
 * @return false if no collision detected
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballRight = ball.getX() + 10;  // Assuming ball width is 10
    float ballBottom = ball.getY() + 10; // Assuming ball height is 10
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    return ball.getX() < paddleRight &&
           ballRight > paddle.getX() &&
           ball.getY() < paddleBottom &&
           ballBottom > paddle.getY();
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick overlap based on their positions and dimensions
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected
 * @return false if no collision detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballRight = ball.getX() + 10;  // Assuming ball width is 10
    float ballBottom = ball.getY() + 10; // Assuming ball height is 10
    float brickRight = brick.getX() + brick.getWidth();
    float brickBottom = brick.getY() + brick.getHeight();
    
    return ball.getX() < brickRight &&
           ballRight > brick.getX() &&
           ball.getY() < brickBottom &&
           ballBottom > brick.getY();
}

/**
 * @brief Detect collision between ball and wall boundaries
 * 
 * Checks if the ball has hit any of the boundary walls
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return true if collision with wall detected
 * @return false if no collision with walls
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    return ball.getX() <= 0 || 
           ball.getX() >= screenWidth || 
           ball.getY() <= 0 || 
           ball.getY() >= screenHeight;
}