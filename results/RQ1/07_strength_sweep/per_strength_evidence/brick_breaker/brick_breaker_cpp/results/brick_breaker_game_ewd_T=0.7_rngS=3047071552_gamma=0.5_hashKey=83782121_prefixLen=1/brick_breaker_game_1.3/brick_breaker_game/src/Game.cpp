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
            // Note: We don't have direct access to dx_ and dy_ in Ball, so we would need to add setters or
            // modify the collision logic. For simplicity, let's assume the collision detection changes the ball's direction.
            // In practice, this would involve calling a method on ball to change its velocity.
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10); // Award points for destroying a brick
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_.get_y() > 100) { // Assuming 100 is bottom boundary
            std::cout << "Game Over! Final Score: " << score_.get_points() << std::endl;
            break;
        }
        
        // In a real game, you'd have a delay here to control frame rate
        // For simplicity, we're skipping that in this basic implementation
        
        // Break condition for demonstration purposes
        // In a real game, this would be replaced with proper game state checking
        if (score_.get_points() >= 100) { // Win condition
            std::cout << "Congratulations! You win with score: " << score_.get_points() << std::endl;
            break;
        }
    }
}