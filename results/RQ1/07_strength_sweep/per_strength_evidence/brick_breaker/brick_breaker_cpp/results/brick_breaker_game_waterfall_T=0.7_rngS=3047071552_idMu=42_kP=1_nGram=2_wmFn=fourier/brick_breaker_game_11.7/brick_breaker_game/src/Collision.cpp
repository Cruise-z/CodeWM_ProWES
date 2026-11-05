/*
 * Collision.cpp
 *
 * Implementation of the Collision class which handles collision detection
 * between game entities such as the ball and paddles or bricks.
 */

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between a ball and a paddle.
 * 
 * Checks if the ball and paddle overlap based on their positions and dimensions.
 * 
 * @param ball Reference to the Ball instance.
 * @param paddle Reference to the Paddle instance.
 * @return true If a collision is detected.
 * @return false If no collision is detected.
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    Position ball_pos = ball.getPosition();
    Position paddle_pos = paddle.getPosition();
    
    // Check if ball's x coordinate is within paddle's x boundaries
    bool x_collision = (ball_pos.x >= paddle_pos.x && 
                        ball_pos.x <= paddle_pos.x + paddle.width_);
    
    // Check if ball's y coordinate is within paddle's y boundaries
    bool y_collision = (ball_pos.y >= paddle_pos.y && 
                        ball_pos.y <= paddle_pos.y + paddle.height_);
    
    return x_collision && y_collision;
}

/**
 * @brief Detect collision between a ball and a brick.
 * 
 * Checks if the ball and brick overlap based on their positions and dimensions.
 * 
 * @param ball Reference to the Ball instance.
 * @param brick Reference to the Brick instance.
 * @return true If a collision is detected.
 * @return false If no collision is detected.
 */
bool Collision::detect(const Ball& ball, const Brick& brick) {
    Position ball_pos = ball.getPosition();
    Position brick_pos = brick.getPosition();
    
    // Check if ball's x coordinate is within brick's x boundaries
    bool x_collision = (ball_pos.x >= brick_pos.x && 
                        ball_pos.x <= brick_pos.x + brick.width_);
    
    // Check if ball's y coordinate is within brick's y boundaries
    bool y_collision = (ball_pos.y >= brick_pos.y && 
                        ball_pos.y <= brick_pos.y + brick.height_);
    
    return x_collision && y_collision;
}