#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return rectanglesOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Ball size: 10x10
        paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
    );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return rectanglesOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Ball size: 10x10
        brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
    );
}

void Collision::handleResponse(Ball& ball, const Paddle& paddle) const {
    // Reverse ball's vertical velocity on collision with paddle
    ball.setVelocity(ball.getDx(), -ball.getDy());
}

void Collision::handleResponse(Ball& ball, const Brick& brick) const {
    // Reverse ball's vertical velocity on collision with brick
    ball.setVelocity(ball.getDx(), -ball.getDy());
}

bool Collision::rectanglesOverlap(float x1, float y1, float w1, float h1,
                                  float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}