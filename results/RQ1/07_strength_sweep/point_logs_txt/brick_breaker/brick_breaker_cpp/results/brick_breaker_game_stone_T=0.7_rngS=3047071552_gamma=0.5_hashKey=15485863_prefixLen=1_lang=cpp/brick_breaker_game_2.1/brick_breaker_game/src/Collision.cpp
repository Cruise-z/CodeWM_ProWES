#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x-coordinate is within paddle's x-range
    bool x_collision = (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth()) &&
                       (ball.getX() + ball.getRadius() >= paddle.getX());
    
    // Check if ball's y-coordinate is within paddle's y-range
    bool y_collision = (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight()) &&
                       (ball.getY() + ball.getRadius() >= paddle.getY());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x-coordinate is within brick's x-range
    bool x_collision = (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth()) &&
                       (ball.getX() + ball.getRadius() >= brick.getX());
    
    // Check if ball's y-coordinate is within brick's y-range
    bool y_collision = (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight()) &&
                       (ball.getY() + ball.getRadius() >= brick.getY());
    
    return x_collision && y_collision;
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Assuming screen boundaries at x=0 and x=800, y=0 and y=600
    // Left wall collision
    if (ball.getX() - ball.getRadius() <= 0) {
        return true;
    }
    
    // Right wall collision
    if (ball.getX() + ball.getRadius() >= 800) {
        return true;
    }
    
    // Top wall collision
    if (ball.getY() - ball.getRadius() <= 0) {
        return true;
    }
    
    // Bottom wall collision (we don't consider this as a collision for gameplay purposes)
    return false;
}