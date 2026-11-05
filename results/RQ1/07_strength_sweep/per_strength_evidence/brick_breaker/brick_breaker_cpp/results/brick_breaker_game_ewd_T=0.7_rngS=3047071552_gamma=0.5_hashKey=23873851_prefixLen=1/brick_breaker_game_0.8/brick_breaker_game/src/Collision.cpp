#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return detect(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight(),
                 paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Only check collision if brick is not destroyed
    if (brick.isDestroyed()) {
        return false;
    }
    
    return detect(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight(),
                 brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
}

// Detect collision between two rectangles
bool Collision::detect(float x1, float y1, float w1, float h1, 
                       float x2, float y2, float w2, float h2) const {
    // Check if rectangles overlap
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}