#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

Game::~Game() = default;

void Game::run() {
    // Simple game loop for demonstration purposes
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Move the ball
    ball_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        // Handle paddle collision - reverse Y velocity
        int newDx = ball_.getDX();
        int newDy = -ball_.getDY();
        ball_.setVelocity(newDx, newDy);
        
        // Update score
        score_.update(10);
    }
    
    if (collision_.detect(ball_, brick_)) {
        // Handle brick collision - reverse Y velocity
        int newDx = ball_.getDX();
        int newDy = -ball_.getDY();
        ball_.setVelocity(newDx, newDy);
        
        // Destroy the brick
        brick_.destroy();
        
        // Update score
        score_.update(50);
    }
    
    std::cout << "Current score: " << score_.getPoints() << std::endl;
}