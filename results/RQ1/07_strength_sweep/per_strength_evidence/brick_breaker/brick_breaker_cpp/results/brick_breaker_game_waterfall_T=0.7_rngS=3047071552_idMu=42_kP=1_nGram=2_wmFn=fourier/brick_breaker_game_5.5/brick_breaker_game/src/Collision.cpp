#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's bounds
    return (ballX + ballRadius >= paddleX && 
            ballX - ballRadius <= paddleX + paddleWidth &&
            ballY + ballRadius >= paddleY && 
            ballY - ballRadius <= paddleY + paddleHeight);
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's bounds
    return (ballX + ballRadius >= brickX && 
            ballX - ballRadius <= brickX + brickWidth &&
            ballY + ballRadius >= brickY && 
            ballY - ballRadius <= brickY + brickHeight);
}

void Collision::handleBallPaddleCollision(Ball& ball, const Paddle& paddle) {
    // Reverse the ball's vertical velocity when hitting the paddle
    float newDy = -ball.getDy();
    ball.updateVelocity(ball.getDx(), newDy);
}

void Collision::handleBallBrickCollision(Ball& ball, Brick& brick) {
    // Reverse the ball's vertical velocity when hitting the brick
    float newDy = -ball.getDy();
    ball.updateVelocity(ball.getDx(), newDy);
    
    // Destroy the brick when hit
    brick.destroy();
}