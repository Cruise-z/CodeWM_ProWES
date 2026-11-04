#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x position is within paddle's x range
    bool x_collision = (ball.get_x() + ball.get_width() >= paddle.get_x()) &&
                       (ball.get_x() <= paddle.get_x() + paddle.get_width());
    
    // Check if ball's y position is within paddle's y range
    bool y_collision = (ball.get_y() + ball.get_height() >= paddle.get_y()) &&
                       (ball.get_y() <= paddle.get_y() + paddle.get_height());
    
    return x_collision && y_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x range
    bool x_collision = (ball.get_x() + ball.get_width() >= brick.get_x()) &&
                       (ball.get_x() <= brick.get_x() + brick.get_width());
    
    // Check if ball's y position is within brick's y range
    bool y_collision = (ball.get_y() + ball.get_height() >= brick.get_y()) &&
                       (ball.get_y() <= brick.get_y() + brick.get_height());
    
    // Only consider collision if brick is not destroyed
    return x_collision && y_collision && !brick.is_destroyed();
}