#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    return ball.get_x() - ball.get_radius() < paddle.get_x() + paddle.get_width() &&
           ball.get_x() + ball.get_radius() > paddle.get_x() &&
           ball.get_y() - ball.get_radius() < paddle.get_y() + paddle.get_height() &&
           ball.get_y() + ball.get_radius() > paddle.get_y();
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    return ball.get_x() - ball.get_radius() < brick.get_x() + brick.get_width() &&
           ball.get_x() + ball.get_radius() > brick.get_x() &&
           ball.get_y() - ball.get_radius() < brick.get_y() + brick.get_height() &&
           ball.get_y() + ball.get_radius() > brick.get_y();
}

bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Simple axis-aligned bounding box collision detection
    return brick1.get_x() < brick2.get_x() + brick2.get_width() &&
           brick1.get_x() + brick1.get_width() > brick2.get_x() &&
           brick1.get_y() < brick2.get_y() + brick2.get_height() &&
           brick1.get_y() + brick1.get_height() > brick2.get_y();
}