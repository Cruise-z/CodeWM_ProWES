#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Check collision between ball and paddle
bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get paddle properties
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Calculate closest point on paddle to ball
    float closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    float closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate squared distance
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

// Check collision between ball and brick
bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get brick properties
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Skip if brick is destroyed
    if (brick.is_destroyed()) {
        return false;
    }
    
    // Calculate closest point on brick to ball
    float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate squared distance
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

// Check collision between ball and walls (left, right, top)
bool Collision::detect_ball_walls(const Ball& ball) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Simple boundary checking - assuming window size of 800x600
    // Left wall
    if (ball_x - ball_radius <= 0) {
        return true;
    }
    
    // Right wall
    if (ball_x + ball_radius >= 800) {
        return true;
    }
    
    // Top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // Bottom wall - no collision detected here (ball falls through)
    return false;
}

// Handle collision response for ball and paddle
void Collision::handle_ball_paddle_collision(Ball& ball, const Paddle& paddle) {
    // Get ball and paddle properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Calculate where ball hits paddle (0.0 = left edge, 1.0 = right edge)
    float hit_pos = (ball_x - paddle_x) / paddle_width;
    
    // Modify ball velocity based on where it hits paddle
    // This creates a more realistic bounce effect
    float new_velocity_x = (hit_pos - 0.5f) * 10.0f;  // Horizontal velocity based on hit position
    float new_velocity_y = -std::abs(ball.get_velocity_y());  // Always bounce upward
    
    // Apply new velocities
    ball.set_velocity(new_velocity_x, new_velocity_y);
}

// Handle collision response for ball and brick
void Collision::handle_ball_brick_collision(Ball& ball, Brick& brick) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get brick properties
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Determine which side of the brick was hit
    // Calculate distances to each side
    float dist_left = std::abs(ball_x - brick_x);
    float dist_right = std::abs(ball_x - (brick_x + brick_width));
    float dist_top = std::abs(ball_y - brick_y);
    float dist_bottom = std::abs(ball_y - (brick_y + brick_height));
    
    // Find minimum distance
    float min_dist = std::min({dist_left, dist_right, dist_top, dist_bottom});
    
    // Change ball direction based on which side was hit
    if (min_dist == dist_left || min_dist == dist_right) {
        // Horizontal bounce (left or right side)
        ball.set_velocity(-ball.get_velocity_x(), ball.get_velocity_y());
    } else {
        // Vertical bounce (top or bottom side)
        ball.set_velocity(ball.get_velocity_x(), -ball.get_velocity_y());
    }
    
    // Destroy the brick when hit
    brick.destroy();
}