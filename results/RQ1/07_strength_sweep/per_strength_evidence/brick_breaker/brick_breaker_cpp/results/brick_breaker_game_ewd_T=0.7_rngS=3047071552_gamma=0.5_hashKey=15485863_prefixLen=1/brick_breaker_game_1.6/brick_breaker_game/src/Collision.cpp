#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x bounds
    bool xCollision = (ball.getX() >= paddle.getX() && 
                       ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y bounds
    bool yCollision = (ball.getY() >= paddle.getY() && 
                       ball.getY() <= paddle.getY() + paddle.getHeight());
    
    // Return true if both x and y collisions occur
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x bounds
    bool xCollision = (ball.getX() >= brick.getX() && 
                       ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y bounds
    bool yCollision = (ball.getY() >= brick.getY() && 
                       ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true if both x and y collisions occur and brick is alive
    return xCollision && yCollision && brick.isAlive();
}