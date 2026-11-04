#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Get paddle properties
    double paddle_x = paddle.get_x();
    double paddle_y = paddle.get_y();
    double paddle_width = paddle.get_width();
    double paddle_height = paddle.get_height();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= paddle_x) && 
                                (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= paddle_y) && 
                              (ball_y - ball_radius <= paddle_y + paddle_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

// Detect collision between ball and brick
bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Get brick properties
    double brick_x = brick.get_x();
    double brick_y = brick.get_y();
    double brick_width = brick.get_width();
    double brick_height = brick.get_height();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= brick_x) && 
                                (ball_x - ball_radius <= brick_x + brick_width);
    
    // Check if ball is within brick's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= brick_y) && 
                              (ball_y - ball_radius <= brick_y + brick_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

// Detect collision between ball and walls (left, right, top, bottom)
bool Collision::detect_ball_walls(const Ball& ball, double window_width, double window_height) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Check collision with left wall
    if (ball_x - ball_radius <= 0) {
        return true;
    }
    
    // Check collision with right wall
    if (ball_x + ball_radius >= window_width) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // Check collision with bottom wall
    if (ball_y + ball_radius >= window_height) {
        return true;
    }
    
    // No collision detected
    return false;
}