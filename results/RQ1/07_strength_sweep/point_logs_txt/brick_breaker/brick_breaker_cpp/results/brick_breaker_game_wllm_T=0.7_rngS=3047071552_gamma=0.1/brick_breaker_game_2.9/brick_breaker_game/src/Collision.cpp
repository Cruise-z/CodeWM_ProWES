#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define the collision threshold constant
const float Collision::kCollisionThreshold = 5.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f;  // Assuming ball radius is 10
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = max(paddle_x, min(ball_x, paddle_x + paddle_width));
    float closest_y = max(paddle_y, min(ball_y, paddle_y + paddle_height));
    
    // Calculate the distance between the ball's center and this closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // If the distance is less than the ball's radius, they are colliding
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    return distance_squared < (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball and brick positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f;  // Assuming ball radius is 10
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    float closest_x = max(brick_x, min(ball_x, brick_x + brick_width));
    float closest_y = max(brick_y, min(ball_y, brick_y + brick_height));
    
    // Calculate the distance between the ball's center and this closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // If the distance is less than the ball's radius, they are colliding
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    return distance_squared < (ball_radius * ball_radius);
}

// Detect collision between ball and game boundaries
int Collision::detectBoundaryCollision(const Ball& ball, float screen_width, float screen_height) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f;  // Assuming ball radius is 10
    
    // Check for collision with top boundary
    if (ball_y - ball_radius <= 0) {
        return 1;  // Top boundary
    }
    
    // Check for collision with bottom boundary
    if (ball_y + ball_radius >= screen_height) {
        return 2;  // Bottom boundary
    }
    
    // Check for collision with left boundary
    if (ball_x - ball_radius <= 0) {
        return 3;  // Left boundary
    }
    
    // Check for collision with right boundary
    if (ball_x + ball_radius >= screen_width) {
        return 4;  // Right boundary
    }
    
    // No boundary collision
    return 0;
}