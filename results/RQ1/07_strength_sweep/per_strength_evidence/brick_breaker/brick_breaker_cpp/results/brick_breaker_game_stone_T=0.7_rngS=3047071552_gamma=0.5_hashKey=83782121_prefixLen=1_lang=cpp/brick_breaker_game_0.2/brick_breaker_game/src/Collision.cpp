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
    float closest_x = ball_x < paddle_x ? paddle_x : 
                     (ball_x > paddle_x + paddle_width ? paddle_x + paddle_width : ball_x);
    float closest_y = ball_y < paddle_y ? paddle_y : 
                     (ball_y > paddle_y + paddle_height ? paddle_y + paddle_height : ball_y);
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= ball_radius * ball_radius;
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
    
    // Skip collision check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closest_x = ball_x < brick_x ? brick_x : 
                     (ball_x > brick_x + brick_width ? brick_x + brick_width : ball_x);
    float closest_y = ball_y < brick_y ? brick_y : 
                     (ball_y > brick_y + brick_height ? brick_y + brick_height : ball_y);
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= ball_radius * ball_radius;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball properties
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = ball.getRadius();
    
    // Check collision with left, right, or top walls
    return (ball_x <= ball_radius) || 
           (ball_x >= screenWidth - ball_radius) || 
           (ball_y <= ball_radius);
}