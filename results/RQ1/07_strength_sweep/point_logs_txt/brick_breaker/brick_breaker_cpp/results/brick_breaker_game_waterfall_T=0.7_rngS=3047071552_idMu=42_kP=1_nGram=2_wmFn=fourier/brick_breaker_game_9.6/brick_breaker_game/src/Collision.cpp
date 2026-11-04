/*
 * Collision.cpp
 *
 * Implementation of the Collision class which handles collision detection
 * between game entities.
 */

#include "Collision.h"
#include <algorithm>

/**
 * @brief Private constructor to prevent instantiation
 */
Collision::Collision() {
    // Constructor intentionally left empty
}

/**
 * @brief Detect collision between a ball and a paddle.
 *
 * This method determines whether the ball and paddle are currently
 * overlapping or touching based on their positions and dimensions.
 *
 * @param ball Reference to the Ball object to check.
 * @param paddle Reference to the Paddle object to check.
 * @return true If a collision is detected between the ball and paddle.
 * @return false If no collision is detected between the ball and paddle.
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Get positions and dimensions
    auto ball_pos = ball.getPosition();
    auto paddle_pos = paddle.getPosition();
    
    // Define ball radius (assuming circular ball)
    const int ball_radius = 5;
    
    // Define paddle dimensions (from header file)
    const int paddle_width = 10;
    const int paddle_height = 50;
    
    // Calculate boundaries for collision detection
    int ball_left = ball_pos.first - ball_radius;
    int ball_right = ball_pos.first + ball_radius;
    int ball_top = ball_pos.second - ball_radius;
    int ball_bottom = ball_pos.second + ball_radius;
    
    int paddle_left = paddle_pos.first;
    int paddle_right = paddle_pos.first + paddle_width;
    int paddle_top = paddle_pos.second;
    int paddle_bottom = paddle_pos.second + paddle_height;
    
    // Check if rectangles overlap
    return ball_left < paddle_right &&
           ball_right > paddle_left &&
           ball_top < paddle_bottom &&
           ball_bottom > paddle_top;
}

/**
 * @brief Detect collision between a ball and a brick.
 *
 * This method determines whether the ball and brick are currently
 * overlapping or touching based on their positions and dimensions.
 *
 * @param ball Reference to the Ball object to check.
 * @param brick Reference to the Brick object to check.
 * @return true If a collision is detected between the ball and brick.
 * @return false If no collision is detected between the ball and brick.
 */
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Get positions and dimensions
    auto ball_pos = ball.getPosition();
    auto brick_pos = brick.getPosition();
    
    // Define ball radius (assuming circular ball)
    const int ball_radius = 5;
    
    // Define brick dimensions (from header file)
    const int brick_width = 60;
    const int brick_height = 20;
    
    // Calculate boundaries for collision detection
    int ball_left = ball_pos.first - ball_radius;
    int ball_right = ball_pos.first + ball_radius;
    int ball_top = ball_pos.second - ball_radius;
    int ball_bottom = ball_pos.second + ball_radius;
    
    int brick_left = brick_pos.first;
    int brick_right = brick_pos.first + brick_width;
    int brick_top = brick_pos.second;
    int brick_bottom = brick_pos.second + brick_height;
    
    // Check if rectangles overlap
    return ball_left < brick_right &&
           ball_right > brick_left &&
           ball_top < brick_bottom &&
           ball_bottom > brick_top;
}