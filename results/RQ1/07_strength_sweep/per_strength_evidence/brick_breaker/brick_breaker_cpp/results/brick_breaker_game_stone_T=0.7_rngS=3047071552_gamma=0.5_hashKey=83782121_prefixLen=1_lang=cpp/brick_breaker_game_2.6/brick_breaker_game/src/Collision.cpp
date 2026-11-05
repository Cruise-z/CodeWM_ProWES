#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Check if ball's x position intersects with paddle's x position
    bool x_collision = (ball.getX() >= paddle.getX() && 
                        ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position intersects with paddle's y position
    bool y_collision = (ball.getY() >= paddle.getY() && 
                        ball.getY() <= paddle.getY() + paddle.getHeight());
    
    // Return true if both x and y coordinates intersect
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Check if ball's x position intersects with brick's x position
    bool x_collision = (ball.getX() >= brick.getX() && 
                        ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position intersects with brick's y position
    bool y_collision = (ball.getY() >= brick.getY() && 
                        ball.getY() <= brick.getY() + brick.getHeight());
    
    // Return true if both x and y coordinates intersect
    return x_collision && y_collision;
}