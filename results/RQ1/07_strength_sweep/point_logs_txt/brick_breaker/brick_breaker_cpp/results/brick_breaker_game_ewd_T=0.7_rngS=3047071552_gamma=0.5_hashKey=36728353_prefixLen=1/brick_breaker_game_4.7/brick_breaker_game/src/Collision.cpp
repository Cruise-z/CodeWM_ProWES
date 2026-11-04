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
 * Checks if the ball has collided with the paddle and returns true if a collision occurred.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    return isColliding(
        ball.getX(), ball.getY(), 5.0f, // Assuming ball radius is 5.0f
        paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
    );
}

/**
 * @brief Detect collision between ball and brick
 * 
 * Checks if the ball has collided with a brick and returns true if a collision occurred.
 * 
 * @param ball Reference to the ball object
 * @param brick Reference to the brick object
 * @return bool True if collision detected, false otherwise
 */
bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    // Only check collision if the brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    return isColliding(
        ball.getX(), ball.getY(), 5.0f, // Assuming ball radius is 5.0f
        brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
    );
}

/**
 * @brief Detect collision between ball and walls
 * 
 * Checks if the ball has collided with the top or bottom walls and returns true if a collision occurred.
 * 
 * @param ball Reference to the ball object
 * @param windowHeight The height of the game window
 * @return bool True if collision with top/bottom walls detected, false otherwise
 */
bool Collision::detectBallWalls(const Ball& ball, float windowHeight) const {
    // Check collision with top wall
    if (ball.getY() - 5.0f <= 0.0f) { // Assuming ball radius is 5.0f
        return true;
    }
    
    // Check collision with bottom wall
    if (ball.getY() + 5.0f >= windowHeight) { // Assuming ball radius is 5.0f
        return true;
    }
    
    return false;
}

/**
 * @brief Handle collision response
 * 
 * Processes the collision response based on the type of collision detected.
 * This may involve reversing ball velocity or marking bricks as destroyed.
 * 
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object (optional)
 * @param brick Reference to the brick object (optional)
 * @param windowHeight The height of the game window (optional)
 */
void Collision::handleCollision(Ball& ball, const Paddle& paddle, const Brick& brick, float windowHeight) const {
    // Handle wall collisions
    if (detectBallWalls(ball, windowHeight)) {
        ball.reverseYVelocity();
    }
    
    // Handle paddle collision
    if (detectBallPaddle(ball, paddle)) {
        ball.reverseXVelocity();
    }
    
    // Handle brick collision
    if (detectBallBrick(ball, brick)) {
        brick.destroy();
        ball.reverseXVelocity();
    }
}

/**
 * @brief Helper method to check if two rectangles are colliding
 * 
 * @param ballX X position of the ball
 * @param ballY Y position of the ball
 * @param ballRadius Radius of the ball
 * @param objX X position of the object
 * @param objY Y position of the object
 * @param objWidth Width of the object
 * @param objHeight Height of the object
 * @return bool True if colliding, false otherwise
 */
bool Collision::isColliding(float ballX, float ballY, float ballRadius, float objX, float objY, float objWidth, float objHeight) const {
    // Find the closest point on the rectangle to the circle
    float closestX = ballX;
    float closestY = ballY;
    
    if (ballX < objX) {
        closestX = objX;
    } else if (ballX > objX + objWidth) {
        closestX = objX + objWidth;
    }
    
    if (ballY < objY) {
        closestY = objY;
    } else if (ballY > objY + objHeight) {
        closestY = objY + objHeight;
    }
    
    // Calculate the distance between the circle's center and this closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    
    // If the distance is less than the circle's radius, an intersection occurs
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    return distanceSquared < (ballRadius * ballRadius);
}