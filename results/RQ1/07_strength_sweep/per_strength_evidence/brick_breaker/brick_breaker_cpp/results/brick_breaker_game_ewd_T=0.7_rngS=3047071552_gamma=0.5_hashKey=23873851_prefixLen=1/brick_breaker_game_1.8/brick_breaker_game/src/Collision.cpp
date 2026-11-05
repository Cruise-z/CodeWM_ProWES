#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x position is within paddle's x range
    bool x_collision = (ball.getX() + ball.getWidth() >= paddle.getX()) && 
                       (ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position is within paddle's y range
    bool y_collision = (ball.getY() + ball.getHeight() >= paddle.getY()) && 
                       (ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x range
    bool x_collision = (ball.getX() + ball.getWidth() >= brick.getX()) && 
                       (ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position is within brick's y range
    bool y_collision = (ball.getY() + ball.getHeight() >= brick.getY()) && 
                       (ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true only if both x and y collisions occur
    return x_collision && y_collision && !brick.isDestroyed();
}