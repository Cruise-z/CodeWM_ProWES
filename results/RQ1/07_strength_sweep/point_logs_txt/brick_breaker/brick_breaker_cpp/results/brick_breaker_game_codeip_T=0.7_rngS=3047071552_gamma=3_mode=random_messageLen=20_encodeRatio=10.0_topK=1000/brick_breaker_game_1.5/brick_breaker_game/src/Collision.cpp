#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 5.0f; // Assuming ball radius is 5 units
    
    // Get paddle position and dimensions
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's boundaries
    // X-axis check
    bool xCollision = (ballX + ballRadius >= paddleX) && 
                      (ballX - ballRadius <= paddleX + paddleWidth);
    
    // Y-axis check (assuming ball hits top of paddle)
    bool yCollision = (ballY + ballRadius >= paddleY) && 
                      (ballY - ballRadius <= paddleY + paddleHeight);
    
    return xCollision && yCollision;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Get ball position and dimensions
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 5.0f; // Assuming ball radius is 5 units
    
    // Get brick position and dimensions
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's boundaries
    // X-axis check
    bool xCollision = (ballX + ballRadius >= brickX) && 
                      (ballX - ballRadius <= brickX + brickWidth);
    
    // Y-axis check
    bool yCollision = (ballY + ballRadius >= brickY) && 
                      (ballY - ballRadius <= brickY + brickHeight);
    
    return xCollision && yCollision;
}