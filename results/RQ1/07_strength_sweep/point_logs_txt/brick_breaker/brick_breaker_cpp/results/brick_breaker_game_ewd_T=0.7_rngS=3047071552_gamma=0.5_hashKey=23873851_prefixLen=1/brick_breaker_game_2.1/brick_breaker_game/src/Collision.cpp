#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Ball is 10x10
        paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
    );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Ball is 10x10
        brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
    );
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Assuming screen width is 800 and height is 600
    const float screenWidth = 800.0f;
    const float screenHeight = 600.0f;
    
    // Check left and right walls
    if (ball.getX() <= 0.0f || ball.getX() >= screenWidth - 10.0f) {
        return true;
    }
    
    // Check top wall
    if (ball.getY() <= 0.0f) {
        return true;
    }
    
    return false;
}

// Helper method to check if two rectangles overlap
bool Collision::checkRectangleOverlap(float x1, float y1, float w1, float h1,
                                      float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}