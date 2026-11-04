#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getPositionX();
    float ballY = ball.getPositionY();
    float ballRadius = 5.0f; // Assuming ball radius is 5 units
    
    float paddleX = paddle.getPositionX();
    float paddleY = paddle.getPositionY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's boundaries
    return (ballX + ballRadius >= paddleX && 
            ballX - ballRadius <= paddleX + paddleWidth &&
            ballY + ballRadius >= paddleY && 
            ballY - ballRadius <= paddleY + paddleHeight);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballX = ball.getPositionX();
    float ballY = ball.getPositionY();
    float ballRadius = 5.0f; // Assuming ball radius is 5 units
    
    float brickX = brick.getPositionX();
    float brickY = brick.getPositionY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's boundaries
    return (ballX + ballRadius >= brickX && 
            ballX - ballRadius <= brickX + brickWidth &&
            ballY + ballRadius >= brickY && 
            ballY - ballRadius <= brickY + brickHeight);
}