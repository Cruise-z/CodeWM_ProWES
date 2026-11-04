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
            // Since we don't have direct access to dx_/dy_ in Ball, we'll simulate a bounce
            // In practice, this would need to be handled differently
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy the brick and update score
            brick_.destroy();
            score_.update(10); // Award points for destroying a brick
            
            // In a full implementation, we'd check if all bricks are destroyed
            // and potentially end the game or advance to next level
        }
        
        // For demo purposes, we'll break after one iteration
        // In a real game, this loop would continue until game over conditions
        break;
    }
}