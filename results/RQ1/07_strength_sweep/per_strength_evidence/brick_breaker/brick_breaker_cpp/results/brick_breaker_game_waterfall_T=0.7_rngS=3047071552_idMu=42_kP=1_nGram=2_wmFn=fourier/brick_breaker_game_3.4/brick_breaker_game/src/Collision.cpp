#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

const float kEpsilon = 1e-6f;

bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get paddle properties
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    float closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate distance squared
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) const {
    // Only check collision if brick is not destroyed
    if (brick.is_destroyed()) {
        return false;
    }
    
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get brick properties
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Calculate the closest point on the brick to the ball
    float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate distance squared
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

bool Collision::detect_wall_collision(const Ball& ball) const {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Define screen boundaries (assuming a typical game screen size)
    const float screen_width = 800.0f;
    const float screen_height = 600.0f;
    
    // Check collision with left or right walls
    if ((ball_x - ball_radius <= 0.0f) || (ball_x + ball_radius >= screen_width)) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0.0f) {
        return true;
    }
    
    // No collision with walls
    return false;
}