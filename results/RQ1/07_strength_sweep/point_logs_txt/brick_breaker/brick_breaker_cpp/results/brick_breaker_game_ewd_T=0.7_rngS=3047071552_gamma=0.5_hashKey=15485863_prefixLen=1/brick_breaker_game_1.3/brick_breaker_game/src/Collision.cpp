#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle boundaries
    int ballLeft = ball.getX() - ball.getWidth() / 2;
    int ballRight = ball.getX() + ball.getWidth() / 2;
    int ballTop = ball.getY() - ball.getHeight() / 2;
    int ballBottom = ball.getY() + ball.getHeight() / 2;
    
    int paddleLeft = paddle.getX();
    int paddleRight = paddle.getX() + paddle.getWidth();
    int paddleTop = paddle.getY();
    int paddleBottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick boundaries
    int ballLeft = ball.getX() - ball.getWidth() / 2;
    int ballRight = ball.getX() + ball.getWidth() / 2;
    int ballTop = ball.getY() - ball.getHeight() / 2;
    int ballBottom = ball.getY() + ball.getHeight() / 2;
    
    int brickLeft = brick.getX();
    int brickRight = brick.getX() + brick.getWidth();
    int brickTop = brick.getY();
    int brickBottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries (walls).
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with walls detected, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, int screenWidth, int screenHeight) const {
    // Get ball boundaries
    int ballLeft = ball.getX() - ball.getWidth() / 2;
    int ballRight = ball.getX() + ball.getWidth() / 2;
    int ballTop = ball.getY() - ball.getHeight() / 2;
    int ballBottom = ball.getY() + ball.getHeight() / 2;
    
    // Check collision with walls
    return ballLeft <= 0 || 
           ballRight >= screenWidth || 
           ballTop <= 0 || 
           ballBottom >= screenHeight;
}