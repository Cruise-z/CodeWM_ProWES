#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    auto ballPos = ball.getPosition();
    auto paddlePos = paddle.getPosition();
    
    float ballX = ballPos.first;
    float ballY = ballPos.second;
    float ballRadius = ball.getRadius();
    
    float paddleX = paddlePos.first;
    float paddleY = paddlePos.second;
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= paddleX) && 
                               (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Check if ball is within paddle's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= paddleY) && 
                             (ballY - ballRadius <= paddleY + paddleHeight);
    
    return horizontalCollision && verticalCollision;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    auto ballPos = ball.getPosition();
    auto brickPos = brick.getPosition();
    
    float ballX = ballPos.first;
    float ballY = ballPos.second;
    float ballRadius = ball.getRadius();
    
    float brickX = brickPos.first;
    float brickY = brickPos.second;
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontalCollision = (ballX + ballRadius >= brickX) && 
                               (ballX - ballRadius <= brickX + brickWidth);
    
    // Check if ball is within brick's vertical bounds
    bool verticalCollision = (ballY + ballRadius >= brickY) && 
                             (ballY - ballRadius <= brickY + brickHeight);
    
    return horizontalCollision && verticalCollision;
}

// Detects collision between two objects (generic version)
bool Collision::detect(float x1, float y1, float width1, float height1,
                       float x2, float y2, float width2, float height2) const {
    // Check if rectangles overlap
    bool horizontalCollision = (x1 < x2 + width2) && (x1 + width1 > x2);
    bool verticalCollision = (y1 < y2 + height2) && (y1 + height1 > y2);
    
    return horizontalCollision && verticalCollision;
}