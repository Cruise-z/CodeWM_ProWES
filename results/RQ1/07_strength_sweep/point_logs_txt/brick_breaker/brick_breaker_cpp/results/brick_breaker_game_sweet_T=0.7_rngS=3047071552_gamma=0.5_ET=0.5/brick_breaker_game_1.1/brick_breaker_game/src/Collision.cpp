#include "Collision.h"

/**
 * @brief Construct a new Collision object
 */
Collision::Collision() = default;

/**
 * @brief Destroy the Collision object
 */
Collision::~Collision() = default;

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball and paddle are colliding based on their positions
 * and dimensions. This is a simple axis-aligned bounding box check.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    float ball_x = ball.getPositionX();
    float ball_y = ball.getPositionY();
    float paddle_x = paddle.getPositionX();
    float paddle_y = paddle.getPositionY();
    
    // Simple AABB collision detection
    return (ball_x + BALL_RADIUS > paddle_x && 
            ball_x - BALL_RADIUS < paddle_x + PADDLE_WIDTH &&
            ball_y + BALL_RADIUS > paddle_y && 
            ball_y - BALL_RADIUS < paddle_y + PADDLE_HEIGHT);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball and brick are colliding based on their positions
 * and dimensions. This is a simple axis-aligned bounding box check.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    float ball_x = ball.getPositionX();
    float ball_y = ball.getPositionY();
    float brick_x = brick.getPositionX();
    float brick_y = brick.getPositionY();
    
    // Simple AABB collision detection
    return (ball_x + BALL_RADIUS > brick_x && 
            ball_x - BALL_RADIUS < brick_x + BRICK_WIDTH &&
            ball_y + BALL_RADIUS > brick_y && 
            ball_y - BALL_RADIUS < brick_y + BRICK_HEIGHT);
}