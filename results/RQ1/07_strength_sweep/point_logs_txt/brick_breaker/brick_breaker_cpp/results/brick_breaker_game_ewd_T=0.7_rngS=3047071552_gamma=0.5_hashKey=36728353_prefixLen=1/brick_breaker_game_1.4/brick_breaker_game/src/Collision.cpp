#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int ball_radius = ball.getRadius();
    
    // Get paddle properties
    int paddle_x = paddle.getX();
    int paddle_y = paddle.getY();
    int paddle_width = paddle.getWidth();
    int paddle_height = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    int closest_x = ball_x;
    int closest_y = ball_y;
    
    // Clamp the ball's x coordinate to the paddle's x range
    if (ball_x < paddle_x) {
        closest_x = paddle_x;
    } else if (ball_x > paddle_x + paddle_width) {
        closest_x = paddle_x + paddle_width;
    }
    
    // Clamp the ball's y coordinate to the paddle's y range
    if (ball_y < paddle_y) {
        closest_y = paddle_y;
    } else if (ball_y > paddle_y + paddle_height) {
        closest_y = paddle_y + paddle_height;
    }
    
    // Calculate the distance between the ball's center and the closest point
    int dx = ball_x - closest_x;
    int dy = ball_y - closest_y;
    int distance_squared = dx * dx + dy * dy;
    
    // Check if the distance is less than or equal to the ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    int ball_x = ball.getX();
    int ball_y = ball.getY();
    int ball_radius = ball.getRadius();
    
    // Get brick properties
    int brick_x = brick.getX();
    int brick_y = brick.getY();
    int brick_width = brick.getWidth();
    int brick_height = brick.getHeight();
    
    // Only check collision if the brick is alive
    if (!brick.isAlive()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    int closest_x = ball_x;
    int closest_y = ball_y;
    
    // Clamp the ball's x coordinate to the brick's x range
    if (ball_x < brick_x) {
        closest_x = brick_x;
    } else if (ball_x > brick_x + brick_width) {
        closest_x = brick_x + brick_width;
    }
    
    // Clamp the ball's y coordinate to the brick's y range
    if (ball_y < brick_y) {
        closest_y = brick_y;
    } else if (ball_y > brick_y + brick_height) {
        closest_y = brick_y + brick_height;
    }
    
    // Calculate the distance between the ball's center and the closest point
    int dx = ball_x - closest_x;
    int dy = ball_y - closest_y;
    int distance_squared = dx * dx + dy * dy;
    
    // Check if the distance is less than or equal to the ball's radius
    return distance_squared <= (ball_radius * ball_radius);
}