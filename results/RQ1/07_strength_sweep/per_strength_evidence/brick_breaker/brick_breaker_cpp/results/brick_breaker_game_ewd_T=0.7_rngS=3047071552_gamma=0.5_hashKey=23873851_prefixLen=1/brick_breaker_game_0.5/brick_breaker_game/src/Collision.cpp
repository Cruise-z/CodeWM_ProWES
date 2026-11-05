#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return isCircleCollidingWithRect(
        ball.getX(), 
        ball.getY(), 
        ball.kRadius_, 
        paddle.getX(), 
        paddle.getY(), 
        paddle.getWidth(), 
        paddle.getHeight()
    );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return isCircleCollidingWithRect(
        ball.getX(), 
        ball.getY(), 
        ball.kRadius_, 
        brick.getX(), 
        brick.getY(), 
        brick.getWidth(), 
        brick.getHeight()
    );
}

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check collision with left or right walls
    if (ball.getX() - ball.kRadius_ <= 0 || ball.getX() + ball.kRadius_ >= screenWidth) {
        return true;
    }
    // Check collision with top or bottom walls
    if (ball.getY() - ball.kRadius_ <= 0 || ball.getY() + ball.kRadius_ >= screenHeight) {
        return true;
    }
    return false;
}

void Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse vertical velocity when hitting paddle
    ball.reverseVelocityY();
    
    // Optional: Add some angle variation based on where ball hits paddle
    float paddleCenter = paddle.getX() + paddle.getWidth() / 2;
    float ballCenter = ball.getX();
    float offset = (ballCenter - paddleCenter) / (paddle.getWidth() / 2);
    
    // Adjust horizontal velocity based on hit position
    ball.setVelocity(offset * ball.kDefaultSpeed_, -ball.getVelocityY());
}

void Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
    // Mark brick as destroyed
    brick.destroy();
    
    // Reverse vertical velocity when hitting brick
    ball.reverseVelocityY();
}

bool Collision::isPointInRect(float pointX, float pointY, float rectX, float rectY, float rectWidth, float rectHeight) const {
    return (pointX >= rectX && pointX <= rectX + rectWidth &&
            pointY >= rectY && pointY <= rectY + rectHeight);
}

bool Collision::isCircleCollidingWithRect(float circleX, float circleY, float circleRadius, 
                                         float rectX, float rectY, float rectWidth, float rectHeight) const {
    // Find the closest point to the circle within the rectangle
    float closestX = std::max(rectX, std::min(circleX, rectX + rectWidth));
    float closestY = std::max(rectY, std::min(circleY, rectY + rectHeight));
    
    // Calculate the distance between the circle's center and this closest point
    float distanceX = circleX - closestX;
    float distanceY = circleY - closestY;
    
    // If the distance is less than the circle's radius, an intersection occurs
    float distanceSquared = (distanceX * distanceX) + (distanceY * distanceY);
    return distanceSquared < (circleRadius * circleRadius);
}