#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Assuming ball size is 10x10
        paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
    );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Assuming ball size is 10x10
        brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
    );
}

// Detect collision between ball and walls (left, right, top, bottom)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Assuming window dimensions are 800x600
    const float window_width = 800.0f;
    const float window_height = 600.0f;
    
    // Check left and right walls
    if (ball.getX() <= 0 || ball.getX() >= window_width - 10) {  // 10 is ball width
        return true;
    }
    
    // Check top and bottom walls
    if (ball.getY() <= 0 || ball.getY() >= window_height - 10) {  // 10 is ball height
        return true;
    }
    
    return false;
}

// Helper method to check if two rectangles overlap
bool Collision::checkRectangleOverlap(float x1, float y1, float w1, float h1,
                                      float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}