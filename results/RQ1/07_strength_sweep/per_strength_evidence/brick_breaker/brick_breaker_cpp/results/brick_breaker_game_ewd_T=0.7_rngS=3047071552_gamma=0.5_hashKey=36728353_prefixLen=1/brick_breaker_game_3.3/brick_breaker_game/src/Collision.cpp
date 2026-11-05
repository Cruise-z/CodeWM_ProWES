#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    // Get ball boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    // Get paddle boundaries
    float paddleLeft = paddle.getX();
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleTop = paddle.getY();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ballLeft < paddleRight && 
           ballRight > paddleLeft && 
           ballTop < paddleBottom && 
           ballBottom > paddleTop;
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    // Get ball boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    // Get brick boundaries
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + brick.getWidth();
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ballLeft < brickRight && 
           ballRight > brickLeft && 
           ballTop < brickBottom && 
           ballBottom > brickTop;
}

bool Collision::detectBallWalls(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    // Check collision with left, right, or top walls
    return ballLeft <= 0 || 
           ballRight >= screenWidth || 
           ballTop <= 0;
}