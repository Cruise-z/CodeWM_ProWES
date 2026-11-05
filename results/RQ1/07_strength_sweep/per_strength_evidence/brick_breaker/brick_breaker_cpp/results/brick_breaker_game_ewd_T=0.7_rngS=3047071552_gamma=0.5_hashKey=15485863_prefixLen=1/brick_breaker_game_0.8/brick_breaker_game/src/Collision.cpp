#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballDX = ball.getDX();
    int ballDY = ball.getDY();
    
    // Get paddle position and dimensions
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontalCollision = (ballX >= paddleX && ballX <= paddleX + paddleWidth);
    
    // Check if ball is within paddle's vertical bounds
    bool verticalCollision = (ballY >= paddleY && ballY <= paddleY + paddleHeight);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballDX = ball.getDX();
    int ballDY = ball.getDY();
    
    // Get brick position and dimensions
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontalCollision = (ballX >= brickX && ballX <= brickX + brickWidth);
    
    // Check if ball is within brick's vertical bounds
    bool verticalCollision = (ballY >= brickY && ballY <= brickY + brickHeight);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}