#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = kBallRadius;
    
    // Get paddle position and dimensions
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Check if ball is colliding with paddle
    // First check if ball is within paddle's x bounds
    if (ball_x + ball_radius >= paddle_x && ball_x - ball_radius <= paddle_x + paddle_width) {
        // Then check if ball is within paddle's y bounds
        if (ball_y + ball_radius >= paddle_y && ball_y - ball_radius <= paddle_y + paddle_height) {
            return true;
        }
    }
    
    return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = kBallRadius;
    
    // Get brick position and dimensions
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Check if ball is colliding with brick
    // First check if ball is within brick's x bounds
    if (ball_x + ball_radius >= brick_x && ball_x - ball_radius <= brick_x + brick_width) {
        // Then check if ball is within brick's y bounds
        if (ball_y + ball_radius >= brick_y && ball_y - ball_radius <= brick_y + brick_height) {
            return true;
        }
    }
    
    return false;
}

bool Collision::detectWallCollision(const Ball& ball) const {
    // Get ball position and dimensions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = kBallRadius;
    
    // Check collision with top and bottom walls
    // Assuming screen height is 600 pixels
    if (ball_y - ball_radius <= 0 || ball_y + ball_radius >= 600) {
        return true;
    }
    
    return false;
}