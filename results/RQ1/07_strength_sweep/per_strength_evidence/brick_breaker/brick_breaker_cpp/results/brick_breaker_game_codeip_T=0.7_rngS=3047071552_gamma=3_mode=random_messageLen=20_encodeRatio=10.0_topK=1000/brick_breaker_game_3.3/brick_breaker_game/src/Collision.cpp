#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * @param ball Reference to the ball entity
 * @param paddle Reference to the paddle entity
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get paddle properties
    double paddle_x = paddle.getX();
    double paddle_y = paddle.getY();
    double paddle_width = paddle.getWidth();
    double paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    double closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    double closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

/**
 * @brief Detect collision between ball and brick
 * @param ball Reference to the ball entity
 * @param brick Reference to the brick entity
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get brick properties
    double brick_x = brick.getX();
    double brick_y = brick.getY();
    double brick_width = brick.getWidth();
    double brick_height = brick.getHeight();
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    double closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    double closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}