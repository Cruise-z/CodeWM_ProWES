#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 * 
 * Default constructor for the Collision class. No initialization
 * required as all methods are static and operate on provided objects.
 */
Collision::Collision() {}

/**
 * @brief Detect collision between ball and paddle
 * 
 * Determines whether the ball has collided with the paddle based on
 * their positions and dimensions. Uses axis-aligned bounding box (AABB)
 * collision detection.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Get paddle properties
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    float closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt operation
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Determines whether the ball has collided with a brick based on
 * their positions and dimensions. Uses axis-aligned bounding box (AABB)
 * collision detection.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Only check collision if brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Get brick properties
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt operation
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}