#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x range
    bool x_collision = (ball.x() + ball.radius() >= paddle.x() && 
                        ball.x() - ball.radius() <= paddle.x() + paddle.width());
    
    // Check if ball's y coordinate is within paddle's y range
    bool y_collision = (ball.y() + ball.radius() >= paddle.y() && 
                        ball.y() - ball.radius() <= paddle.y() + paddle.height());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.destroyed()) {
        return false;
    }
    
    // Check if ball's x coordinate is within brick's x range
    bool x_collision = (ball.x() + ball.radius() >= brick.x() && 
                        ball.x() - ball.radius() <= brick.x() + brick.width());
    
    // Check if ball's y coordinate is within brick's y range
    bool y_collision = (ball.y() + ball.radius() >= brick.y() && 
                        ball.y() - ball.radius() <= brick.y() + brick.height());
    
    return x_collision && y_collision;
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detect_wall_collision(const Ball& ball) const {
    // Assuming standard screen dimensions for wall detection
    // Left wall
    if (ball.x() - ball.radius() <= 0) {
        return true;
    }
    
    // Right wall
    if (ball.x() + ball.radius() >= 800) {  // Assuming screen width is 800
        return true;
    }
    
    // Top wall
    if (ball.y() - ball.radius() <= 0) {
        return true;
    }
    
    // Bottom wall (no collision detected here - game ends when ball goes below paddle)
    return false;
}