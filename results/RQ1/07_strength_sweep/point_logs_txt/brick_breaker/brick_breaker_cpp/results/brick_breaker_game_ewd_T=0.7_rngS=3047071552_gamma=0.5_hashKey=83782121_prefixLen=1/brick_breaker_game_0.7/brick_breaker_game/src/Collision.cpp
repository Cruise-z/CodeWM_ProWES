#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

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
    
    // Clamp the ball's x position to the paddle's boundaries
    if (ball_x < paddle_x) {
        closest_x = paddle_x;
    } else if (ball_x > paddle_x + paddle_width) {
        closest_x = paddle_x + paddle_width;
    }
    
    // Clamp the ball's y position to the paddle's boundaries
    if (ball_y < paddle_y) {
        closest_y = paddle_y;
    } else if (ball_y > paddle_y + paddle_height) {
        closest_y = paddle_y + paddle_height;
    }
    
    // Calculate the distance between the ball's center and the closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    
    // Calculate the squared distance to avoid sqrt operation
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if the distance is less than or equal to the ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}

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
    
    // Check if the ball is colliding with the brick
    // First check if the ball's center is within the brick's boundaries
    if (ball_x + ball_radius >= brick_x && 
        ball_x - ball_radius <= brick_x + brick_width &&
        ball_y + ball_radius >= brick_y && 
        ball_y - ball_radius <= brick_y + brick_height) {
        return true;
    }
    
    // If the ball's center is not inside the brick, check if the ball is touching any of the brick's edges
    // Check left edge
    if (ball_x - ball_radius <= brick_x && 
        ball_x + ball_radius >= brick_x &&
        ball_y >= brick_y && 
        ball_y <= brick_y + brick_height) {
        return true;
    }
    
    // Check right edge
    if (ball_x + ball_radius >= brick_x + brick_width && 
        ball_x - ball_radius <= brick_x + brick_width &&
        ball_y >= brick_y && 
        ball_y <= brick_y + brick_height) {
        return true;
    }
    
    // Check top edge
    if (ball_y - ball_radius <= brick_y && 
        ball_y + ball_radius >= brick_y &&
        ball_x >= brick_x && 
        ball_x <= brick_x + brick_width) {
        return true;
    }
    
    // Check bottom edge
    if (ball_y + ball_radius >= brick_y + brick_height && 
        ball_y - ball_radius <= brick_y + brick_height &&
        ball_x >= brick_x && 
        ball_x <= brick_x + brick_width) {
        return true;
    }
    
    return false;
}