#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball and paddle are overlapping or touching
 * 
 * @param ball Reference to the ball entity
 * @param paddle Reference to the paddle entity
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int paddle_x = paddle.getPositionX();
    int paddle_y = paddle.getPositionY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick are overlapping or touching
 * 
 * @param ball Reference to the ball entity
 * @param brick Reference to the brick entity
 * @return true if collision detected, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int brick_x = brick.getPositionX();
    int brick_y = brick.getPositionY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontal_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
    
    // Check if ball is within brick's vertical bounds
    bool vertical_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}