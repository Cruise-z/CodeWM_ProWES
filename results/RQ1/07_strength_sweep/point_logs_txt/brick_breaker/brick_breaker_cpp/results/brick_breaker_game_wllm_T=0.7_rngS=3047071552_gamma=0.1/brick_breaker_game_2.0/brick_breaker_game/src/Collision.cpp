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
    // Check if ball's x position is within paddle's x range
    bool x_collision = (ball.getX() + 10 >= paddle.getX()) && 
                       (ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position is within paddle's y range
    bool y_collision = (ball.getY() + 10 >= paddle.getY()) && 
                       (ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x range
    bool x_collision = (ball.getX() + 10 >= brick.getX()) && 
                       (ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position is within brick's y range
    bool y_collision = (ball.getY() + 10 >= brick.getY()) && 
                       (ball.getY() <= brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    // Check for left or right wall collision
    if ((ball.getX() <= 0) || (ball.getX() + 10 >= window_width)) {
        return true;
    }
    
    // Check for top wall collision
    if (ball.getY() <= 0) {
        return true;
    }
    
    // No wall collision
    return false;
}