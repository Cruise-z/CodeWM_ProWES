#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/// @brief Detect collision between two game entities
/// @param entity1 First entity
/// @param entity2 Second entity
/// @return True if collision detected, false otherwise
bool Collision::detect(const Ball& entity1, const Ball& entity2) const {
    // Simple bounding box collision detection
    return (entity1.getX() < entity2.getX() + entity2.getWidth() &&
            entity1.getX() + entity1.getWidth() > entity2.getX() &&
            entity1.getY() < entity2.getY() + entity2.getHeight() &&
            entity1.getY() + entity1.getHeight() > entity2.getY());
}

/// @brief Detect collision between ball and paddle
/// @param ball The ball entity
/// @param paddle The paddle entity
/// @return True if collision detected, false otherwise
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple bounding box collision detection
    return (ball.getX() < paddle.getX() + paddle.getWidth() &&
            ball.getX() + ball.getWidth() > paddle.getX() &&
            ball.getY() < paddle.getY() + paddle.getHeight() &&
            ball.getY() + ball.getHeight() > paddle.getY());
}

/// @brief Detect collision between ball and brick
/// @param ball The ball entity
/// @param brick The brick entity
/// @return True if collision detected, false otherwise
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple bounding box collision detection
    return (ball.getX() < brick.getX() + brick.getWidth() &&
            ball.getX() + ball.getWidth() > brick.getX() &&
            ball.getY() < brick.getY() + brick.getHeight() &&
            ball.getY() + ball.getHeight() > brick.getY());
}