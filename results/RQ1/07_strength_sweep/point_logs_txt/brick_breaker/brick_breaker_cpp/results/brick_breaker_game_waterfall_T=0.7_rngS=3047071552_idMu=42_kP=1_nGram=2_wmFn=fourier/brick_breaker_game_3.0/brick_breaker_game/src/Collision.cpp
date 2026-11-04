#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballDx = ball.getDx();
    int ballDy = ball.getDy();
    
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Check if ball's bounding box intersects with paddle's bounding box
    return (ballX + 10 >= paddleX && 
            ballX <= paddleX + paddleWidth && 
            ballY + 10 >= paddleY && 
            ballY <= paddleY + paddleHeight);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    int ballX = ball.getX();
    int ballY = ball.getY();
    
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Check if ball's bounding box intersects with brick's bounding box
    return (ballX + 10 >= brickX && 
            ballX <= brickX + brickWidth && 
            ballY + 10 >= brickY && 
            ballY <= brickY + brickHeight);
}