#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Ball is treated as 10x10 rectangle
        paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
    );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    if (brick.isDestroyed()) {
        return false;  // Don't collide with destroyed bricks
    }
    
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Ball is treated as 10x10 rectangle
        brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
    );
}

// Detect collision between ball and walls (left, right, top)
bool Collision::detectWallCollision(const Ball& ball) const {
    // Assuming screen bounds are 0-800 (x) and 0-600 (y)
    // Ball radius is 5, so check if ball hits walls
    return (ball.getX() <= 5.0f) || (ball.getX() >= 795.0f) || (ball.getY() <= 5.0f);
}

// Helper method to check if two rectangles overlap
bool Collision::checkRectangleOverlap(float x1, float y1, float w1, float h1,
                                      float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2) && (x1 + w1 > x2) && (y1 < y2 + h2) && (y1 + h1 > y2);
}