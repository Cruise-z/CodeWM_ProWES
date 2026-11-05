#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * This method determines whether the ball and paddle are currently
 * colliding based on their positions and dimensions.
 * 
 * @param ball Reference to the ball entity
 * @param paddle Reference to the paddle entity
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's x-coordinate is within paddle's x-range
    bool xCollision = (ballX >= paddleX && ballX <= paddleX + paddleWidth);
    
    // Check if ball's y-coordinate is within paddle's y-range
    bool yCollision = (ballY >= paddleY && ballY <= paddleY + paddleHeight);
    
    return xCollision && yCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * This method determines whether the ball and brick are currently
 * colliding based on their positions and dimensions.
 * 
 * @param ball Reference to the ball entity
 * @param brick Reference to the brick entity
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's x-coordinate is within brick's x-range
    bool xCollision = (ballX >= brickX && ballX <= brickX + brickWidth);
    
    // Check if ball's y-coordinate is within brick's y-range
    bool yCollision = (ballY >= brickY && ballY <= brickY + brickHeight);
    
    return xCollision && yCollision;
}