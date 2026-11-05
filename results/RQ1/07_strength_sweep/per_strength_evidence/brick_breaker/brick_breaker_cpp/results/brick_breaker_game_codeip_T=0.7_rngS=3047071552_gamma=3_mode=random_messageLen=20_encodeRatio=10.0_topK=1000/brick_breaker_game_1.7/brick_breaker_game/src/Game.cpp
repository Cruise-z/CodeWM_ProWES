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
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball.setPosition(400, 300);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            collision.resolve(ball, paddle);
        }
        
        if (collision.detect(ball, brick)) {
            collision.resolve(ball, brick);
            brick.destroy();
            score.update(10);
        }
        
        // Simple game exit condition (for demo purposes)
        // In a real game, this would be replaced with proper game state management
        if (!brick.isActive()) {
            std::cout << "Game Over! Final Score: " << score.getValue() << std::endl;
            break;
        }
    }
}