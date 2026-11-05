#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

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
 * Checks if the ball has collided with the paddle based on their positions
 * and dimensions. This is a simple axis-aligned bounding box check.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return isColliding(ball, paddle);
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick based on their positions
 * and dimensions. This is a simple axis-aligned bounding box check.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return isColliding(ball, brick);
}

/**
 * @brief Detect collision between two bricks
 * 
 * Checks if two bricks have collided with each other based on their positions
 * and dimensions. This is a simple axis-aligned bounding box check.
 * 
 * @param brick1 First brick object
 * @param brick2 Second brick object
 * @return true if collision detected
 * @return false if no collision
 */
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    return isColliding(brick1, brick2);
}

/**
 * @brief Handle collision response for ball and paddle
 * 
 * Updates the ball's velocity when it collides with the paddle to simulate
 * bouncing off the paddle surface. This method modifies the ball's velocity
 * based on where it hit the paddle.
 * 
 * @param ball Reference to the ball object to modify
 * @param paddle Reference to the paddle object
 */
void Collision::respondToPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Simple bounce: reverse y velocity when hitting paddle
    float new_dy = -ball.getDy();
    ball.setVelocity(ball.getDx(), new_dy);
}

/**
 * @brief Handle collision response for ball and brick
 * 
 * Updates the ball's velocity when it collides with a brick to simulate
 * bouncing off the brick surface. This method modifies the ball's velocity
 * appropriately based on which side of the brick was hit.
 * 
 * @param ball Reference to the ball object to modify
 * @param brick Reference to the brick object
 */
void Collision::respondToBrickCollision(Ball& ball, const Brick& brick) const {
    // Simple bounce: reverse y velocity when hitting brick
    float new_dy = -ball.getDy();
    ball.setVelocity(ball.getDx(), new_dy);
}

/**
 * @brief Helper method to check collision between ball and paddle
 * 
 * Performs axis-aligned bounding box collision detection between ball and paddle.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if colliding
 * @return false if not colliding
 */
bool Collision::isColliding(const Ball& ball, const Paddle& paddle) const {
    float ball_right = ball.getX() + ball.getWidth();
    float ball_bottom = ball.getY() + ball.getHeight();
    float paddle_right = paddle.getX() + paddle.getWidth();
    float paddle_bottom = paddle.getY() + paddle.getHeight();
    
    return ball.getX() < paddle_right &&
           ball_right > paddle.getX() &&
           ball.getY() < paddle_bottom &&
           ball_bottom > paddle.getY();
}

/**
 * @brief Helper method to check collision between ball and brick
 * 
 * Performs axis-aligned bounding box collision detection between ball and brick.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if colliding
 * @return false if not colliding
 */
bool Collision::isColliding(const Ball& ball, const Brick& brick) const {
    float ball_right = ball.getX() + ball.getWidth();
    float ball_bottom = ball.getY() + ball.getHeight();
    float brick_right = brick.getX() + brick.getWidth();
    float brick_bottom = brick.getY() + brick.getHeight();
    
    return ball.getX() < brick_right &&
           ball_right > brick.getX() &&
           ball.getY() < brick_bottom &&
           ball_bottom > brick.getY();
}

/**
 * @brief Helper method to check collision between two bricks
 * 
 * Performs axis-aligned bounding box collision detection between two bricks.
 * 
 * @param brick1 First brick object
 * @param brick2 Second brick object
 * @return true if colliding
 * @return false if not colliding
 */
bool Collision::isColliding(const Brick& brick1, const Brick& brick2) const {
    float brick1_right = brick1.getX() + brick1.getWidth();
    float brick1_bottom = brick1.getY() + brick1.getHeight();
    float brick2_right = brick2.getX() + brick2.getWidth();
    float brick2_bottom = brick2.getY() + brick2.getHeight();
    
    return brick1.getX() < brick2_right &&
           brick1_right > brick2.getX() &&
           brick1.getY() < brick2_bottom &&
           brick1_bottom > brick2.getY();
}