#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get paddle properties
    float paddleX = paddle.getX();
    float paddleY = paddle.getY();
    float paddleWidth = paddle.getWidth();
    float paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    float closestX = ballX;
    float closestY = ballY;
    
    // Clamp the ball's X coordinate to the paddle's X range
    if (ballX < paddleX) {
        closestX = paddleX;
    } else if (ballX > paddleX + paddleWidth) {
        closestX = paddleX + paddleWidth;
    }
    
    // Clamp the ball's Y coordinate to the paddle's Y range
    if (ballY < paddleY) {
        closestY = paddleY;
    } else if (ballY > paddleY + paddleHeight) {
        closestY = paddleY + paddleHeight;
    }
    
    // Calculate the distance between the ball's center and the closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if the distance is less than or equal to the ball's radius
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    float ballX = ball.getX();
    float ballY = ball.getY();
    float ballRadius = ball.getRadius();
    
    // Get brick properties
    float brickX = brick.getX();
    float brickY = brick.getY();
    float brickWidth = brick.getWidth();
    float brickHeight = brick.getHeight();
    
    // If brick is destroyed, no collision possible
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    float closestX = ballX;
    float closestY = ballY;
    
    // Clamp the ball's X coordinate to the brick's X range
    if (ballX < brickX) {
        closestX = brickX;
    } else if (ballX > brickX + brickWidth) {
        closestX = brickX + brickWidth;
    }
    
    // Clamp the ball's Y coordinate to the brick's Y range
    if (ballY < brickY) {
        closestY = brickY;
    } else if (ballY > brickY + brickHeight) {
        closestY = brickY + brickHeight;
    }
    
    // Calculate the distance between the ball's center and the closest point
    float distanceX = ballX - closestX;
    float distanceY = ballY - closestY;
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Check if the distance is less than or equal to the ball's radius
    return distanceSquared <= (ballRadius * ballRadius);
}