#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s)
    : ball(b), paddle(p), brick(br), collision(c), score(s) {}

// Destructor implementation
Game::~Game() {}

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball.setPosition(400.0f, 300.0f);
    paddle.setPosition(350.0f, 550.0f);
    brick.setPosition(50.0f, 50.0f);
    
    // Main game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Move paddle (in a real game this would be controlled by input)
        paddle.move(10.0f, 0.0f);
        
        // Detect collisions
        if (Collision::detect(ball, paddle)) {
            // Reverse ball vertical velocity on paddle hit
            auto velocity = ball.getVelocity();
            ball.setVelocity(velocity.first, -velocity.second);
            
            // Update score
            score.update(10);
        }
        
        if (Collision::detect(ball, brick)) {
            // Destroy brick
            brick.destroy();
            
            // Reverse ball vertical velocity on brick hit
            auto velocity = ball.getVelocity();
            ball.setVelocity(velocity.first, -velocity.second);
            
            // Update score
            score.update(50);
        }
        
        // Check if ball is out of bounds (simple game over condition)
        auto pos = ball.getPosition();
        if (pos.second > 600.0f) {
            std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
            break;
        }
        
        // Break condition for demo purposes - in a real game this would be more complex
        if (score.getPoints() >= 100) {
            std::cout << "You Win! Final Score: " << score.getPoints() << std::endl;
            break;
        }
    }
}