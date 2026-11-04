#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x range
    bool xCollision = (ball.getX() + ball.getWidth() >= paddle.getX()) && 
                      (ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y range
    bool yCollision = (ball.getY() + ball.getHeight() >= paddle.getY()) && 
                      (ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return xCollision && yCollision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x range
    bool xCollision = (ball.getX() + ball.getWidth() >= brick.getX()) && 
                      (ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y range
    bool yCollision = (ball.getY() + ball.getHeight() >= brick.getY()) && 
                      (ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true only if both x and y collisions occur and brick is alive
    return xCollision && yCollision && brick.isAlive();
}