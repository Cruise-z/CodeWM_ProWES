#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

void Game::run() {
    // Main game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Move paddle
        paddle.move();
        
        // Check collisions
        if (collision.detect(ball, paddle)) {
            // Handle paddle collision
            // In a real implementation, this might reverse ball direction or add effects
        }
        
        if (collision.detect(ball, brick)) {
            // Handle brick collision
            brick.destroy();
            score.update(10);
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > 600) { // Assuming screen height is 600
            std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
            break;
        }
        
        // Check if all bricks are destroyed
        if (brick.isDestroyed()) {
            std::cout << "You Win! Final Score: " << score.getScore() << std::endl;
            break;
        }
        
        // In a real game, we would have proper timing and rendering here
        // For this simplified version, we'll just break after one iteration
        // to demonstrate the core mechanics
        break;
    }
}