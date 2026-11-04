#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Get paddle properties
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = ball_x;
    float closest_y = ball_y;
    
    // Clamp the ball's x position to the paddle's x range
    if (ball_x < paddle_x) {
        closest_x = paddle_x;
    } else if (ball_x > paddle_x + paddle_width) {
        closest_x = paddle_x + paddle_width;
    }
    
    // Clamp the ball's y position to the paddle's y range
    if (ball_y < paddle_y) {
        closest_y = paddle_y;
    } else if (ball_y > paddle_y + paddle_height) {
        closest_y = paddle_y + paddle_height;
    }
    
    // Calculate distance between ball's center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if distance is less than or equal to ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Get brick properties
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // If brick is destroyed, no collision possible
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closest_x = ball_x;
    float closest_y = ball_y;
    
    // Clamp the ball's x position to the brick's x range
    if (ball_x < brick_x) {
        closest_x = brick_x;
    } else if (ball_x > brick_x + brick_width) {
        closest_x = brick_x + brick_width;
    }
    
    // Clamp the ball's y position to the brick's y range
    if (ball_y < brick_y) {
        closest_y = brick_y;
    } else if (ball_y > brick_y + brick_height) {
        closest_y = brick_y + brick_height;
    }
    
    // Calculate distance between ball's center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = (distance_x * distance_x) + (distance_y * distance_y);
    
    // Check if distance is less than or equal to ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Define screen boundaries (assuming standard 800x600 screen)
    const float SCREEN_WIDTH = 800.0f;
    const float SCREEN_HEIGHT = 600.0f;
    
    // Check collision with left, right, or top wall
    return (ball_x - ball_radius <= 0.0f) || 
           (ball_x + ball_radius >= SCREEN_WIDTH) || 
           (ball_y - ball_radius <= 0.0f);
}