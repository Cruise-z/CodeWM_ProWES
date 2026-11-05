#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    return isColliding(
        ball.getX(), ball.getY(), 
        10.0f, 10.0f,  // Assuming ball size is 10x10
        paddle.getX(), paddle.getY(),
        paddle.getWidth(), paddle.getHeight()
    );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    return isColliding(
        ball.getX(), ball.getY(), 
        10.0f, 10.0f,  // Assuming ball size is 10x10
        brick.getX(), brick.getY(),
        brick.getWidth(), brick.getHeight()
    );
}

bool Collision::detectWallCollision(const Ball& ball, float window_width, float window_height) const {
    // Check left and right walls
    if (ball.getX() <= 0 || ball.getX() >= window_width) {
        return true;
    }
    
    // Check top and bottom walls
    if (ball.getY() <= 0 || ball.getY() >= window_height) {
        return true;
    }
    
    return false;
}

bool Collision::isColliding(float obj1_x, float obj1_y, float obj1_width, float obj1_height,
                           float obj2_x, float obj2_y, float obj2_width, float obj2_height) const {
    return (obj1_x < obj2_x + obj2_width &&
            obj1_x + obj1_width > obj2_x &&
            obj1_y < obj2_y + obj2_height &&
            obj1_y + obj1_height > obj2_y);
}