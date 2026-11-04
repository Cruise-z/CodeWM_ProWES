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
 * Checks if the ball and paddle are colliding based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getPositionX();
    float ball_y = ball.getPositionY();
    float paddle_x = paddle.getPositionX();
    float paddle_y = paddle.getPositionY();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x >= paddle_x && 
                                ball_x <= paddle_x + kPaddleWidth);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y >= paddle_y && 
                              ball_y <= paddle_y + kPaddleHeight);
    
    return horizontal_collision && vertical_collision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick are colliding based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getPositionX();
    float ball_y = ball.getPositionY();
    float brick_x = brick.getPositionX();
    float brick_y = brick.getPositionY();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontal_collision = (ball_x >= brick_x && 
                                ball_x <= brick_x + kBrickWidth);
    
    // Check if ball is within brick's vertical bounds
    bool vertical_collision = (ball_y >= brick_y && 
                              ball_y <= brick_y + kBrickHeight);
    
    return horizontal_collision && vertical_collision;
}