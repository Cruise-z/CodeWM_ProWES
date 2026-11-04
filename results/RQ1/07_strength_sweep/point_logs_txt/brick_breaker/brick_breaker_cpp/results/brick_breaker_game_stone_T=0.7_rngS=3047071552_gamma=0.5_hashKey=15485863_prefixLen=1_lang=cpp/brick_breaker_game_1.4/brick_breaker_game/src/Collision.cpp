#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Get paddle properties
    double paddle_x = paddle.get_x();
    double paddle_y = paddle.get_y();
    double paddle_width = paddle.get_width();
    double paddle_height = paddle.get_height();
    
    // Calculate the closest point on the paddle to the ball
    double closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    double closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt calculation
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred (distance <= ball radius)
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is already destroyed
    if (brick.is_destroyed()) {
        return false;
    }
    
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Get brick properties
    double brick_x = brick.get_x();
    double brick_y = brick.get_y();
    double brick_width = brick.get_width();
    double brick_height = brick.get_height();
    
    // Calculate the closest point on the brick to the ball
    double closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    double closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt calculation
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred (distance <= ball radius)
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detect_wall_collision(const Ball& ball) const {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Define screen boundaries (assuming 800x600 screen)
    const double SCREEN_WIDTH = 800.0;
    const double SCREEN_HEIGHT = 600.0;
    
    // Check collision with left, right, or top wall
    return (ball_x - ball_radius <= 0) ||  // Left wall
           (ball_x + ball_radius >= SCREEN_WIDTH) ||  // Right wall
           (ball_y - ball_radius <= 0);  // Top wall
}