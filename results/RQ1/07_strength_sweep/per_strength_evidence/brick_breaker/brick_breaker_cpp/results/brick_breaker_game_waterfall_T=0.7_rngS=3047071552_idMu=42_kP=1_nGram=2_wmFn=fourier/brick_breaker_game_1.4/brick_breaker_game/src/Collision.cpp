#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball coordinates
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    // Get paddle coordinates and dimensions
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= paddleX && 
            ballX <= paddleX + paddleWidth && 
            ballY >= paddleY && 
            ballY <= paddleY + paddleHeight);
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball coordinates
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    // Get brick coordinates and dimensions
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= brickX && 
            ballX <= brickX + brickWidth && 
            ballY >= brickY && 
            ballY <= brickY + brickHeight);
}