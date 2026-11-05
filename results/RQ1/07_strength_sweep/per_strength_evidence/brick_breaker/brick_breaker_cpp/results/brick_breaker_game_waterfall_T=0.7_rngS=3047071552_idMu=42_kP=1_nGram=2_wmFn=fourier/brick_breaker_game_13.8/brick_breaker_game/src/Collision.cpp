/*
 * Collision.cpp
 *
 * Implementation of the Collision class that handles collision detection.
 * This file implements the logic for detecting collisions between game entities.
 */

#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * Detect collision between a ball and a paddle.
 *
 * Checks if the given ball and paddle are currently colliding.
 *
 * @param ball Reference to the Ball object to check
 * @param paddle Reference to the Paddle object to check
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = 10.0f; // Assuming ball radius is 10 units
    
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Check if ball's center is within paddle boundaries
    if (ball_x + ball_radius >= paddle_x && 
        ball_x - ball_radius <= paddle_x + paddle_width &&
        ball_y + ball_radius >= paddle_y && 
        ball_y - ball_radius <= paddle_y + paddle_height) {
        return true;
    }
    
    return false;
}

/**
 * Detect collision between a ball and a brick.
 *
 * Checks if the given ball and brick are currently colliding.
 *
 * @param ball Reference to the Ball object to check
 * @param brick Reference to the Brick object to check
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = 10.0f; // Assuming ball radius is 10 units
    
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Only check collision if brick is not destroyed
    if (brick.is_destroyed()) {
        return false;
    }
    
    // Check if ball's center is within brick boundaries
    if (ball_x + ball_radius >= brick_x && 
        ball_x - ball_radius <= brick_x + brick_width &&
        ball_y + ball_radius >= brick_y && 
        ball_y - ball_radius <= brick_y + brick_height) {
        return true;
    }
    
    return false;
}