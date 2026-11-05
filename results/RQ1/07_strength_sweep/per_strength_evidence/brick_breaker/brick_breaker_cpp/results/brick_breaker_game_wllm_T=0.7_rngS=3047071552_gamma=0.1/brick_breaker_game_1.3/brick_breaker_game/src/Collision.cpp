#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define static constant
const float Collision::kCollisionThreshold = 10.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = std::max(paddle_x - paddle_width/2, std::min(ball_x, paddle_x + paddle_width/2));
    float closest_y = std::max(paddle_y - paddle_height/2, std::min(ball_y, paddle_y + paddle_height/2));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closest_x = std::max(brick_x - brick_width/2, std::min(ball_x, brick_x + brick_width/2));
    float closest_y = std::max(brick_y - brick_height/2, std::min(ball_y, brick_y + brick_height/2));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    // Check collision with left and right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= window_width) {
        return true;
    }
    
    // Check collision with top and bottom walls
    if (ball_y - ball_radius <= 0 || ball_y + ball_radius >= window_height) {
        return true;
    }
    
    return false;
}