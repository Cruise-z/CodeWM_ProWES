#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    return (ball.get_x() + ball.get_radius() > paddle.get_x() &&
            ball.get_x() - ball.get_radius() < paddle.get_x() + paddle.get_width() &&
            ball.get_y() + ball.get_radius() > paddle.get_y() &&
            ball.get_y() - ball.get_radius() < paddle.get_y() + paddle.get_height());
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    return (ball.get_x() + ball.get_radius() > brick.get_x() &&
            ball.get_x() - ball.get_radius() < brick.get_x() + brick.get_width() &&
            ball.get_y() + ball.get_radius() > brick.get_y() &&
            ball.get_y() - ball.get_radius() < brick.get_y() + brick.get_height());
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detect_wall_collision(const Ball& ball) const {
    // Check if ball hits left, right, or top walls
    return (ball.get_x() - ball.get_radius() <= 0 ||  // Left wall
            ball.get_x() + ball.get_radius() >= 800 ||  // Right wall
            ball.get_y() - ball.get_radius() <= 0);     // Top wall
}

// Handle collision response for ball and paddle
void Collision::handle_paddle_collision(Ball& ball, const Paddle& paddle) const {
    // Bounce the ball upward when hitting the paddle
    ball.set_velocity_y(-ball.get_velocity_y());
    
    // Add some horizontal movement based on where the ball hits the paddle
    float hit_pos = (ball.get_x() - paddle.get_x()) / paddle.get_width();
    float new_velocity_x = (hit_pos - 0.5f) * 4.0f;  // Scale the effect
    ball.set_velocity_x(new_velocity_x);
}

// Handle collision response for ball and brick
void Collision::handle_brick_collision(Ball& ball, Brick& brick) const {
    // Destroy the brick
    brick.destroy();
    
    // Reverse ball's vertical direction
    ball.set_velocity_y(-ball.get_velocity_y());
}