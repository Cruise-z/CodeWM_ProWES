#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Detect collision between ball and paddle
 * 
 * Checks if the ball intersects with the paddle based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return true if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if the ball's x-coordinate is within the paddle's x-range
    bool xCollision = (ball.getX() + ball.getRadius() >= paddle.getX()) && 
                      (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if the ball's y-coordinate is within the paddle's y-range
    bool yCollision = (ball.getY() + ball.getRadius() >= paddle.getY()) && 
                      (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    return xCollision && yCollision;
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball intersects with the brick based on their positions
 * and dimensions.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return true if collision occurs, false otherwise
 */
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if the ball's x-coordinate is within the brick's x-range
    bool xCollision = (ball.getX() + ball.getRadius() >= brick.getX()) && 
                      (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if the ball's y-coordinate is within the brick's y-range
    bool yCollision = (ball.getY() + ball.getRadius() >= brick.getY()) && 
                      (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    // Only consider collision if the brick is not destroyed
    return xCollision && yCollision && !brick.isDestroyed();
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has hit any of the game boundaries (top, bottom, left, right).
 * 
 * @param ball Reference to the ball object
 * @param screenWidth Width of the game screen
 * @param screenHeight Height of the game screen
 * @return true if collision with wall occurs, false otherwise
 */
bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check collision with left or right walls
    if (ball.getX() <= ball.getRadius() || ball.getX() >= screenWidth - ball.getRadius()) {
        return true;
    }
    
    // Check collision with top or bottom walls
    if (ball.getY() <= ball.getRadius() || ball.getY() >= screenHeight - ball.getRadius()) {
        return true;
    }
    
    return false;
}