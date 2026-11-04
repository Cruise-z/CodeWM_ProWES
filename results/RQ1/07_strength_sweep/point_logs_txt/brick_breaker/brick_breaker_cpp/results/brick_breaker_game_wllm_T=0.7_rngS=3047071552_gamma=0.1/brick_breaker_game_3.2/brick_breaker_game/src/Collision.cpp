#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Detects collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball and paddle overlap horizontally
    bool horizontalOverlap = (ball.getX() + ball.getRadius() >= paddle.getX()) &&
                             (ball.getX() - ball.getRadius() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball and paddle overlap vertically
    bool verticalOverlap = (ball.getY() + ball.getRadius() >= paddle.getY()) &&
                           (ball.getY() - ball.getRadius() <= paddle.getY() + paddle.getHeight());
    
    // Return true if both overlaps occur (collision detected)
    return horizontalOverlap && verticalOverlap;
}

// Detects collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball and brick overlap horizontally
    bool horizontalOverlap = (ball.getX() + ball.getRadius() >= brick.getX()) &&
                             (ball.getX() - ball.getRadius() <= brick.getX() + brick.getWidth());
    
    // Check if ball and brick overlap vertically
    bool verticalOverlap = (ball.getY() + ball.getRadius() >= brick.getY()) &&
                           (ball.getY() - ball.getRadius() <= brick.getY() + brick.getHeight());
    
    // Return true if both overlaps occur (collision detected)
    return horizontalOverlap && verticalOverlap;
}

// Detects collision between two bricks
bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Check if brick1 and brick2 overlap horizontally
    bool horizontalOverlap = (brick1.getX() + brick1.getWidth() >= brick2.getX()) &&
                             (brick1.getX() <= brick2.getX() + brick2.getWidth());
    
    // Check if brick1 and brick2 overlap vertically
    bool verticalOverlap = (brick1.getY() + brick1.getHeight() >= brick2.getY()) &&
                           (brick1.getY() <= brick2.getY() + brick2.getHeight());
    
    // Return true if both overlaps occur (collision detected)
    return horizontalOverlap && verticalOverlap;
}