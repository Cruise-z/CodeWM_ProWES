#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball's x-coordinate is within paddle's x-range
    if (ball.getX() + collisionThreshold_ >= paddle.getX() && 
        ball.getX() - collisionThreshold_ <= paddle.getX() + paddle.getWidth()) {
        // Check if ball's y-coordinate is within paddle's y-range
        if (ball.getY() + collisionThreshold_ >= paddle.getHeight() && 
            ball.getY() - collisionThreshold_ <= paddle.getHeight()) {
            return true;
        }
    }
    return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball's x-coordinate is within brick's x-range
    if (ball.getX() + collisionThreshold_ >= brick.getX() && 
        ball.getX() - collisionThreshold_ <= brick.getX() + brick.getWidth()) {
        // Check if ball's y-coordinate is within brick's y-range
        if (ball.getY() + collisionThreshold_ >= brick.getY() && 
            ball.getY() - collisionThreshold_ <= brick.getY() + brick.getHeight()) {
            return true;
        }
    }
    return false;
}

bool Collision::detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check collision with left or right walls
    if ((ball.getX() - collisionThreshold_ <= 0.0f) || 
        (ball.getX() + collisionThreshold_ >= screenWidth)) {
        return true;
    }
    
    // Check collision with top wall
    if (ball.getY() - collisionThreshold_ <= 0.0f) {
        return true;
    }
    
    // No collision with walls
    return false;
}