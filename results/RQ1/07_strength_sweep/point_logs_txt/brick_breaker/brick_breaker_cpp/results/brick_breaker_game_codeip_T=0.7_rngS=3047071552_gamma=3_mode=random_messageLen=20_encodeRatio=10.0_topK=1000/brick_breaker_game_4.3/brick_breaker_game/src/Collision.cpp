#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 * 
 * Default constructor for the collision detection system.
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball and paddle are colliding based on their positions and dimensions.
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
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= paddleX && 
            ballX <= paddleX + paddleWidth && 
            ballY >= paddleY && 
            ballY <= paddleY + paddleHeight);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick are colliding based on their positions and dimensions.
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
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= brickX && 
            ballX <= brickX + brickWidth && 
            ballY >= brickY && 
            ballY <= brickY + brickHeight);
}