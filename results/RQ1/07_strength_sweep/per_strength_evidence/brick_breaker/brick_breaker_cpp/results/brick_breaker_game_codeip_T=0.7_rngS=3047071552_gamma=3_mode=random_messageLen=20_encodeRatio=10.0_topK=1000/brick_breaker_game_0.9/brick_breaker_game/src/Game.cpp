#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

int Game::run() {
    try {
        // Main game loop
        while (true) {
            // Move the ball
            ball_.move();
            
            // Check for collisions
            if (collision_.detect(ball_, paddle_)) {
                // Reverse ball direction on paddle hit
                ball_.reverseDirectionY();
                
                // Update score
                score_.update(10);
            }
            
            if (collision_.detect(ball_, brick_)) {
                // Destroy brick on ball hit
                brick_.destroy();
                
                // Reverse ball direction on brick hit
                ball_.reverseDirectionY();
                
                // Update score
                score_.update(50);
            }
            
            // Simple game exit condition (for demo purposes)
            // In a real game, this would be more sophisticated
            if (brick_.isDestroyed()) {
                std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
                break;
            }
        }
        
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Game error: " << e.what() << std::endl;
        return 1;
    }
}