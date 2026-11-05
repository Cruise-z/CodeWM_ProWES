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
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

// Check collision between ball and walls (left, right, top)
bool Collision::detect_ball_walls(const Ball& ball) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Screen boundaries (assuming screen size of 800x600)
    const float SCREEN_WIDTH = 800.0f;
    const float SCREEN_HEIGHT = 600.0f;
    
    // Check collision with left, right, or top wall
    return (ball_x - ball_radius <= 0) || 
           (ball_x + ball_radius >= SCREEN_WIDTH) || 
           (ball_y - ball_radius <= 0);
}

// Handle collision response for ball and paddle
void Collision::handle_ball_paddle_collision(Ball& ball, const Paddle& paddle) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get paddle properties
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Calculate the point of contact
    float contact_x = ball_x;
    float contact_y = ball_y;
    
    // Determine which side of the paddle was hit
    float paddle_center_y = paddle_y + paddle_height / 2.0f;
    
    // Simple bounce effect - reverse Y velocity
    float current_velocity_y = ball.get_velocity_y();
    ball.set_velocity(ball.get_velocity_x(), -current_velocity_y);
    
    // Adjust X velocity based on where the ball hits the paddle
    // This creates a more realistic angle of reflection
    float hit_pos = (contact_y - paddle_y) / paddle_height;
    float bounce_angle = (hit_pos - 0.5f) * 2.0f; // Range: -1 to 1
    
    // Modify horizontal velocity based on where the ball hits the paddle
    float new_velocity_x = bounce_angle * 10.0f; // Arbitrary scaling factor
    ball.set_velocity(new_velocity_x, ball.get_velocity_y());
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
    
    // Destroy the brick
    brick.destroy();
    
    // Simple bounce effect - reverse Y velocity
    float current_velocity_y = ball.get_velocity_y();
    ball.set_velocity(ball.get_velocity_x(), -current_velocity_y);
}