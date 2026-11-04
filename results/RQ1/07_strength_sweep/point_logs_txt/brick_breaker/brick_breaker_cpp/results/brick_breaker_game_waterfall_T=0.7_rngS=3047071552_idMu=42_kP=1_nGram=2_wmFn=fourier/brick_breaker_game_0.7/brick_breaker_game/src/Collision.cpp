#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball and paddle overlap horizontally
    bool horizontal_collision = (ball.getX() + COLLISION_THRESHOLD_X_ >= paddle.getX()) &&
                                (ball.getX() - COLLISION_THRESHOLD_X_ <= paddle.getX() + paddle.getWidth());
    
    // Check if ball and paddle overlap vertically
    bool vertical_collision = (ball.getY() + COLLISION_THRESHOLD_Y_ >= paddle.getY()) &&
                              (ball.getY() - COLLISION_THRESHOLD_Y_ <= paddle.getY() + paddle.getHeight());
    
    return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball and brick overlap horizontally
    bool horizontal_collision = (ball.getX() + COLLISION_THRESHOLD_X_ >= brick.getX()) &&
                                (ball.getX() - COLLISION_THRESHOLD_X_ <= brick.getX() + brick.getWidth());
    
    // Check if ball and brick overlap vertically
    bool vertical_collision = (ball.getY() + COLLISION_THRESHOLD_Y_ >= brick.getY()) &&
                              (ball.getY() - COLLISION_THRESHOLD_Y_ <= brick.getY() + brick.getHeight());
    
    // Only consider collision if brick is not destroyed
    return horizontal_collision && vertical_collision && !brick.isDestroyed();
}

bool Collision::detectWallCollision(const Ball& ball, float window_height) const {
    // Check if ball hits top or bottom wall
    return (ball.getY() - COLLISION_THRESHOLD_Y_ <= 0) || 
           (ball.getY() + COLLISION_THRESHOLD_Y_ >= window_height);
}