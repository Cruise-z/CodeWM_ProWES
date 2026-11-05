#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Get paddle properties
    double paddle_x = paddle.get_x();
    double paddle_y = paddle.get_y();
    double paddle_width = paddle.get_width();
    double paddle_height = paddle.get_height();
    
    // Calculate the closest point on the paddle to the ball
    double closest_x = ball_x < paddle_x ? paddle_x : 
                      (ball_x > paddle_x + paddle_width ? paddle_x + paddle_width : ball_x);
    double closest_y = ball_y < paddle_y ? paddle_y : 
                      (ball_y > paddle_y + paddle_height ? paddle_y + paddle_height : ball_y);
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Get brick properties
    double brick_x = brick.get_x();
    double brick_y = brick.get_y();
    double brick_width = brick.get_width();
    double brick_height = brick.get_height();
    
    // Check if brick is destroyed
    if (brick.is_destroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    double closest_x = ball_x < brick_x ? brick_x : 
                      (ball_x > brick_x + brick_width ? brick_x + brick_width : ball_x);
    double closest_y = ball_y < brick_y ? brick_y : 
                      (ball_y > brick_y + brick_height ? brick_y + brick_height : ball_y);
    
    // Calculate distance between ball center and closest point
    double distance_x = ball_x - closest_x;
    double distance_y = ball_y - closest_y;
    double distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if collision occurred
    return distance_squared < (ball_radius * ball_radius);
}

// Detect collision between ball and walls (left, right, top, bottom)
bool Collision::detect_wall_collision(const Ball& ball, double window_width, double window_height) {
    // Get ball properties
    double ball_x = ball.get_x();
    double ball_y = ball.get_y();
    double ball_radius = ball.get_radius();
    
    // Check collision with left or right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= window_width) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // Ball didn't hit any wall
    return false;
}