#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x position is within paddle's x range
    bool x_collision = (ball.get_x() + ball.get_radius() >= paddle.get_x()) &&
                       (ball.get_x() - ball.get_radius() <= paddle.get_x() + paddle.get_width());
    
    // Check if ball's y position is within paddle's y range
    bool y_collision = (ball.get_y() + ball.get_radius() >= paddle.get_y()) &&
                       (ball.get_y() - ball.get_radius() <= paddle.get_y() + paddle.get_height());
    
    return x_collision && y_collision;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x position is within brick's x range
    bool x_collision = (ball.get_x() + ball.get_radius() >= brick.get_x()) &&
                       (ball.get_x() - ball.get_radius() <= brick.get_x() + brick.get_width());
    
    // Check if ball's y position is within brick's y range
    bool y_collision = (ball.get_y() + ball.get_radius() >= brick.get_y()) &&
                       (ball.get_y() - ball.get_radius() <= brick.get_y() + brick.get_height());
    
    return x_collision && y_collision;
}

// Detects collision between ball and walls (left/right/top/bottom)
bool Collision::detect_wall_collision(const Ball& ball, double window_width, double window_height) const {
    // Check for left or right wall collision
    if (ball.get_x() - ball.get_radius() <= 0 || ball.get_x() + ball.get_radius() >= window_width) {
        return true;
    }
    
    // Check for top or bottom wall collision
    if (ball.get_y() - ball.get_radius() <= 0 || ball.get_y() + ball.get_radius() >= window_height) {
        return true;
    }
    
    return false;
}