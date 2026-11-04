#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closestX = std::max(paddleX, std::min(ballX, paddleX + paddleWidth));
    float closestY = std::max(paddleY, std::min(ballY, paddleY + paddleHeight));
    
    // Calculate the distance between the ball's center and this closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    
    // Calculate the distance squared
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if the distance is less than or equal to the ball's radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if the ball is within the brick's boundaries
    if (ballX + ballRadius >= brickX && 
        ballX - ballRadius <= brickX + brickWidth &&
        ballY + ballRadius >= brickY && 
        ballY - ballRadius <= brickY + brickHeight) {
        return true;
    }
    
    return false;
}