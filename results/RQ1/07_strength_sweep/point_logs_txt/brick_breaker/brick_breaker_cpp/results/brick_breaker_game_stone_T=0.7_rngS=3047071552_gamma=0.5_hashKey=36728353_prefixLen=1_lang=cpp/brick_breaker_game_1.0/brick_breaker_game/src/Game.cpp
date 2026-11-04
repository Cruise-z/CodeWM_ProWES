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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Move the paddle (in a real game, this would be controlled by user input)
        paddle.moveRight();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Handle paddle collision
            // In a real implementation, this would reverse the ball's vertical velocity
        }
        
        if (collision.detect(ball, brick)) {
            // Handle brick collision
            brick.destroy();
            score.update(10); // Add points for destroying a brick
        }
        
        // Simple game logic: break if ball goes off screen or brick is destroyed
        if (ball.getY() > 600 || brick.isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Game over! Final score: " << score.getPoints() << std::endl;
}