#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    float ball_left = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10.0f;
    float ball_top = ball.getY() - 10.0f;   // Assuming ball radius is 10
    float ball_bottom = ball.getY() + 10.0f;
    
    float paddle_left = paddle.getX() - paddle.getWidth() / 2.0f;
    float paddle_right = paddle.getX() + paddle.getWidth() / 2.0f;
    float paddle_top = paddle.getY() - paddle.getHeight() / 2.0f;
    float paddle_bottom = paddle.getY() + paddle.getHeight() / 2.0f;
    
    return ball_right > paddle_left && 
           ball_left < paddle_right && 
           ball_bottom > paddle_top && 
           ball_top < paddle_bottom;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    float ball_left = ball.getX() - 10.0f;  // Assuming ball radius is 10
    float ball_right = ball.getX() + 10.0f;
    float ball_top = ball.getY() - 10.0f;   // Assuming ball radius is 10
    float ball_bottom = ball.getY() + 10.0f;
    
    float brick_left = brick.getX() - brick.getWidth() / 2.0f;
    float brick_right = brick.getX() + brick.getWidth() / 2.0f;
    float brick_top = brick.getY() - brick.getHeight() / 2.0f;
    float brick_bottom = brick.getY() + brick.getHeight() / 2.0f;
    
    return ball_right > brick_left && 
           ball_left < brick_right && 
           ball_bottom > brick_top && 
           ball_top < brick_bottom;
}

bool Collision::detectWallCollision(const Ball& ball) const {
    return ball.getX() <= wall_left_ || 
           ball.getX() >= wall_right_ || 
           ball.getY() <= wall_top_ || 
           ball.getY() >= wall_bottom_;
}