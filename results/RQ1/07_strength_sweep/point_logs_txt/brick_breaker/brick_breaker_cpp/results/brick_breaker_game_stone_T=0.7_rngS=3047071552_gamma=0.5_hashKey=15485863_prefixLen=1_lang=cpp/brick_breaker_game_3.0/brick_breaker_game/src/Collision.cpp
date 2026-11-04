#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Check collision between ball and paddle
bool Collision::detect_ball_paddle(const Ball& ball, const Paddle& paddle) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get paddle properties
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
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

// Check collision between ball and brick
bool Collision::detect_ball_brick(const Ball& ball, const Brick& brick) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get brick properties
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Check if brick is destroyed
    if (brick.is_destroyed()) {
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

// Check collision between ball and walls (left, right, top)
bool Collision::detect_ball_walls(const Ball& ball) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Assume screen boundaries (we'll use arbitrary values for now)
    // In a real implementation, these would be passed as parameters or defined constants
    const float SCREEN_LEFT = 0.0f;
    const float SCREEN_RIGHT = 800.0f;
    const float SCREEN_TOP = 0.0f;
    
    // Check collision with left, right, or top walls
    return (ball_x - ball_radius <= SCREEN_LEFT) || 
           (ball_x + ball_radius >= SCREEN_RIGHT) || 
           (ball_y - ball_radius <= SCREEN_TOP);
}

// Handle collision response for ball and paddle
void Collision::handle_ball_paddle_collision(Ball& ball, const Paddle& paddle) {
    // Get ball and paddle properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    float paddle_x = paddle.get_x();
    float paddle_y = paddle.get_y();
    float paddle_width = paddle.get_width();
    float paddle_height = paddle.get_height();
    
    // Calculate the closest point on the paddle to the ball
    float closest_x = ball_x < paddle_x ? paddle_x : 
                     (ball_x > paddle_x + paddle_width ? paddle_x + paddle_width : ball_x);
    float closest_y = ball_y < paddle_y ? paddle_y : 
                     (ball_y > paddle_y + paddle_height ? paddle_y + paddle_height : ball_y);
    
    // Calculate normal vector (vector from closest point to ball center)
    float normal_x = ball_x - closest_x;
    float normal_y = ball_y - closest_y;
    
    // Normalize the normal vector
    float length = sqrt(normal_x * normal_x + normal_y * normal_y);
    if (length > 0) {
        normal_x /= length;
        normal_y /= length;
    }
    
    // Reflect the ball velocity about the normal
    float velocity_x = ball.get_velocity_x();
    float velocity_y = ball.get_velocity_y();
    
    // Calculate dot product of velocity and normal
    float dot_product = velocity_x * normal_x + velocity_y * normal_y;
    
    // Calculate reflected velocity
    float reflect_x = velocity_x - 2.0f * dot_product * normal_x;
    float reflect_y = velocity_y - 2.0f * dot_product * normal_y;
    
    // Apply reflection with some energy loss (bounce factor)
    const float bounce_factor = 0.9f;
    ball.set_velocity(reflect_x * bounce_factor, reflect_y * bounce_factor);
}

// Handle collision response for ball and brick
void Collision::handle_ball_brick_collision(Ball& ball, Brick& brick) {
    // Get ball properties
    float ball_x = ball.get_x();
    float ball_y = ball.get_y();
    float ball_radius = ball.get_radius();
    
    // Get brick properties
    float brick_x = brick.get_x();
    float brick_y = brick.get_y();
    float brick_width = brick.get_width();
    float brick_height = brick.get_height();
    
    // Calculate the closest point on the brick to the ball
    float closest_x = ball_x < brick_x ? brick_x : 
                     (ball_x > brick_x + brick_width ? brick_x + brick_width : ball_x);
    float closest_y = ball_y < brick_y ? brick_y : 
                     (ball_y > brick_y + brick_height ? brick_y + brick_height : ball_y);
    
    // Calculate normal vector (vector from closest point to ball center)
    float normal_x = ball_x - closest_x;
    float normal_y = ball_y - closest_y;
    
    // Normalize the normal vector
    float length = sqrt(normal_x * normal_x + normal_y * normal_y);
    if (length > 0) {
        normal_x /= length;
        normal_y /= length;
    }
    
    // Reflect the ball velocity about the normal
    float velocity_x = ball.get_velocity_x();
    float velocity_y = ball.get_velocity_y();
    
    // Calculate dot product of velocity and normal
    float dot_product = velocity_x * normal_x + velocity_y * normal_y;
    
    // Calculate reflected velocity
    float reflect_x = velocity_x - 2.0f * dot_product * normal_x;
    float reflect_y = velocity_y - 2.0f * dot_product * normal_y;
    
    // Apply reflection with some energy loss (bounce factor)
    const float bounce_factor = 0.9f;
    ball.set_velocity(reflect_x * bounce_factor, reflect_y * bounce_factor);
    
    // Destroy the brick
    brick.destroy();
}