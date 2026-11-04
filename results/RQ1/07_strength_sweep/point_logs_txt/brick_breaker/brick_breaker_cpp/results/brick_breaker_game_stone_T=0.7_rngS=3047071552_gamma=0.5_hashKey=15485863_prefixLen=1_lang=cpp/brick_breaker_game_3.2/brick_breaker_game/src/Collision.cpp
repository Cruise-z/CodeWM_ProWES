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
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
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
    
    // Skip collision check if brick is destroyed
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
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Check collision between ball and walls (left, right, top)
bool Collision::detect_ball_walls(const Ball& ball) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Simple boundary checking - assuming screen boundaries at 0 and 800 for x, 0 and 600 for y
    // These values should be defined elsewhere in a real implementation
    const float SCREEN_WIDTH = 800.0f;
    const float SCREEN_HEIGHT = 600.0f;
    
    // Check collision with left, right, or top walls
    return (ball_x - ball_radius <= 0) || 
           (ball_x + ball_radius >= SCREEN_WIDTH) || 
           (ball_y - ball_radius <= 0);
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
    
    // Calculate where the ball hits the paddle (0.0 = left edge, 1.0 = right edge)
    float hit_pos = (ball_x - paddle_x) / paddle_width;
    
    // Normalize hit position to [-1, 1] range for angle calculation
    float normalized_hit = (hit_pos - 0.5f) * 2.0f;
    
    // Calculate new ball velocity based on where it hits the paddle
    // We'll make the angle depend on where the ball hits the paddle
    float new_velocity_x = normalized_hit * 5.0f;  // Horizontal speed
    float new_velocity_y = -std::abs(ball.get_velocity_y());  // Always bounce upward
    
    // Apply new velocity
    ball.set_velocity(new_velocity_x, new_velocity_y);
}

// Handle collision response for ball and brick
void Collision::handle_ball_brick_collision(Ball& ball, Brick& brick) {
    // Mark brick as destroyed
    brick.destroy();
    
    // Reverse ball velocity vertically
    float current_velocity_y = ball.get_velocity_y();
    ball.set_velocity(ball.get_velocity_x(), -current_velocity_y);
}