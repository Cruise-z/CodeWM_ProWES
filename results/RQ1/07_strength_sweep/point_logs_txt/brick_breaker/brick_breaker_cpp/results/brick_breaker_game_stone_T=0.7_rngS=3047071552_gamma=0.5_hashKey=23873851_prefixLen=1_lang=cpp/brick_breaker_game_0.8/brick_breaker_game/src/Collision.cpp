#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Default value for collision tolerance
const float Collision::kCollisionTolerance = 5.0f;

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = Ball::kRadius;
    
    // Get paddle properties
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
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
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = Ball::kRadius;
    
    // Get brick properties
    float brick_x = brick.getX();
    float brick_y = brick.getY();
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
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Handle collision response for ball and paddle
void Collision::respondToPaddleCollision(Ball& ball) const {
    // Reverse the Y velocity to bounce the ball upward
    ball.reverseYVelocity();
}

// Handle collision response for ball and brick
void Collision::respondToBrickCollision(Ball& ball) const {
    // For simplicity, we'll just reverse the Y velocity
    // In a more sophisticated implementation, we might determine
    // which side of the brick was hit and adjust velocity accordingly
    ball.reverseYVelocity();
}