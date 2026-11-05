#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) {
    // Check if ball's x position intersects with paddle's x position
    if (ball.getX() + 5 >= paddle.getX() && ball.getX() <= paddle.getX() + paddle.getWidth()) {
        // Check if ball's y position intersects with paddle's y position
        if (ball.getY() + 5 >= paddle.getY() && ball.getY() <= paddle.getY() + paddle.getHeight()) {
            return true;
        }
    }
    return false;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) {
    // Check if ball's x position intersects with brick's x position
    if (ball.getX() + 5 >= brick.getX() && ball.getX() <= brick.getX() + brick.getWidth()) {
        // Check if ball's y position intersects with brick's y position
        if (ball.getY() + 5 >= brick.getY() && ball.getY() <= brick.getY() + brick.getHeight()) {
            return true;
        }
    }
    return false;
}