#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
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
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontallyWithin = (ballX + ballRadius >= paddleX) && 
                              (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Check if ball is within paddle's vertical bounds
    bool verticallyWithin = (ballY + ballRadius >= paddleY) && 
                            (ballY - ballRadius <= paddleY + paddleHeight);
    
    // Return true if both conditions are met
    return horizontallyWithin && verticallyWithin;
}

// Detects collision between ball and brick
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
    
    // Check if ball is within brick's horizontal bounds
    bool horizontallyWithin = (ballX + ballRadius >= brickX) && 
                              (ballX - ballRadius <= brickX + brickWidth);
    
    // Check if ball is within brick's vertical bounds
    bool verticallyWithin = (ballY + ballRadius >= brickY) && 
                            (ballY - ballRadius <= brickY + brickHeight);
    
    // Return true if both conditions are met
    return horizontallyWithin && verticallyWithin;
}