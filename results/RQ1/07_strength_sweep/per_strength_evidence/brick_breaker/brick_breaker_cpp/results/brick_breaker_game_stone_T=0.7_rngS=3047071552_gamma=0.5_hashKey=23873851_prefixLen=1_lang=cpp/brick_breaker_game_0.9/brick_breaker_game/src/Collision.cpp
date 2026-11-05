#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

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