#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball and paddle overlap based on their positions and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballLeft = ball.getX() - 5.0f;        // Assuming ball radius is 5
    float ballRight = ball.getX() + 5.0f;
    float ballTop = ball.getY() - 5.0f;        // Assuming ball radius is 5
    float ballBottom = ball.getY() + 5.0f;
    
    float paddleLeft = paddle.getX();
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleTop = paddle.getY();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick overlap based on their positions and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballLeft = ball.getX() - 5.0f;        // Assuming ball radius is 5
    float ballRight = ball.getX() + 5.0f;
    float ballTop = ball.getY() - 5.0f;        // Assuming ball radius is 5
    float ballBottom = ball.getY() + 5.0f;
    
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + brick.getWidth();
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + brick.getHeight();
    
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
}

/**
 * @brief Detect collision between two bricks
 * 
 * Checks if two bricks overlap based on their positions and dimensions.
 * 
 * @param brick1 First brick object
 * @param brick2 Second brick object
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    float brick1Left = brick1.getX();
    float brick1Right = brick1.getX() + brick1.getWidth();
    float brick1Top = brick1.getY();
    float brick1Bottom = brick1.getY() + brick1.getHeight();
    
    float brick2Left = brick2.getX();
    float brick2Right = brick2.getX() + brick2.getWidth();
    float brick2Top = brick2.getY();
    float brick2Bottom = brick2.getY() + brick2.getHeight();
    
    return brick1Right > brick2Left && 
           brick1Left < brick2Right && 
           brick1Bottom > brick2Top && 
           brick1Top < brick2Bottom;
}