#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

// Run method implementation
int Game::run() {
    // Initialize game components
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse Y velocity on collision with paddle
            float newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
            
            // Update score
            score.update(10);
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            // Destroy the brick
            brick.destroy();
            
            // Reverse Y velocity on collision with brick
            float newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
            
            // Update score
            score.update(50);
        }
        
        // Move paddle (simulated input)
        if (i % 10 == 0) {
            paddle.moveUp();
        }
        if (i % 15 == 0) {
            paddle.moveDown();
        }
    }
    
    return 0;
}