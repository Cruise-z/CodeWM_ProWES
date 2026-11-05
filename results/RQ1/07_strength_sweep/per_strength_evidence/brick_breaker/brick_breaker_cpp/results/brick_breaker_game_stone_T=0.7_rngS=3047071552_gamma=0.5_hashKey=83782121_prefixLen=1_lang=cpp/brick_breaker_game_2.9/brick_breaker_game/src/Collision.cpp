#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    return detectRectangles(
        ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10 pixels
        paddle.getX(), paddle.getY(), 
        paddle.getWidth(), paddle.getHeight()
    );
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    return detectRectangles(
        ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10 pixels
        brick.getX(), brick.getY(), 
        brick.getWidth(), brick.getHeight()
    );
}

// Detect collision between two rectangles
bool Collision::detectRectangles(int x1, int y1, int width1, int height1,
                                int x2, int y2, int width2, int height2) {
    return (x1 < x2 + width2 &&
            x1 + width1 > x2 &&
            y1 < y2 + height2 &&
            y1 + height1 > y2);
}