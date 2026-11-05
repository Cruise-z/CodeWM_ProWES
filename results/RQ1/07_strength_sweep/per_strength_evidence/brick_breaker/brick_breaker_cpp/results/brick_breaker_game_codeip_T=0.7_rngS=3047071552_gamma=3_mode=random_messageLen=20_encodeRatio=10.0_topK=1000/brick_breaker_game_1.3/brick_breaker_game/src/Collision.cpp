#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int ball_radius = 5; // Assuming ball radius is 5 for collision detection
    
    // Get paddle position and dimensions
    int paddle_x = paddle.getPositionX();
    int paddle_y = paddle.getPositionY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= paddle_x) && 
                                (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= paddle_y) && 
                              (ball_y - ball_radius <= paddle_y + paddle_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    int ball_x = ball.getPositionX();
    int ball_y = ball.getPositionY();
    int ball_radius = 5; // Assuming ball radius is 5 for collision detection
    
    // Get brick position and dimensions
    int brick_x = brick.getPositionX();
    int brick_y = brick.getPositionY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool horizontal_collision = (ball_x + ball_radius >= brick_x) && 
                                (ball_x - ball_radius <= brick_x + brick_width);
    
    // Check if ball is within brick's vertical bounds
    bool vertical_collision = (ball_y + ball_radius >= brick_y) && 
                              (ball_y - ball_radius <= brick_y + brick_height);
    
    // Return true if both horizontal and vertical collisions occur
    return horizontal_collision && vertical_collision;
}