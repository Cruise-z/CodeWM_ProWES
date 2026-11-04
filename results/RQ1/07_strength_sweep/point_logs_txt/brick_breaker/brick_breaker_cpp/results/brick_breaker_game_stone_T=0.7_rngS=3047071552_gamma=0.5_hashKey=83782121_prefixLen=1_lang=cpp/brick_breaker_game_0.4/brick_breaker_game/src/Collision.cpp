#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle and returns true if so.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= paddle_x) && 
                                (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= paddle_y) && 
                              (ball_y - ball_radius <= paddle_y + paddle_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick and returns true if so.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball and brick positions and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Calculate the closest point on the brick to the ball
    float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball's center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate squared distance to avoid sqrt operation
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if distance is less than or equal to ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the boundaries of the game area.
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with wall detected, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Check collision with left, right, and top walls
    return (ball_x - ball_radius <= 0) || 
           (ball_x + ball_radius >= screenWidth) || 
           (ball_y - ball_radius <= 0);
}