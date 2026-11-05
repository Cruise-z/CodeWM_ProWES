#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x range
    bool x_collision = (ball.getX() + ball.getRadius() >= paddle.getX()) && 
                       (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y range
    bool y_collision = (ball.getY() + ball.getRadius() >= paddle.getY()) && 
                       (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x range
    bool x_collision = (ball.getX() + ball.getRadius() >= brick.getX()) && 
                       (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y range
    bool y_collision = (ball.getY() + ball.getRadius() >= brick.getY()) && 
                       (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    // Return true only if both x and y collisions occur and brick is alive
    return x_collision && y_collision && brick.isAlive();
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Assuming screen boundaries are 0 to 800 (x) and 0 to 600 (y)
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
    
    // No wall collision
    return false;
}