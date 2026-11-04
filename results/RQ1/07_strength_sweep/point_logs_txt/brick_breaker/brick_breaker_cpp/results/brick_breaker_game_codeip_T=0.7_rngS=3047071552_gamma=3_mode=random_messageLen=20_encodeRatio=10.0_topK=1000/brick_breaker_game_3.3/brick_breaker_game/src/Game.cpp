#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : ball(Ball()),
      paddle(Paddle()),
      brick(Brick()),
      collision(Collision()),
      score(Score()) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() = default;

/**
 * @brief Run the main game loop
 * @return std::string Status message
 */
std::string Game::run() {
    // Initialize game entities
    ball.setPosition(400, 300);
    ball.setVelocity(2.0, -2.0);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball.move();
        
        // Check collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            double new_dx = ball.getDX();
            double new_dy = -ball.getDY();
            ball.setVelocity(new_dx, new_dy);
            
            // Update score
            score.update(10);
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick on hit
            brick.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            double new_dx = ball.getDX();
            double new_dy = -ball.getDY();
            ball.setVelocity(new_dx, new_dy);
            
            // Update score
            score.update(50);
        }
    }
    
    return "Game completed successfully";
}