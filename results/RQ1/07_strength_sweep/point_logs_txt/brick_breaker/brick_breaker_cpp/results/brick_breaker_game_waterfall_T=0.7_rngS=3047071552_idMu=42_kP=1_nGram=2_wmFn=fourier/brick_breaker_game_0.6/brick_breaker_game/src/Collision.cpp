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
    return checkRectangleCollision(
        ball.getX() - ball.getVelocityX(), 
        ball.getY() - ball.getVelocityY(), 
        ball.getVelocityX() * 2, 
        ball.getVelocityY() * 2,
        paddle.getX(), 
        paddle.getY(), 
        paddle.getWidth(), 
        paddle.getHeight()
    );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return checkRectangleCollision(
        ball.getX() - ball.getVelocityX(), 
        ball.getY() - ball.getVelocityY(), 
        ball.getVelocityX() * 2, 
        ball.getVelocityY() * 2,
        brick.getX(), 
        brick.getY(), 
        brick.getWidth(), 
        brick.getHeight()
    );
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    return (ball.getY() - ball.getVelocityY() <= 0) || 
           (ball.getY() - ball.getVelocityY() >= window_height);
}

// Helper method to check rectangle collision
bool Collision::checkRectangleCollision(float x1, float y1, float w1, float h1,
                                       float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}