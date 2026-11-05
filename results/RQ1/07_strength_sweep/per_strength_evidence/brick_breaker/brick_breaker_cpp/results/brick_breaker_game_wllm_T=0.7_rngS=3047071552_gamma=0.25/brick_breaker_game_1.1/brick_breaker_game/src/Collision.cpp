#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x range
    bool xCollision = (ball.getX() >= paddle.getX() && 
                       ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y range
    bool yCollision = (ball.getY() >= paddle.getY() && 
                       ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x range
    bool xCollision = (ball.getX() >= brick.getX() && 
                       ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y range
    bool yCollision = (ball.getY() >= brick.getY() && 
                       ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true if both x and y collisions occur
    return xCollision && yCollision;
}

// Detect collision between two bricks
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Check if brick1's x coordinate is within brick2's x range
    bool xCollision = (brick1.getX() >= brick2.getX() && 
                       brick1.getX() <= brick2.getX() + brick2.getWidth()) ||
                      (brick2.getX() >= brick1.getX() && 
                       brick2.getX() <= brick1.getX() + brick1.getWidth());
    
    // Check if brick1's y coordinate is within brick2's y range
    bool yCollision = (brick1.getY() >= brick2.getY() && 
                       brick1.getY() <= brick2.getY() + brick2.getHeight()) ||
                      (brick2.getY() >= brick1.getY() && 
                       brick2.getY() <= brick1.getY() + brick1.getHeight());
    
    // Return true if both x and y collisions occur
    return xCollision && yCollision;
}