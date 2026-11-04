#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include <cmath>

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
    float closest_x = std::max(paddle_x, std::min(ball_x, paddle_x + paddle_width));
    float closest_y = std::max(paddle_y, std::min(ball_y, paddle_y + paddle_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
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
    
    // Calculate the closest point on the brick to the ball
    float closest_x = std::max(brick_x, std::min(ball_x, brick_x + brick_width));
    float closest_y = std::max(brick_y, std::min(ball_y, brick_y + brick_height));
    
    // Calculate distance between ball center and closest point
    float distance_x = ball_x - closest_x;
    float distance_y = ball_y - closest_y;
    float distance_squared = distance_x * distance_x + distance_y * distance_y;
    
    // Check if distance is less than or equal to ball radius
    return distance_squared <= (ball_radius * ball_radius);
}

bool Collision::detect(const Ball& ball1, const Ball& ball2) const {
    // Get positions of both balls
    float x1 = ball1.getX();
    float y1 = ball1.getY();
    float radius1 = ball1.getRadius();
    
    float x2 = ball2.getX();
    float y2 = ball2.getY();
    float radius2 = ball2.getRadius();
    
    // Calculate distance between centers
    float dx = x1 - x2;
    float dy = y1 - y2;
    float distance_squared = dx * dx + dy * dy;
    
    // Calculate sum of radii
    float radii_sum = radius1 + radius2;
    
    // Check if distance is less than or equal to sum of radii
    return distance_squared <= (radii_sum * radii_sum);
}