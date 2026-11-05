#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x position is within paddle's x bounds
    bool x_collision = (ball.getX() + 10.0f >= paddle.getX()) && 
                       (ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y position is within paddle's y bounds
    bool y_collision = (ball.getY() + 10.0f >= paddle.getY()) && 
                       (ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x bounds
    bool x_collision = (ball.getX() + 10.0f >= brick.getX()) && 
                       (ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y position is within brick's y bounds
    bool y_collision = (ball.getY() + 10.0f >= brick.getY()) && 
                       (ball.getY() <= brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detectWallCollision(const Ball& ball, float windowHeight) const {
    // Check if ball hits top or bottom wall
    return (ball.getY() <= 0.0f) || (ball.getY() + 10.0f >= windowHeight);
}