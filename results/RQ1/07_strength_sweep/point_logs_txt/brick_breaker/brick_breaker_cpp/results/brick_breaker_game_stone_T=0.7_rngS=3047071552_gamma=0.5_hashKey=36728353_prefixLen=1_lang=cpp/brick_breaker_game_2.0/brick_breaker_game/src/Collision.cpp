#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

bool Collision::detectBallPaddle(const Ball& ball, const Paddle& paddle) {
    // Check if ball's horizontal position intersects with paddle's horizontal position
    bool horizontalCollision = (ball.getX() + ball.getRadius() >= paddle.getX()) &&
                               (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball's vertical position intersects with paddle's vertical position
    bool verticalCollision = (ball.getY() + ball.getRadius() >= paddle.getY()) &&
                             (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    return horizontalCollision && verticalCollision;
}

bool Collision::detectBallBrick(const Ball& ball, const Brick& brick) {
    // Check if ball's horizontal position intersects with brick's horizontal position
    bool horizontalCollision = (ball.getX() + ball.getRadius() >= brick.getX()) &&
                               (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if ball's vertical position intersects with brick's vertical position
    bool verticalCollision = (ball.getY() + ball.getRadius() >= brick.getY()) &&
                             (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    return horizontalCollision && verticalCollision;
}

bool Collision::detectBallWall(const Ball& ball, float screenWidth, float screenHeight) {
    // Check collision with left or right walls
    bool leftWallCollision = (ball.getX() - ball.getRadius() <= 0.0f);
    bool rightWallCollision = (ball.getX() + ball.getRadius() >= screenWidth);
    
    // Check collision with top or bottom walls
    bool topWallCollision = (ball.getY() - ball.getRadius() <= 0.0f);
    bool bottomWallCollision = (ball.getY() + ball.getRadius() >= screenHeight);
    
    return leftWallCollision || rightWallCollision || topWallCollision || bottomWallCollision;
}