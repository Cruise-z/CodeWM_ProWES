#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) {
    // Check if ball and paddle overlap horizontally
    bool horizontal_collision = (ball.get_x() + ball.get_radius() >= paddle.get_x()) &&
                                (ball.get_x() - ball.get_radius() <= paddle.get_x() + paddle.get_width());
    
    // Check if ball and paddle overlap vertically
    bool vertical_collision = (ball.get_y() + ball.get_radius() >= paddle.get_y()) &&
                              (ball.get_y() - ball.get_radius() <= paddle.get_y() + paddle.get_height());
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

// Detect collision between ball and brick
bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    // Skip collision check if brick is already destroyed
    if (brick.is_destroyed()) {
        return false;
    }
    
    // Check if ball and brick overlap horizontally
    bool horizontal_collision = (ball.get_x() + ball.get_radius() >= brick.get_x()) &&
                                (ball.get_x() - ball.get_radius() <= brick.get_x() + brick.get_width());
    
    // Check if ball and brick overlap vertically
    bool vertical_collision = (ball.get_y() + ball.get_radius() >= brick.get_y()) &&
                              (ball.get_y() - ball.get_radius() <= brick.get_y() + brick.get_height());
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

// Detect collision between ball and walls (left, right, top, bottom)
bool Collision::detect_wall_collision(const Ball& ball, double left, double right, double top, double bottom) {
    // Check if ball hits left or right wall
    bool left_right_collision = (ball.get_x() - ball.get_radius() <= left) ||
                                (ball.get_x() + ball.get_radius() >= right);
    
    // Check if ball hits top or bottom wall
    bool top_bottom_collision = (ball.get_y() - ball.get_radius() <= top) ||
                                (ball.get_y() + ball.get_radius() >= bottom);
    
    // Return true if collision with any wall occurs
    return left_right_collision || top_bottom_collision;
}