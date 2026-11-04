#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x coordinate is within paddle's x range
    bool xOverlap = checkAxisOverlap(
        ball.getX(), ball.getX() + ball.getWidth(),
        paddle.getX(), paddle.getX() + paddle.getWidth()
    );
    
    // Check if ball's y coordinate is within paddle's y range
    bool yOverlap = checkAxisOverlap(
        ball.getY(), ball.getY() + ball.getHeight(),
        paddle.getY(), paddle.getY() + paddle.getHeight()
    );
    
    // Return true if both axes overlap (collision detected)
    return xOverlap && yOverlap;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x coordinate is within brick's x range
    bool xOverlap = checkAxisOverlap(
        ball.getX(), ball.getX() + ball.getWidth(),
        brick.getX(), brick.getX() + brick.getWidth()
    );
    
    // Check if ball's y coordinate is within brick's y range
    bool yOverlap = checkAxisOverlap(
        ball.getY(), ball.getY() + ball.getHeight(),
        brick.getY(), brick.getY() + brick.getHeight()
    );
    
    // Return true if both axes overlap (collision detected)
    return xOverlap && yOverlap;
}

// Private helper method to check overlap on a single axis
bool Collision::checkAxisOverlap(float ballMin, float ballMax, float objMin, float objMax) const {
    return ballMin < objMax && ballMax > objMin;
}