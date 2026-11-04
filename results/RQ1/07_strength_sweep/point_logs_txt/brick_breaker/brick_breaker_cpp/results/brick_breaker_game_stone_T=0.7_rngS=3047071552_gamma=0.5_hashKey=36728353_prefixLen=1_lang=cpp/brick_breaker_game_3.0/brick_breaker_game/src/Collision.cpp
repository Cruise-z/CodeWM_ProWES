#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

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
    bool horizontalCollision = (ballX + ballRadius >= paddleX) && 
                               (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Check if ball is within paddle's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= paddleY) && 
                             (ballY - ballRadius <= paddleY + paddleHeight);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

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
    
    // Check if ball is within brick's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= brickX) && 
                               (ballX - ballRadius <= brickX + brickWidth);
    
    // Check if ball is within brick's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= brickY) && 
                             (ballY - ballRadius <= brickY + brickHeight);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}