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
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int paddle_x = paddle.getPositionX();
    int paddle_y = paddle.getPositionY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Check if ball's x coordinate is within paddle's x bounds
    bool x_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
    
    // Check if ball's y coordinate is within paddle's y bounds
    bool y_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
    
    return x_collision && y_collision;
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
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int brick_x = brick.getPositionX();
    int brick_y = brick.getPositionY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Check if ball's x coordinate is within brick's x bounds
    bool x_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    
    // Check if ball's y coordinate is within brick's y bounds
    bool y_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    return x_collision && y_collision;
}