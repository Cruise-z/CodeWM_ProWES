#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() {}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball and paddle overlap horizontally
    bool horizontal_collision = (ball.getX() + ball.getWidth() >= paddle.getX()) &&
                                (ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball and paddle overlap vertically
    bool vertical_collision = (ball.getY() + ball.getHeight() >= paddle.getY()) &&
                              (ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball and brick overlap horizontally
    bool horizontal_collision = (ball.getX() + ball.getWidth() >= brick.getX()) &&
                                (ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball and brick overlap vertically
    bool vertical_collision = (ball.getY() + ball.getHeight() >= brick.getY()) &&
                              (ball.getY() <= brick.getY() + brick.getHeight());
    
    return horizontal_collision && vertical_collision;
}

bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    // Check if ball hits top or bottom wall
    return (ball.getY() <= 0) || (ball.getY() + ball.getHeight() >= window_height);
}