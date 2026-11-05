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

// Game run method implementation
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // For this exercise, we'll keep it simple and just print a message
    std::cout << "Game started!" << std::endl;
    
    // Example of using the components
    // This is where the actual game logic would go
    // For now, we'll simulate some basic interaction
    
    // Move the ball
    ball.move();
    
    // Move the paddle
    paddle.moveRight();
    
    // Check for collisions
    if (collision.detect(ball, paddle)) {
        // Handle collision with paddle
        std::cout << "Ball hit paddle!" << std::endl;
    }
    
    // Check for collision with brick
    if (collision.detect(ball, brick)) {
        // Handle collision with brick
        std::cout << "Ball hit brick!" << std::endl;
        brick.destroy();
        score.update(10);
    }
    
    std::cout << "Current score: " << score.getPoints() << std::endl;
}