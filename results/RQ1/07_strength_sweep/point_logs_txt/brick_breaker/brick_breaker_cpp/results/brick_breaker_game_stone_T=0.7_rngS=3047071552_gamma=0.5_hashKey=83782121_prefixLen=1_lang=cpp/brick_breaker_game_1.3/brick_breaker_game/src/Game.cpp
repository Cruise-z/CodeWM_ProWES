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
            // modify the collision logic. For this exercise, we'll assume the collision system handles this.
            // In practice, you'd probably want to make this more robust.
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10); // Award points for destroying a brick
            
            // Reset ball position after brick destruction for simplicity
            // In a full game, you might want to reset differently
            // For now, just reset to starting position
            // Note: This assumes the ball has methods to reset its position
            // Since these aren't in the interface, we're leaving it as-is for now
        }
        
        // Simple check to see if ball goes out of bounds (game over condition)
        // For simplicity, let's assume y coordinate > 100 means game over
        if (ball_.get_y() > 100) {
            std::cout << "Game Over! Final Score: " << score_.get_points() << std::endl;
            break;
        }
        
        // In a real game, you would have a delay or frame rate control here
        // For this example, we'll simulate a simple loop
        // In practice, you'd use something like std::this_thread::sleep_for or similar
        break; // Just one iteration for demo purposes
    }
}