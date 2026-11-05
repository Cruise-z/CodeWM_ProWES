#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Destructor implementation
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get paddle position and dimensions
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    float paddle_height = paddle.getHeight();
    
    // Simple AABB collision detection
    // Check if ball's center is within paddle's bounds
    if (ball_x + ball_radius > paddle_x && 
        ball_x - ball_radius < paddle_x + paddle_width &&
        ball_y + ball_radius > paddle_y && 
        ball_y - ball_radius < paddle_y + paddle_height) {
        return true;
    }
    
    return false;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Get brick position and dimensions
    float brick_x = brick.getX();
    float brick_y = brick.getY();
    float brick_width = brick.getWidth();
    float brick_height = brick.getHeight();
    
    // Only check collision if brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Simple AABB collision detection
    // Check if ball's center is within brick's bounds
    if (ball_x + ball_radius > brick_x && 
        ball_x - ball_radius < brick_x + brick_width &&
        ball_y + ball_radius > brick_y && 
        ball_y - ball_radius < brick_y + brick_height) {
        return true;
    }
    
    return false;
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f; // Assuming ball radius is 10 for collision detection
    
    // Check collision with left and right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screenWidth) {
        return true;
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        return true;
    }
    
    // No collision with bottom wall (ball falls through)
    return false;
}

// Handle collision response between ball and paddle
void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Get ball and paddle positions
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f;
    
    float paddle_x = paddle.getX();
    float paddle_y = paddle.getY();
    float paddle_width = paddle.getWidth();
    
    // Calculate where the ball hit the paddle (left, middle, right)
    float hit_position = (ball_x - paddle_x) / paddle_width;
    
    // Adjust ball's vertical velocity based on where it hit the paddle
    // Hit in the middle -> normal bounce
    // Hit on the sides -> more angled bounce
    if (hit_position < 0.3f) {
        // Left side of paddle
        ball.setVelocity(-3.0f, -2.0f);
    } else if (hit_position > 0.7f) {
        // Right side of paddle
        ball.setVelocity(3.0f, -2.0f);
    } else {
        // Middle of paddle
        ball.setVelocity(0.0f, -3.0f);
    }
}

// Handle collision response between ball and brick
void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Mark brick as destroyed
    brick.destroy();
    
    // Reverse ball's vertical velocity to bounce off brick
    ball.reverseYVelocity();
}

// Handle collision response between ball and walls
void Collision::handleWallCollision(Ball& ball, float screenWidth, float screenHeight) const {
    // Get ball position and velocity
    float ball_x = ball.getX();
    float ball_y = ball.getY();
    float ball_radius = 10.0f;
    
    // Check collision with left and right walls
    if (ball_x - ball_radius <= 0 || ball_x + ball_radius >= screenWidth) {
        ball.reverseXVelocity();
    }
    
    // Check collision with top wall
    if (ball_y - ball_radius <= 0) {
        ball.reverseYVelocity();
    }
    
    // No action needed for bottom wall (ball falls through)
}