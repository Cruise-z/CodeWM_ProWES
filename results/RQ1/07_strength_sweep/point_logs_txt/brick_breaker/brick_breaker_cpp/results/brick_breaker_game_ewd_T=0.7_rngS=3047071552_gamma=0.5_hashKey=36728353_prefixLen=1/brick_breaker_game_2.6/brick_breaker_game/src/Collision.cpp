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
 * @return true if collision is detected
 * @return false if no collision is detected
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    
    // Get paddle position and dimensions
    int paddle_x = paddle.getPositionX();
    int paddle_y = paddle.getPositionY();
    int paddle_width = 80;  // Assuming fixed width as per Paddle constructor
    int paddle_height = 10; // Assuming fixed height as per Paddle constructor
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x >= paddle_x && 
            ball_x <= paddle_x + paddle_width &&
            ball_y >= paddle_y && 
            ball_y <= paddle_y + paddle_height);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision is detected
 * @return false if no collision is detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    
    // Get brick position and dimensions
    int brick_x = brick.getPositionX();
    int brick_y = brick.getPositionY();
    int brick_width = 60;   // Assuming fixed width for bricks
    int brick_height = 20;  // Assuming fixed height for bricks
    
    // Simple axis-aligned bounding box collision detection
    return (ball_x >= brick_x && 
            ball_x <= brick_x + brick_width &&
            ball_y >= brick_y && 
            ball_y <= brick_y + brick_height);
}