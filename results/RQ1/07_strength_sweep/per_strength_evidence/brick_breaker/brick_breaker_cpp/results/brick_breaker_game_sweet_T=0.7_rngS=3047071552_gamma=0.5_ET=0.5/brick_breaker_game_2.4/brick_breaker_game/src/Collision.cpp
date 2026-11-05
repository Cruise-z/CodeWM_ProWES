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
    // Get ball properties
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballRadius = ball.getRadius();
    
    // Get paddle properties
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    int closestX = ballX < paddleX ? paddleX : (ballX > paddleX + paddleWidth ? paddleX + paddleWidth : ballX);
    int closestY = ballY < paddleY ? paddleY : (ballY > paddleY + paddleHeight ? paddleY + paddleHeight : ballY);
    
    // Calculate distance between ball center and closest point
    int distanceX = ballX - closestX;
    int distanceY = ballY - closestY;
    
    // Calculate squared distance (avoiding sqrt for performance)
    int distanceSquared = distanceX * distanceX + distanceY * distanceY;
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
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
    // Get ball properties
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballRadius = ball.getRadius();
    
    // Get brick properties
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Only check collision if brick is alive
    if (!brick.isAlive()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    int closestX = ballX < brickX ? brickX : (ballX > brickX + brickWidth ? brickX + brickWidth : ballX);
    int closestY = ballY < brickY ? brickY : (ballY > brickY + brickHeight ? brickY + brickHeight : ballY);
    
    // Calculate distance between ball center and closest point
    int distanceX = ballX - closestX;
    int distanceY = ballY - closestY;
    
    // Calculate squared distance (avoiding sqrt for performance)
    int distanceSquared = distanceX * distanceX + distanceY * distanceY;
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}