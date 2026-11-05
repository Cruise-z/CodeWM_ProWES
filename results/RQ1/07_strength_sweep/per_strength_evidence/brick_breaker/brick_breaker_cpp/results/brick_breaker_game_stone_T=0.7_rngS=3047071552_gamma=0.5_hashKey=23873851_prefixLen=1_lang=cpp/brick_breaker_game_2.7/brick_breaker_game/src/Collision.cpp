#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's horizontal bounds
    bool x_collision = (ball.getX() >= paddle.getX() && 
                        ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's vertical bounds
    bool y_collision = (ball.getY() >= paddle.getY() && 
                        ball.getY() <= paddle.getY() + paddle.getHeight());
    
    // Return true if both x and y coordinates are colliding
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's horizontal bounds
    bool x_collision = (ball.getX() >= brick.getX() && 
                        ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's vertical bounds
    bool y_collision = (ball.getY() >= brick.getY() && 
                        ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true if both x and y coordinates are colliding and brick is alive
    return x_collision && y_collision && brick.isAlive();
}