#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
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

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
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

// Detects collision between two bricks
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Simple axis-aligned bounding box collision detection
    float brick1Left = brick1.getX();
    float brick1Right = brick1.getX() + brick1.getWidth();
    float brick1Top = brick1.getY();
    float brick1Bottom = brick1.getY() + brick1.getHeight();
    
    float brick2Left = brick2.getX();
    float brick2Right = brick2.getX() + brick2.getWidth();
    float brick2Top = brick2.getY();
    float brick2Bottom = brick2.getY() + brick2.getHeight();
    
    // Check if rectangles overlap
    return brick1Left < brick2Right && 
           brick1Right > brick2Left && 
           brick1Top < brick2Bottom && 
           brick1Bottom > brick2Top;
}