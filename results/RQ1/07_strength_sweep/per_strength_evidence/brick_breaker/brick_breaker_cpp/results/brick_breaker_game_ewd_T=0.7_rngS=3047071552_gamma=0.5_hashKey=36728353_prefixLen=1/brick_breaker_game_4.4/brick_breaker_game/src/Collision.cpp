#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) const {
    // Check if ball and paddle overlap horizontally
    bool horizontalCollision = (ball.getX() + 10.0f > paddle.getX() && 
                                ball.getX() < paddle.getX() + paddle.getWidth());
    
    // Check if ball and paddle overlap vertically
    bool verticalCollision = (ball.getY() + 10.0f > paddle.getY() && 
                              ball.getY() < paddle.getY() + paddle.getHeight());
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) const {
    // Check if ball and brick overlap horizontally
    bool horizontalCollision = (ball.getX() + 10.0f > brick.getX() && 
                                ball.getX() < brick.getX() + brick.getWidth());
    
    // Check if ball and brick overlap vertically
    bool verticalCollision = (ball.getY() + 10.0f > brick.getY() && 
                              ball.getY() < brick.getY() + brick.getHeight());
    
    // Return true if both horizontal and vertical collisions occur
    return horizontalCollision && verticalCollision;
}

bool Collision::detectBallWall(const Ball& ball, float screenWidth, float screenHeight) const {
    // Check if ball hits left or right wall
    if (ball.getX() <= 0.0f || ball.getX() + 10.0f >= screenWidth) {
        return true;
    }
    
    // Check if ball hits top or bottom wall
    if (ball.getY() <= 0.0f || ball.getY() + 10.0f >= screenHeight) {
        return true;
    }
    
    return false;
}