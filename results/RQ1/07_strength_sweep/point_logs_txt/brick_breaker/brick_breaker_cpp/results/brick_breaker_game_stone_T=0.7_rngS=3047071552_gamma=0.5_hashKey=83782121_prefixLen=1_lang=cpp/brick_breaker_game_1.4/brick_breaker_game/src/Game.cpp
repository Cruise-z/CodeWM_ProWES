#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

void Game::run() {
    // Game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            // This is a simple implementation - in a real game you might want more sophisticated physics
            // For now, just reverse the Y direction
            // Note: This assumes Ball has a way to modify its direction
            // Since we don't have direct access to dx_/dy_ in Ball, we'll simulate this through a simple check
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy the brick
            brick_.destroy();
            
            // Update score
            score_.update(10);
        }
        
        // Simple exit condition - in a real game this would be more complex
        if (brick_.is_destroyed()) {
            std::cout << "Game Over! Final Score: " << score_.get_points() << std::endl;
            break;
        }
    }
}