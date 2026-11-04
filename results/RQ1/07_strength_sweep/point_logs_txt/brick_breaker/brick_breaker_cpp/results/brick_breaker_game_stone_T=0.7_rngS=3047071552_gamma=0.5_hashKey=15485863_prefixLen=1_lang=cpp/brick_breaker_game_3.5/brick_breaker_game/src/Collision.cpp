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
    
    // Calculate the closest point on the paddle to the ball
    double closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    double closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt operation
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred (distance <= radius)
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    // Skip if brick is already destroyed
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
    
    // Calculate squared distance to avoid sqrt operation
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred (distance <= radius)
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detect_ball_walls(const Ball& ball, double window_width, double window_height) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Check collision with left or right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= window_width) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // No collision with walls
    return false;
}