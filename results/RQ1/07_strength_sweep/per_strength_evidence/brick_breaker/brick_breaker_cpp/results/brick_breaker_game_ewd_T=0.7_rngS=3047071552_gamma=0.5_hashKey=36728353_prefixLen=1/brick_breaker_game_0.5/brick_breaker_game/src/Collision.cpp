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
    float closest_x = ball_x;
    float closest_y = ball_y;
    
    // Clamp the ball's x coordinate to the paddle's x range
    if (ball_x < paddle_x) {
        closest_x = paddle_x;
    } else if (ball_x > paddle_x + paddle_width) {
        closest_x = paddle_x + paddle_width;
    }
    
    // Clamp the ball's y coordinate to the paddle's y range
    if (ball_y < paddle_y) {
        closest_y = paddle_y;
    } else if (ball_y > paddle_y + paddle_height) {
        closest_y = paddle_y + paddle_height;
    }
    
    // Calculate the distance between the ball's center and the closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate the squared distance (to avoid sqrt computation)
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if the distance is less than or equal to the ball's radius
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
    // Only check collision if the brick is not destroyed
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
    float closest_x = ball_x;
    float closest_y = ball_y;
    
    // Clamp the ball's x coordinate to the brick's x range
    if (ball_x < brick_x) {
        closest_x = brick_x;
    } else if (ball_x > brick_x + brick_width) {
        closest_x = brick_x + brick_width;
    }
    
    // Clamp the ball's y coordinate to the brick's y range
    if (ball_y < brick_y) {
        closest_y = brick_y;
    } else if (ball_y > brick_y + brick_height) {
        closest_y = brick_y + brick_height;
    }
    
    // Calculate the distance between the ball's center and the closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate the squared distance (to avoid sqrt computation)
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if the distance is less than or equal to the ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}