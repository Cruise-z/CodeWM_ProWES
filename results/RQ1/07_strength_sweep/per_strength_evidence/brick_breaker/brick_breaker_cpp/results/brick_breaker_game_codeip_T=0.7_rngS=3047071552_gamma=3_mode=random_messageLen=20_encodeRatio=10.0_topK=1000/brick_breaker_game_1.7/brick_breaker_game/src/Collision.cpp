#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    float paddleLeft = paddle.getX();
    float paddleRight = paddle.getX() + paddle.getWidth();
    float paddleTop = paddle.getY();
    float paddleBottom = paddle.getY() + paddle.getHeight();
    
    // Check if rectangles overlap
    return ballRight > paddleLeft && 
           ballLeft < paddleRight && 
           ballBottom > paddleTop && 
           ballTop < paddleBottom;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick boundaries
    float ballLeft = ball.getX() - ball.getRadius();
    float ballRight = ball.getX() + ball.getRadius();
    float ballTop = ball.getY() - ball.getRadius();
    float ballBottom = ball.getY() + ball.getRadius();
    
    float brickLeft = brick.getX();
    float brickRight = brick.getX() + brick.getWidth();
    float brickTop = brick.getY();
    float brickBottom = brick.getY() + brick.getHeight();
    
    // Check if rectangles overlap
    return ballRight > brickLeft && 
           ballLeft < brickRight && 
           ballBottom > brickTop && 
           ballTop < brickBottom;
}

// Resolves collision between ball and paddle
void Collision::resolve(Ball& ball, const Paddle& paddle) const {
    // Reverse the ball's vertical direction when hitting the paddle
    ball.setDirection(ball.getDirectionX(), -ball.getDirectionY());
}

// Resolves collision between ball and brick
void Collision::resolve(Ball& ball, const Brick& brick) const {
    // For simplicity, we'll just reverse the vertical direction
    // In a more complex game, you might want to implement more sophisticated physics
    ball.setDirection(ball.getDirectionX(), -ball.getDirectionY());
}