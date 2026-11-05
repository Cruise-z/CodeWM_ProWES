#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get paddle properties
    double paddle_x = paddle.getX();
    double paddle_y = paddle.getY();
    double paddle_width = paddle.getWidth();
    double paddle_height = paddle.getHeight();
    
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
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Skip if brick is already destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get brick properties
    double brick_x = brick.getX();
    double brick_y = brick.getY();
    double brick_width = brick.getWidth();
    double brick_height = brick.getHeight();
    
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
    return distance_squared <= (ball_radius * ball_radius);
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Screen boundaries (assuming 800x600 screen)
    const double SCREEN_WIDTH = 800.0;
    const double SCREEN_HEIGHT = 600.0;
    
    // Check collision with left, right, or top walls
    return (ball_x - ball_radius <= 0) || 
           (ball_x + ball_radius >= SCREEN_WIDTH) || 
           (ball_y - ball_radius <= 0);
}

// Handle collision response for ball and paddle
void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    double paddle_x = paddle.getX();
    double paddle_y = paddle.getY();
    double paddle_width = paddle.getWidth();
    
    // Calculate where the ball hits the paddle (0.0 = left edge, 1.0 = right edge)
    double hit_position = (ball_x - paddle_x) / paddle_width;
    
    // Ensure hit_position is within [0, 1]
    if (hit_position < 0.0) hit_position = 0.0;
    if (hit_position > 1.0) hit_position = 1.0;
    
    // Calculate new angle (between -60 and 60 degrees from vertical)
    // Convert to radians
    const double MAX_ANGLE_RAD = 60.0 * M_PI / 180.0;
    double angle = (hit_position - 0.5) * 2.0 * MAX_ANGLE_RAD;
    
    // Calculate new velocities based on angle
    double speed = sqrt(ball.getVelocityX() * ball.getVelocityX() + 
                        ball.getVelocityY() * ball.getVelocityY());
    
    // Change direction (upward movement)
    ball.setVelocityX(speed * sin(angle));
    ball.setVelocityY(-speed * cos(angle));
}

// Handle collision response for ball and brick
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Get ball properties
    double ball_x = ball.getX();
    double ball_y = ball.getY();
    double ball_radius = ball.getRadius();
    
    // Get brick properties
    double brick_x = brick.getX();
    double brick_y = brick.getY();
    double brick_width = brick.getWidth();
    double brick_height = brick.getHeight();
    
    // Calculate collision sides
    double left_distance = ball_x - (brick_x - ball_radius);
    double right_distance = (brick_x + brick_width + ball_radius) - ball_x;
    double top_distance = ball_y - (brick_y - ball_radius);
    double bottom_distance = (brick_y + brick_height + ball_radius) - ball_y;
    
    // Find minimum distance
    double min_distance = std::min({left_distance, right_distance, top_distance, bottom_distance});
    
    // Determine which side was hit and reverse appropriate velocity
    if (min_distance == left_distance || min_distance == right_distance) {
        ball.reverseXVelocity();
    } else {
        ball.reverseYVelocity();
    }
    
    // Destroy the brick
    brick.destroy();
}