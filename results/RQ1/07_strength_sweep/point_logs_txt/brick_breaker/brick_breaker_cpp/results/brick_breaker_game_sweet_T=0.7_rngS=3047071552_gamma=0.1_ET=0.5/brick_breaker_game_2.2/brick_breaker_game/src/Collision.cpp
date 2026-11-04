#include "Collision.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
    // Check if ball and paddle overlap horizontally
    bool horizontal_collision = (ball.getX() + 5 >= paddle.getX()) && 
                                (ball.getX() <= paddle.getX() + paddle.getWidth());
    
    // Check if ball and paddle overlap vertically
    bool vertical_collision = (ball.getY() + 5 >= paddle.getY()) && 
                              (ball.getY() <= paddle.getY() + paddle.getHeight());
    
    return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
    // Check if ball and brick overlap horizontally
    bool horizontal_collision = (ball.getX() + 5 >= brick.getX()) && 
                                (ball.getX() <= brick.getX() + brick.getWidth());
    
    // Check if ball and brick overlap vertically
    bool vertical_collision = (ball.getY() + 5 >= brick.getY()) && 
                              (ball.getY() <= brick.getY() + brick.getHeight());
    
    return horizontal_collision && vertical_collision;
}

void Collision::respondToPaddleCollision(Ball& ball, const Paddle& paddle) const {
    // Reverse the ball's horizontal direction when hitting the paddle
    ball.setVelocityX(-ball.getVelocityX());
    
    // Add some vertical movement to make the bounce more dynamic
    // The bounce angle depends on where the ball hits the paddle
    int paddle_center_y = paddle.getY() + paddle.getHeight() / 2;
    int ball_center_y = ball.getY() + 5; // Assuming ball radius is 5
    
    if (ball_center_y < paddle_center_y) {
        // Ball hits top half of paddle
        ball.setVelocityY(-abs(ball.getVelocityY()));
    } else if (ball_center_y > paddle_center_y) {
        // Ball hits bottom half of paddle
        ball.setVelocityY(abs(ball.getVelocityY()));
    }
    // If ball hits center, keep vertical velocity unchanged
}

void Collision::respondToBrickCollision(Ball& ball, Brick& brick) const {
    // Mark brick as destroyed
    brick.destroy();
    
    // Reverse the ball's vertical direction when hitting a brick
    ball.setVelocityY(-ball.getVelocityY());
}