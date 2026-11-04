#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Collision detection between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x position is within paddle's x range
    bool x_collision = (ball.getX() + ball.getRadius() >= paddle.getX()) && 
                       (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position is within paddle's y range
    bool y_collision = (ball.getY() + ball.getRadius() >= paddle.getY()) && 
                       (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

// Collision detection between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x range
    bool x_collision = (ball.getX() + ball.getRadius() >= brick.getX()) && 
                       (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position is within brick's y range
    bool y_collision = (ball.getY() + ball.getRadius() >= brick.getY()) && 
                       (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    // Return true only if brick is not destroyed and both x and y collisions occur
    return !brick.isDestroyed() && x_collision && y_collision;
}

// Collision detection between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check if ball hits left or right wall
    bool left_wall_collision = (ball.getX() - ball.getRadius() <= 0);
    bool right_wall_collision = (ball.getX() + ball.getRadius() >= screenWidth);
    
    // Check if ball hits top wall
    bool top_wall_collision = (ball.getY() - ball.getRadius() <= 0);
    
    // Return true if any wall collision occurs
    return left_wall_collision || right_wall_collision || top_wall_collision;
}