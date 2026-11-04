#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x bounds
    bool xCollision = ball.getX() + ball.getRadius() >= paddle.getX() && 
                      ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth();
    
    // Check if ball's y coordinate is within paddle's y bounds
    bool yCollision = ball.getY() + ball.getRadius() >= paddle.getY() && 
                      ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight();
    
    return xCollision && yCollision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x bounds
    bool xCollision = ball.getX() + ball.getRadius() >= brick.getX() && 
                      ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth();
    
    // Check if ball's y coordinate is within brick's y bounds
    bool yCollision = ball.getY() + ball.getRadius() >= brick.getY() && 
                      ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight();
    
    return xCollision && yCollision && !brick.isDestroyed();
}

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check if ball hits left or right wall
    if (ball.getX() - ball.getRadius() <= 0 || ball.getX() + ball.getRadius() >= screenWidth) {
        return true;
    }
    
    // Check if ball hits top wall
    if (ball.getY() - ball.getRadius() <= 0) {
        return true;
    }
    
    // Ball hits bottom wall (game over condition)
    if (ball.getY() + ball.getRadius() >= screenHeight) {
        return true;
    }
    
    return false;
}