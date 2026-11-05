#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x bounds
    bool xCollision = (ball.getX() + ball.getRadius() >= paddle.getX()) && 
                      (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y bounds
    bool yCollision = (ball.getY() + ball.getRadius() >= paddle.getY()) && 
                      (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x bounds
    bool xCollision = (ball.getX() + ball.getRadius() >= brick.getX()) && 
                      (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y bounds
    bool yCollision = (ball.getY() + ball.getRadius() >= brick.getY()) && 
                      (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    return xCollision && yCollision;
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Check for left wall collision
    if (ball.getX() - ball.getRadius() <= 0) {
        return true;
    }
    
    // Check for right wall collision
    if (ball.getX() + ball.getRadius() >= 800) {  // Assuming screen width is 800
        return true;
    }
    
    // Check for top wall collision
    if (ball.getY() - ball.getRadius() <= 0) {
        return true;
    }
    
    // No wall collision
    return false;
}