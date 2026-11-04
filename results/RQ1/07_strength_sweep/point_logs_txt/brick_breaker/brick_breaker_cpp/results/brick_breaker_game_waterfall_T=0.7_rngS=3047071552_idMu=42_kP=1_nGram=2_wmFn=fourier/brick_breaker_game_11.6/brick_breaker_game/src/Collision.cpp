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
 * @param ball Reference to the Ball object
 * @param paddle Reference to the Paddle object
 * @return true If collision is detected
 * @return false If no collision is detected
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    Position ball_pos = ball.getPosition();
    Position paddle_pos = paddle.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Ball radius is assumed to be 5.0f based on typical pong implementations
    const float ball_radius = 5.0f;
    
    // Check if ball's center is within paddle's bounds
    if (ball_pos.x + ball_radius >= paddle_pos.x &&
        ball_pos.x - ball_radius <= paddle_pos.x + 20.0f && // paddle width = 20.0f
        ball_pos.y + ball_radius >= paddle_pos.y &&
        ball_pos.y - ball_radius <= paddle_pos.y + 100.0f) { // paddle height = 100.0f
        return true;
    }
    
    return false;
}

/**
 * @brief Detect collision between a ball and a brick.
 * 
 * Checks if the ball and brick overlap based on their positions and dimensions.
 * 
 * @param ball Reference to the Ball object
 * @param brick Reference to the Brick object
 * @return true If collision is detected
 * @return false If no collision is detected
 */
bool Collision::detect(const Ball& ball, const Brick& brick) {
    Position ball_pos = ball.getPosition();
    Position brick_pos = brick.getPosition();
    
    // Simple axis-aligned bounding box collision detection
    // Ball radius is assumed to be 5.0f based on typical pong implementations
    const float ball_radius = 5.0f;
    
    // Check if ball's center is within brick's bounds
    if (ball_pos.x + ball_radius >= brick_pos.x &&
        ball_pos.x - ball_radius <= brick_pos.x + 80.0f && // brick width = 80.0f
        ball_pos.y + ball_radius >= brick_pos.y &&
        ball_pos.y - ball_radius <= brick_pos.y + 30.0f) { // brick height = 30.0f
        return true;
    }
    
    return false;
}