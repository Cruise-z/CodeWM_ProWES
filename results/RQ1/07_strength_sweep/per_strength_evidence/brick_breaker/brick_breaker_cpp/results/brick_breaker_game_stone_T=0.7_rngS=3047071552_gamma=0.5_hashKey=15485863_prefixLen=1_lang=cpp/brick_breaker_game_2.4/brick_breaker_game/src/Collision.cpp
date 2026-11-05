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
    // Check for left or right wall collision
    if (ball.getX() - ball.getRadius() <= 0 || ball.getX() + ball.getRadius() >= 800) {
        return true;
    }
    
    // Check for top wall collision
    if (ball.getY() - ball.getRadius() <= 0) {
        return true;
    }
    
    return false;
}

// Handle collision response for ball and paddle
void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse vertical velocity when hitting the paddle
    ball.reverseYVelocity();
    
    // Optional: Add some horizontal movement based on where the ball hits the paddle
    // Calculate relative hit position (-1.0 to 1.0)
    double relative_intersect_x = ((paddle.getX() + paddle.getWidth()/2) - ball.getX()) / (paddle.getWidth()/2);
    
    // Modify horizontal velocity based on hit position
    ball.setVelocityX(-relative_intersect_x * 5.0);
}

// Handle collision response for ball and brick
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse vertical velocity when hitting the brick
    ball.reverseYVelocity();
    
    // Destroy the brick
    brick.destroy();
}