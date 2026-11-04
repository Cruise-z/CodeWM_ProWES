#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ballLeft = ball.getX();
    float ballRight = ball.getX() + 10.0f;  // Assuming ball width is 10
    float ballTop = ball.getY();
    float ballBottom = ball.getY() + 10.0f;  // Assuming ball height is 10
    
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

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ballLeft = ball.getX();
    float ballRight = ball.getX() + 10.0f;  // Assuming ball width is 10
    float ballTop = ball.getY();
    float ballBottom = ball.getY() + 10.0f;  // Assuming ball height is 10
    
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

// Detect collision between ball and top/bottom walls
bool Collision::detectWallCollision(const Ball& ball, float windowHeight) const {
    // Get ball position
    float ballTop = ball.getY();
    float ballBottom = ball.getY() + 10.0f;  // Assuming ball height is 10
    
    // Check collision with top or bottom wall
    return ballTop <= 0 || ballBottom >= windowHeight;
}

// Detect collision between ball and left/right walls
bool Collision::detectWallCollision(const Ball& ball, float windowWidth) const {
    // Get ball position
    float ballLeft = ball.getX();
    float ballRight = ball.getX() + 10.0f;  // Assuming ball width is 10
    
    // Check collision with left or right wall
    return ballLeft <= 0 || ballRight >= windowWidth;
}