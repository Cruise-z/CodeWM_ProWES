#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and radius
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = kBallRadius;
    
    // Get paddle position and dimensions
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball is within paddle's horizontal bounds
    bool x_collision = (ball_x + ball_radius >= paddle_x) && 
                       (ball_x - ball_radius <= paddle_x + paddle_width);
    
    // Check if ball is within paddle's vertical bounds
    bool y_collision = (ball_y + ball_radius >= paddle_y) && 
                       (ball_y - ball_radius <= paddle_y + paddle_height);
    
    // Collision occurs if both x and y conditions are met
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and radius
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = kBallRadius;
    
    // Get brick position and dimensions
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball is within brick's horizontal bounds
    bool x_collision = (ball_x + ball_radius >= brick_x) && 
                       (ball_x - ball_radius <= brick_x + brick_width);
    
    // Check if ball is within brick's vertical bounds
    bool y_collision = (ball_y + ball_radius >= brick_y) && 
                       (ball_y - ball_radius <= brick_y + brick_height);
    
    // Collision occurs if both x and y conditions are met
    return x_collision && y_collision;
}

bool Collision::detectWallCollision(const Ball& ball) const {
    // Get ball position and radius
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = kBallRadius;
    
    // Check collision with top and bottom walls
    // Assuming screen height is 600 pixels
    bool top_wall_collision = (ball_y - ball_radius <= 0);
    bool bottom_wall_collision = (ball_y + ball_radius >= 600);
    
    return top_wall_collision || bottom_wall_collision;
}