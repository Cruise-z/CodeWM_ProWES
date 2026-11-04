#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x position is within paddle's x bounds
    bool x_collision = (ball.getX() >= paddle.getX() && 
                        ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position is within paddle's y bounds
    bool y_collision = (ball.getY() >= paddle.getY() && 
                        ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x bounds
    bool x_collision = (ball.getX() >= brick.getX() && 
                        ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position is within brick's y bounds
    bool y_collision = (ball.getY() >= brick.getY() && 
                        ball.getY() <= brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check if ball hits left or right wall
    if (ball.getX() <= 0 || ball.getX() >= screenWidth) {
        return true;
    }
    
    // Check if ball hits top or bottom wall
    if (ball.getY() <= 0 || ball.getY() >= screenHeight) {
        return true;
    }
    
    return false;
}

void Collision::handlePaddleCollision(Ball& ball) const {
    ball.reverseVelocityY();
}

void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    ball.reverseVelocityY();
    brick.destroy();
}

void Collision::handleWallCollision(Ball& ball, int wallHit) const {
    if (wallHit == 0) {  // Side wall collision
        ball.reverseVelocityX();
    } else {  // Top/bottom wall collision
        ball.reverseVelocityY();
    }
}