#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Get ball position
    int ballX = ball.getPositionX();
    int ballY = ball.getPositionY();
    
    // Get paddle position and dimensions
    int paddleX = paddle.getPositionX();
    int paddleY = paddle.getPositionY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= paddleX && 
            ballX <= paddleX + paddleWidth && 
            ballY >= paddleY && 
            ballY <= paddleY + paddleHeight);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Get ball position
    int ballX = ball.getPositionX();
    int ballY = ball.getPositionY();
    
    // Get brick position and dimensions
    int brickX = brick.getPositionX();
    int brickY = brick.getPositionY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= brickX && 
            ballX <= brickX + brickWidth && 
            ballY >= brickY && 
            ballY <= brickY + brickHeight);
}