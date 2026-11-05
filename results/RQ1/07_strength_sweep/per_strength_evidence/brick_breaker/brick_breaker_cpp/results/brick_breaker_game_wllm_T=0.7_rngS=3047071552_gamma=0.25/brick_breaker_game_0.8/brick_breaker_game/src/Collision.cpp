#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 5.0f; // Assuming ball radius is 5 units
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's boundaries
    return (ballX + ballRadius >= paddleX && 
            ballX - ballRadius <= paddleX + paddleWidth &&
            ballY + ballRadius >= paddleY && 
            ballY - ballRadius <= paddleY + paddleHeight);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 5.0f; // Assuming ball radius is 5 units
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's boundaries
    return (ballX + ballRadius >= brickX && 
            ballX - ballRadius <= brickX + brickWidth &&
            ballY + ballRadius >= brickY && 
            ballY - ballRadius <= brickY + brickHeight);
}