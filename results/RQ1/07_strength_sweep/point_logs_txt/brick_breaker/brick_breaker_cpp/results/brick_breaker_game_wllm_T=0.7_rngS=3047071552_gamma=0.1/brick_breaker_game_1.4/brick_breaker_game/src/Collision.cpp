#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Define static constant
const float Collision::kCollisionThreshold = 5.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Calculate the distance between ball and paddle centers
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    
    // Get dimensions
    float ball_radius = 10.0f; // Assuming default radius from header
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = std::max(paddle_x - paddle_width / 2.0f, 
                              std::min(ball_x, paddle_x + paddle_width / 2.0f));
    float closest_y = std::max(paddle_y - paddle_height / 2.0f, 
                              std::min(ball_y, paddle_y + paddle_height / 2.0f));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Calculate the distance between ball and brick centers
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    
    // Get dimensions
    float ball_radius = 10.0f; // Assuming default radius from header
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    float closest_x = std::max(brick_x - brick_width / 2.0f, 
                              std::min(ball_x, brick_x + brick_width / 2.0f));
    float closest_y = std::max(brick_y - brick_height / 2.0f, 
                              std::min(ball_y, brick_y + brick_height / 2.0f));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming default radius from header
    
    // Check if ball hits any wall
    return (ball_x - ball_radius <= 0) || 
           (ball_x + ball_radius >= window_width) ||
           (ball_y - ball_radius <= 0) || 
           (ball_y + ball_radius >= window_height);
}