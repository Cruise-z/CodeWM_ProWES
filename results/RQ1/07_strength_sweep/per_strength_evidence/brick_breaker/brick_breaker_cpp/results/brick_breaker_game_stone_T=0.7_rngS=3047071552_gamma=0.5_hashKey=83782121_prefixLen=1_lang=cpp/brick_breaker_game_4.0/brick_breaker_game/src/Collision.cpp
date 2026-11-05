#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    return detect(ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10
                 paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    return detect(ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10
                 brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
}

// Detect collision between two rectangles
bool Collision::detect(const int x1, const int y1, const int width1, const int height1,
                       const int x2, const int y2, const int width2, const int height2) {
    return (x1 < x2 + width2 && x1 + width1 > x2 &&
            y1 < y2 + height2 && y1 + height1 > y2);
}