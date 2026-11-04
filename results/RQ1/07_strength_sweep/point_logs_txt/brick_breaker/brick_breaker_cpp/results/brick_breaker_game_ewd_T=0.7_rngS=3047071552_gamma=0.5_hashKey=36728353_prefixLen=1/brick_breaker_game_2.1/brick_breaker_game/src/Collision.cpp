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
 * @return true if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    float paddleLeft = paddle.getX();
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleTop = paddle.getY();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ballLeft < paddleRight && 
           ballRight > paddleLeft && 
           ballTop < paddleBottom && 
           ballBottom > paddleTop;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision occurred, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + brick.getWidth();
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ballLeft < brickRight && 
           ballRight > brickLeft && 
           ballTop < brickBottom && 
           ballBottom > brickTop;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries (walls).
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return true if collision with wall occurred, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    // Check collision with left, right, and top walls
    return ballLeft <= 0 || 
           ballRight >= screenWidth || 
           ballTop <= 0;
}