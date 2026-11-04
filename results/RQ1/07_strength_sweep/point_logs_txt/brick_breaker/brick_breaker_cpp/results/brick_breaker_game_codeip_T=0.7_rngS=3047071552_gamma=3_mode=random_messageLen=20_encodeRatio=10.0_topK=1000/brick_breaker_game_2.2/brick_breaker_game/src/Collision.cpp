#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Assuming ball size is 10x10
        paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight()
    );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return checkRectangleOverlap(
        ball.getX(), ball.getY(), 10.0f, 10.0f,  // Assuming ball size is 10x10
        brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight()
    );
}

void Collision::respond(Ball& ball, const Paddle& paddle, const Brick& brick, bool isBrickCollision) const {
    if (isBrickCollision) {
        // Simple bounce off brick - reverse vertical velocity
        ball.setVelocity(ball.getDX(), -ball.getDY());
    } else {
        // Bounce off paddle - reverse vertical velocity and add some horizontal offset
        float newDx = ball.getDX() + (ball.getX() - (paddle.getX() + paddle.getWidth() / 2.0f)) * 0.1f;
        ball.setVelocity(newDx, -ball.getDY());
    }
}

bool Collision::checkRectangleOverlap(float x1, float y1, float w1, float h1, 
                                     float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}