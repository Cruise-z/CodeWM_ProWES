#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Construct a new Collision object
 */
Collision::Collision() = default;

/**
 * @brief Destroy the Collision object
 */
Collision::~Collision() = default;

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball has collided with the paddle based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball's center is within paddle's bounds
    if (ball_x + ball_radius >= paddle_x && 
        ball_x - ball_radius <= paddle_x + paddle_width &&
        ball_y + ball_radius >= paddle_y && 
        ball_y - ball_radius <= paddle_y + paddle_height) {
        return true;
    }
    
    return false;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball's center is within brick's bounds
    if (ball_x + ball_radius >= brick_x && 
        ball_x - ball_radius <= brick_x + brick_width &&
        ball_y + ball_radius >= brick_y && 
        ball_y - ball_radius <= brick_y + brick_height) {
        return true;
    }
    
    return false;
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the game boundaries (walls).
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return bool True if collision with wall detected, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    // Check collision with left and right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screenWidth) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // No collision with bottom wall (ball falls through)
    return false;
}

/**
 * @brief Handle collision response between ball and paddle
 * 
 * Updates the ball's velocity when it collides with the paddle.
 * 
 * @param ball Reference to the ball object to modify
 * @param paddle Reference to the paddle object
 */
void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse Y velocity when hitting paddle
    ball.reverseYVelocity();
    
    // Optionally add some horizontal movement based on where the ball hits the paddle
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float paddle_x = paddle.getX();
    float paddle_width = paddle.getWidth();
    
    // Calculate where the ball hits the paddle (relative to center)
    float hit_position = (ball_x - paddle_x) / paddle_width;
    
    // Adjust horizontal velocity based on hit position (-1.0 to 1.0)
    float new_velocity_x = (hit_position - 0.5f) * 4.0f; // Scale factor for more dramatic effect
    ball.setVelocity(new_velocity_x, ball.getVelocityY());
}

/**
 * @brief Handle collision response between ball and brick
 * 
 * Updates the ball's velocity when it collides with a brick and marks
 * the brick as destroyed.
 * 
 * @param ball Reference to the ball object to modify
 * @param brick Reference to the brick object to destroy
 */
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Reverse Y velocity when hitting brick
    ball.reverseYVelocity();
    
    // Mark brick as destroyed
    brick.destroy();
}

/**
 * @brief Handle collision response between ball and walls
 * 
 * Updates the ball's velocity when it collides with a wall.
 * 
 * @param ball Reference to the ball object to modify
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 */
void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10
    
    // Handle collision with left/right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screenWidth) {
        ball.reverseXVelocity();
    }
    
    // Handle collision with top wall
    if (ball_y - ball_radius <= 0) {
        ball.reverseYVelocity();
    }
    
    // Bottom wall collision does not reverse Y velocity (ball falls through)
}