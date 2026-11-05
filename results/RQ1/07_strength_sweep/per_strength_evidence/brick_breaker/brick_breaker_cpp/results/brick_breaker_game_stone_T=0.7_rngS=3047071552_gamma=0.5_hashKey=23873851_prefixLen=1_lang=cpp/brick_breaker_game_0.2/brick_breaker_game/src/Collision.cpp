#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return isColliding(ball, paddle);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return isColliding(ball, brick);
}

bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    return isColliding(brick1, brick2);
}

void Collision::respondToPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse the vertical velocity to bounce the ball off the paddle
    ball.setVelocity(ball.getDx(), -ball.getDy());
}

void Collision::respondToBrickCollision(Ball& ball, const Brick& brick) const {
    // For simplicity, we'll just reverse the vertical velocity
    // In a more complex implementation, we might consider the angle of impact
    ball.setVelocity(ball.getDx(), -ball.getDy());
}

bool Collision::isColliding(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    return (ball.getX() < paddle.getX() + paddle.getWidth() &&
            ball.getX() + ball.getWidth() > paddle.getX() &&
            ball.getY() < paddle.getY() + paddle.getHeight() &&
            ball.getY() + ball.getHeight() > paddle.getY());
}

bool Collision::isColliding(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    return (ball.getX() < brick.getX() + brick.getWidth() &&
            ball.getX() + ball.getWidth() > brick.getX() &&
            ball.getY() < brick.getY() + brick.getHeight() &&
            ball.getY() + ball.getHeight() > brick.getY());
}

bool Collision::isColliding(const Brick& brick1, const Brick& brick2) const {
    // Simple axis-aligned bounding box collision detection
    return (brick1.getX() < brick2.getX() + brick2.getWidth() &&
            brick1.getX() + brick1.getWidth() > brick2.getX() &&
            brick1.getY() < brick2.getY() + brick2.getHeight() &&
            brick1.getY() + brick1.getHeight() > brick2.getY());
}