#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <string>

// Default constructor
Collision::Collision() = default;

// Destructor
Collision::~Collision() = default;

// Detect collision between ball and paddle
std::string Collision::detect_ball_paddle_collision(const Ball& ball, const Paddle& paddle) {
    // Get ball and paddle positions and dimensions
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = 5.0f; // Assuming a radius for collision detection
    
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Simple axis-aligned bounding box collision detection
    if (check_collision(ball_x, ball_y, ball_radius * 2, ball_radius * 2,
                        paddle_x, paddle_y, paddle_width, paddle_height)) {
        return "Collision detected between ball and paddle";
    }
    
    return "No collision";
}

// Detect collision between ball and brick
std::string Collision::detect_ball_brick_collision(const Ball& ball, const Brick& brick) {
    // Get ball and brick positions and dimensions
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = 5.0f; // Assuming a radius for collision detection
    
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Check if brick is destroyed
    if (brick.is_destroyed()) {
        return "Brick already destroyed";
    }
    
    // Simple axis-aligned bounding box collision detection
    if (check_collision(ball_x, ball_y, ball_radius * 2, ball_radius * 2,
                        brick_x, brick_y, brick_width, brick_height)) {
        return "Collision detected between ball and brick";
    }
    
    return "No collision";
}

// Detect collision between ball and walls
std::string Collision::detect_ball_wall_collision(const Ball& ball) {
    // Get ball position and velocity
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = 5.0f;
    
    // Simple boundary checking (assuming screen size of 800x600)
    // Left wall
    if (ball_x - ball_radius <= 0) {
        return "Collision with left wall";
    }
    
    // Right wall
    if (ball_x + ball_radius >= 800) {
        return "Collision with right wall";
    }
    
    // Top wall
    if (ball_y - ball_radius <= 0) {
        return "Collision with top wall";
    }
    
    // Bottom wall (game over condition)
    if (ball_y + ball_radius >= 600) {
        return "Collision with bottom wall";
    }
    
    return "No collision";
}

// Helper method to check collision between two rectangles
bool Collision::check_collision(float x1, float y1, float w1, float h1, 
                               float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}