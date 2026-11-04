#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return rectangles_overlap(
        ball.get_x(), ball.get_y(), 10, 10,  // Ball is 10x10
        paddle.get_x(), paddle.get_y(), 
        paddle.get_width(), paddle.get_height()
    );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return rectangles_overlap(
        ball.get_x(), ball.get_y(), 10, 10,  // Ball is 10x10
        brick.get_x(), brick.get_y(), 
        brick.get_width(), brick.get_height()
    );
}

bool Collision::rectangles_overlap(float x1, float y1, float w1, float h1,
                                   float x2, float y2, float w2, float h2) const {
    return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}