#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x-coordinate is within paddle's x-range
    bool x_collision = (ball.getX() + ball.getRadius() >= paddle.getX()) && 
                       (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y-coordinate is within paddle's y-range
    bool y_collision = (ball.getY() + ball.getRadius() >= paddle.getY()) && 
                       (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Check if ball's x-coordinate is within brick's x-range
    bool x_collision = (ball.getX() + ball.getRadius() >= brick.getX()) && 
                       (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y-coordinate is within brick's y-range
    bool y_collision = (ball.getY() + ball.getRadius() >= brick.getY()) && 
                       (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Check if ball hits left or right wall
    if (ball.getX() - ball.getRadius() <= 0 || ball.getX() + ball.getRadius() >= 800) {
        return true;
    }
    
    // Check if ball hits top wall
    if (ball.getY() - ball.getRadius() <= 0) {
        return true;
    }
    
    return false;
}

// Handle collision response for ball and paddle
void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse vertical velocity when hitting paddle
    ball.reverseYVelocity();
    
    // Optional: Add some horizontal movement based on where ball hits paddle
    double paddle_center = paddle.getX() + paddle.getWidth() / 2;
    double ball_center = ball.getX();
    double offset = (ball_center - paddle_center) / (paddle.getWidth() / 2);
    
    // Adjust horizontal velocity based on where ball hits paddle
    ball.setVelocityX(offset * 3.0);
}

// Handle collision response for ball and brick
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Destroy the brick
    brick.destroy();
    
    // Reverse vertical velocity when hitting brick
    ball.reverseYVelocity();
}