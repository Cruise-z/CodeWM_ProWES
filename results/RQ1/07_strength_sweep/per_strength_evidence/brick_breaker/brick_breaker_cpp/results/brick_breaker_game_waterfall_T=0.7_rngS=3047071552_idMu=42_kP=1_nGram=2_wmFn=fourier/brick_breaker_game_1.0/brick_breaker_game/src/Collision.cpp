#include "Collision.h"

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x coordinate is within paddle's x range
    bool x_collision = (ball.getX() + ball.getRadius() > paddle.getX() && 
                        ball.getX() - ball.getRadius() < paddle.getX() + paddle.getWidth());
    
    // Check if ball's y coordinate is within paddle's y range
    bool y_collision = (ball.getY() + ball.getRadius() > paddle.getY() && 
                        ball.getY() - ball.getRadius() < paddle.getY() + paddle.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Simple axis-aligned bounding box collision detection
    // Check if ball's x coordinate is within brick's x range
    bool x_collision = (ball.getX() + ball.getRadius() > brick.getX() && 
                        ball.getX() - ball.getRadius() < brick.getX() + brick.getWidth());
    
    // Check if ball's y coordinate is within brick's y range
    bool y_collision = (ball.getY() + ball.getRadius() > brick.getY() && 
                        ball.getY() - ball.getRadius() < brick.getY() + brick.getHeight());
    
    return x_collision && y_collision;
}

bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
    // Simple axis-aligned bounding box collision detection
    return (brick1.getX() < brick2.getX() + brick2.getWidth() &&
            brick1.getX() + brick1.getWidth() > brick2.getX() &&
            brick1.getY() < brick2.getY() + brick2.getHeight() &&
            brick1.getY() + brick1.getHeight() > brick2.getY());
}