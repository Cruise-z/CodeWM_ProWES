#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and size
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    // Get paddle position and size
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

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    // Get brick position and size
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Only check collision if brick is alive
    if (!brick.isAlive()) {
        return false;
    }
    
    // Simple axis-aligned bounding box collision detection
    return (ballX >= brickX && 
            ballX <= brickX + brickWidth && 
            ballY >= brickY && 
            ballY <= brickY + brickHeight);
}