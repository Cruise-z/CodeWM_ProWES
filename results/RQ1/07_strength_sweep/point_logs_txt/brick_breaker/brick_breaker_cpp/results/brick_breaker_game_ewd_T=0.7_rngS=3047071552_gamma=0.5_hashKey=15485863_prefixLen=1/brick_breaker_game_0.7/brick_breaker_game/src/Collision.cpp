#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball coordinates
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballDx = ball.getDx();
    int ballDy = ball.getDy();
    
    // Get paddle coordinates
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

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball coordinates
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballDx = ball.getDx();
    int ballDy = ball.getDy();
    
    // Get brick coordinates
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