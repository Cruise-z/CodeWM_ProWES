#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and radius
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballRadius = ball.getRadius();
    
    // Get paddle position and dimensions
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle boundaries
    // X-axis check
    bool xCollision = (ballX + ballRadius >= paddleX) && (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Y-axis check (ball hits top of paddle)
    bool yCollision = (ballY + ballRadius >= paddleY) && (ballY - ballRadius <= paddleY + paddleHeight);
    
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and radius
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballRadius = ball.getRadius();
    
    // Get brick position and dimensions
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick boundaries
    // X-axis check
    bool xCollision = (ballX + ballRadius >= brickX) && (ballX - ballRadius <= brickX + brickWidth);
    
    // Y-axis check
    bool yCollision = (ballY + ballRadius >= brickY) && (ballY - ballRadius <= brickY + brickHeight);
    
    return xCollision && yCollision;
}