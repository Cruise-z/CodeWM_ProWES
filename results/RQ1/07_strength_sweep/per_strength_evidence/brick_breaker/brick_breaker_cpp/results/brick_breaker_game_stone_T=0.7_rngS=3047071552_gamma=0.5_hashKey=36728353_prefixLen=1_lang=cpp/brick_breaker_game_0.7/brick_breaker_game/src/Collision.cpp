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
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's boundaries
    bool horizontalCollision = (ballX + ballRadius >= paddleX) && 
                               (ballX - ballRadius <= paddleX + paddleWidth);
    
    bool verticalCollision = (ballY + ballRadius >= paddleY) && 
                             (ballY - ballRadius <= paddleY + paddleHeight);
    
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision is detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's boundaries
    bool horizontalCollision = (ballX + ballRadius >= brickX) && 
                               (ballX - ballRadius <= brickX + brickWidth);
    
    bool verticalCollision = (ballY + ballRadius >= brickY) && 
                             (ballY - ballRadius <= brickY + brickHeight);
    
    return horizontalCollision && verticalCollision;
}

/**
 * @brief Handle collision response for ball and paddle
 * 
 * Adjusts the ball's velocity when it collides with the paddle to simulate
 * bouncing off the paddle surface.
 * 
 * @param ball Reference to the ball object to modify
 * @param paddle Reference to the paddle object
 */
void Collision::respondToPaddleCollision(Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    
    // Calculate the point of contact on the paddle (center)
    float paddleCenterX = paddleX + paddleWidth / 2.0f;
    
    // Determine the relative position of the ball to the paddle center
    float relativeIntersectX = (paddleCenterX - ballX) / (paddleWidth / 2.0f);
    
    // Adjust the ball's vertical velocity based on where it hit the paddle
    // The closer to the edge, the more angled the bounce
    float bounceAngle = relativeIntersectX * 0.8f; // Max angle deviation
    
    // Reverse the vertical direction and apply angle
    float newDx = -bounceAngle * 3.0f;  // Horizontal velocity based on hit position
    float newDy = -ball.getDy();       // Reverse vertical direction
    
    ball.setVelocity(newDx, newDy);
}

/**
 * @brief Handle collision response for ball and brick
 * 
 * Destroys the brick and adjusts the ball's velocity when it collides with
 * a brick to simulate bouncing off the brick surface.
 * 
 * @param ball Reference to the ball object to modify
 * @param brick Reference to the brick object to potentially destroy
 */
void Collision::respondToBrickCollision(Ball& ball, Brick& brick) const {
    // Destroy the brick
    brick.destroy();
    
    // Reverse the ball's vertical velocity (bounce effect)
    float newDy = -ball.getDy();
    ball.setVelocity(ball.getDx(), newDy);
}