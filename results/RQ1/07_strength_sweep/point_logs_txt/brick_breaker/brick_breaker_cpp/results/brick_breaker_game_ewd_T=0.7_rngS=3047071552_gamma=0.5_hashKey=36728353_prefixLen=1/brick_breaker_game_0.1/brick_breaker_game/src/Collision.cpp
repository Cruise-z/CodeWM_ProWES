#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return isColliding(ball, paddle);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return isColliding(ball, brick);
}

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballDx = ball.getDx();
    float ballDy = ball.getDy();
    
    // Check left and right walls
    if ((ballX <= 0 && ballDx < 0) || (ballX >= screenWidth && ballDx > 0)) {
        return true;
    }
    
    // Check top wall
    if (ballY <= 0 && ballDy < 0) {
        return true;
    }
    
    // Bottom wall is handled separately as game over condition
    return false;
}

bool Collision::isColliding(const Ball& ball, const Paddle& paddle) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10
    
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Check if ball's center is within paddle's boundaries
    if (ballX + ballRadius >= paddleX && 
        ballX - ballRadius <= paddleX + paddleWidth &&
        ballY + ballRadius >= paddleY && 
        ballY - ballRadius <= paddleY + paddleHeight) {
        return true;
    }
    
    return false;
}

bool Collision::isColliding(const Ball& ball, const Brick& brick) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10
    
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // Check if ball's center is within brick's boundaries
    if (ballX + ballRadius >= brickX && 
        ballX - ballRadius <= brickX + brickWidth &&
        ballY + ballRadius >= brickY && 
        ballY - ballRadius <= brickY + brickHeight) {
        return true;
    }
    
    return false;
}

bool Collision::isColliding(const Ball& ball, float x, float y, float width, float height) const {
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = 10.0f; // Assuming ball radius is 10
    
    // Check if ball's center is within the rectangle boundaries
    if (ballX + ballRadius >= x && 
        ballX - ballRadius <= x + width &&
        ballY + ballRadius >= y && 
        ballY - ballRadius <= y + height) {
        return true;
    }
    
    return false;
}