#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Get ball properties
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballRadius = ball.getRadius();
    
    // Get paddle properties
    int paddleX = paddle.getX();
    int paddleY = paddle.getY();
    int paddleWidth = paddle.getWidth();
    int paddleHeight = paddle.getHeight();
    
    // Calculate the closest point on the paddle to the ball
    int closestX = ballX;
    int closestY = ballY;
    
    // Clamp the ball's center position to the paddle boundaries
    if (ballX < paddleX) {
        closestX = paddleX;
    } else if (ballX > paddleX + paddleWidth) {
        closestX = paddleX + paddleWidth;
    }
    
    if (ballY < paddleY) {
        closestY = paddleY;
    } else if (ballY > paddleY + paddleHeight) {
        closestY = paddleY + paddleHeight;
    }
    
    // Calculate distance between ball center and closest point
    int distanceX = ballX - closestX;
    int distanceY = ballY - closestY;
    
    // Calculate squared distance to avoid sqrt operation
    int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Compare with squared radius to determine collision
    return distanceSquared <= (ballRadius * ballRadius);
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Get ball properties
    int ballX = ball.getX();
    int ballY = ball.getY();
    int ballRadius = ball.getRadius();
    
    // Get brick properties
    int brickX = brick.getX();
    int brickY = brick.getY();
    int brickWidth = brick.getWidth();
    int brickHeight = brick.getHeight();
    
    // Check if brick is destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    // Calculate the closest point on the brick to the ball
    int closestX = ballX;
    int closestY = ballY;
    
    // Clamp the ball's center position to the brick boundaries
    if (ballX < brickX) {
        closestX = brickX;
    } else if (ballX > brickX + brickWidth) {
        closestX = brickX + brickWidth;
    }
    
    if (ballY < brickY) {
        closestY = brickY;
    } else if (ballY > brickY + brickHeight) {
        closestY = brickY + brickHeight;
    }
    
    // Calculate distance between ball center and closest point
    int distanceX = ballX - closestX;
    int distanceY = ballY - closestY;
    
    // Calculate squared distance to avoid sqrt operation
    int distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    
    // Compare with squared radius to determine collision
    return distanceSquared <= (ballRadius * ballRadius);
}