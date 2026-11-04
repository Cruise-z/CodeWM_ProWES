#include "Collision.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Get ball properties
    int32_t ball_x = ball.getX();
    int32_t ball_y = ball.getY();
    uint32_t ball_radius = ball.getRadius();
    
    // Get paddle properties
    int32_t paddle_x = paddle.getX();
    int32_t paddle_y = paddle.getY();
    int32_t paddle_width = paddle.getWidth();
    int32_t paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    int32_t closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    int32_t closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    int32_t distance_x = ball_x - closest_x;
    int32_t distance_y = ball_y - closest_y;
    
    // Calculate squared distance
    int32_t distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared <= static_cast<int32_t>(ball_radius) * ball_radius;
}

bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Get ball properties
    int32_t ball_x = ball.getX();
    int32_t ball_y = ball.getY();
    uint32_t ball_radius = ball.getRadius();
    
    // Get brick properties
    int32_t brick_x = brick.getX();
    int32_t brick_y = brick.getY();
    int32_t brick_width = brick.getWidth();
    int32_t brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    int32_t closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    int32_t closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    int32_t distance_x = ball_x - closest_x;
    int32_t distance_y = ball_y - closest_y;
    
    // Calculate squared distance
    int32_t distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared <= static_cast<int32_t>(ball_radius) * ball_radius;
}