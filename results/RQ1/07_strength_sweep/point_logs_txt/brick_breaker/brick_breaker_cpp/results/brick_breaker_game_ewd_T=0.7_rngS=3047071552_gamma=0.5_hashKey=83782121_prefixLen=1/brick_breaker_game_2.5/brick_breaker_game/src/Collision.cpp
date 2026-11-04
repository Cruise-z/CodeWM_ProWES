#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Check if ball's x coordinate is within paddle's x range
    bool xCollision = (ball.getX() >= paddle.getX() && 
                       ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y range
    bool yCollision = (ball.getY() >= paddle.getY() && 
                       ball.getY() <= paddle.getY() + paddle.getHeight());
    
    // Return true if both x and y coordinates are colliding
    return xCollision && yCollision;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Check if ball's x coordinate is within brick's x range
    bool xCollision = (ball.getX() >= brick.getX() && 
                       ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y range
    bool yCollision = (ball.getY() >= brick.getY() && 
                       ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true if both x and y coordinates are colliding
    return xCollision && yCollision;
}