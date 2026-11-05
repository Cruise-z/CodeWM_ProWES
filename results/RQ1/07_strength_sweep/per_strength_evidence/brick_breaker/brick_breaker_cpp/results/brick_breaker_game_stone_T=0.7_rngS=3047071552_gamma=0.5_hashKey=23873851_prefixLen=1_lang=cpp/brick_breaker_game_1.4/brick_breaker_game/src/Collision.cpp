#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x-coordinate is within paddle's x-range
    if (ball.getX() + ball.getRadius() >= paddle.getX() && 
        ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth()) {
        
        // Check if ball's y-coordinate is within paddle's y-range
        if (ball.getY() + ball.getRadius() >= paddle.getY() && 
            ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight()) {
            return true;
        }
    }
    
    return false;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x-coordinate is within brick's x-range
    if (ball.getX() + ball.getRadius() >= brick.getX() && 
        ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth()) {
        
        // Check if ball's y-coordinate is within brick's y-range
        if (ball.getY() + ball.getRadius() >= brick.getY() && 
            ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight()) {
            return true;
        }
    }
    
    return false;
}