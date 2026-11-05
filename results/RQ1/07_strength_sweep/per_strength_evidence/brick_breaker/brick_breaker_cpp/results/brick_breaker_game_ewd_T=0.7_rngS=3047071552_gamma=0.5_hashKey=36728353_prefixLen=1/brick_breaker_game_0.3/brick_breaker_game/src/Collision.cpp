#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x-coordinate is within paddle's x-range
    bool x_collision = (ball.getX() + 5 >= paddle.getX() && 
                        ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's y-coordinate is within paddle's y-range
    bool y_collision = (ball.getY() + 5 >= paddle.getY() && 
                        ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x-coordinate is within brick's x-range
    bool x_collision = (ball.getX() + 5 >= brick.getX() && 
                        ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball's y-coordinate is within brick's y-range
    bool y_collision = (ball.getY() + 5 >= brick.getY() && 
                        ball.getY() <= brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    // Check if ball hits top or bottom wall
    return (ball.getY() <= 0 || ball.getY() >= window_height - 5);
}