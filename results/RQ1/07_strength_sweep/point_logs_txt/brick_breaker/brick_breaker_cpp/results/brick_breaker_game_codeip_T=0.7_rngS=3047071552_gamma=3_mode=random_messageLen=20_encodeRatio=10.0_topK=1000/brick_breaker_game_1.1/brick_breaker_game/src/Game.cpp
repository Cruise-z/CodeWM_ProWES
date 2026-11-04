#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation - initialize references to game components
Game::Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s)
    : ball(b), paddle(p), brick(br), collision(c), score(s) {}

// Run method implements the main game loop
void Game::run() {
    // Initialize game components
    ball.setPosition(400, 300);
    ball.setVelocity(2, -2);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    brick.setDimensions(60, 20);
    
    // Simple game loop - in a real implementation this would be more sophisticated
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            auto velocity = ball.getVelocity();
            ball.setVelocity(velocity.first, -velocity.second);
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick on collision
            brick.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            auto velocity = ball.getVelocity();
            ball.setVelocity(velocity.first, -velocity.second);
            
            // Update score
            score.update(10);
        }
        
        // Move the paddle (in a real game, this would be controlled by input)
        if (i % 10 == 0) {
            paddle.moveLeft();
        } else if (i % 10 == 5) {
            paddle.moveRight();
        }
        
        // Print current score for demonstration
        std::cout << "Score: " << score.getPoints() << std::endl;
    }
}