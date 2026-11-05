#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Simple axis-aligned bounding box collision detection
    return (ball.getX() + 1.0f >= paddle.getX() && 
            ball.getX() <= paddle.getX() + paddle.getWidth() &&
            ball.getY() + 1.0f >= paddle.getY() && 
            ball.getY() <= paddle.getY() + paddle.getHeight());
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Simple axis-aligned bounding box collision detection
    return (ball.getX() + 1.0f >= brick.getX() && 
            ball.getX() <= brick.getX() + brick.getWidth() &&
            ball.getY() + 1.0f >= brick.getY() && 
            ball.getY() <= brick.getY() + brick.getHeight());
}