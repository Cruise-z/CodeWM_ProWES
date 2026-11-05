#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get paddle properties
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closestX = ballX < paddleX ? paddleX : 
                     (ballX > paddleX + paddleWidth ? paddleX + paddleWidth : ballX);
    float closestY = ballY < paddleY ? paddleY : 
                     (ballY > paddleY + paddleHeight ? paddleY + paddleHeight : ballY);
    
    // Calculate distance between ball center and closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get brick properties
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closestX = ballX < brickX ? brickX : 
                     (ballX > brickX + brickWidth ? brickX + brickWidth : ballX);
    float closestY = ballY < brickY ? brickY : 
                     (ballY > brickY + brickHeight ? brickY + brickHeight : ballY);
    
    // Calculate distance between ball center and closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if distance is less than or equal to ball radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between ball and wall
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Check if ball hits any wall
    return (ballX - ballRadius <= 0) || 
           (ballX + ballRadius >= screenWidth) || 
           (ballY - ballRadius <= 0) || 
           (ballY + ballRadius >= screenHeight);
}