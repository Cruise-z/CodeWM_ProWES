#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

std::string Collision::detectBallPaddleCollision(const Ball& ball, const Paddle& paddle) {
    // Check if ball and paddle are colliding
    if (checkRectangleCollision(
            ball.getX(), ball.getY(), 
            10.0f, 10.0f,  // Assuming ball size is 10x10
            paddle.getX(), paddle.getY(),
            paddle.getWidth(), paddle.getHeight())) {
        return "Collision detected";
    }
    return "No collision";
}

std::string Collision::detectBallBrickCollision(const Ball& ball, const Brick& brick) {
    // Check if ball and brick are colliding
    if (checkRectangleCollision(
            ball.getX(), ball.getY(), 
            10.0f, 10.0f,  // Assuming ball size is 10x10
            brick.getX(), brick.getY(),
            brick.getWidth(), brick.getHeight())) {
        return "Collision detected";
    }
    return "No collision";
}

std::string Collision::detectWallCollision(const Ball& ball) {
    // Simple wall collision detection (left, right, top walls)
    // Bottom wall is not checked since ball falls down
    if (ball.getX() <= 0 || ball.getX() >= 800) {  // Assuming screen width is 800
        return "Wall collision detected";
    }
    if (ball.getY() <= 0) {  // Top wall
        return "Wall collision detected";
    }
    return "No collision";
}

bool Collision::checkRectangleCollision(float x1, float y1, float w1, float h1,
                                       float x2, float y2, float w2, float h2) const {
    // Check if two rectangles are overlapping
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}