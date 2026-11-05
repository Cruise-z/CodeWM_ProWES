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
Game::~Game() {}

// Run method implementation
void Game::run() {
    // Simple game loop for demonstration purposes
    // In a real implementation, this would contain more complex game logic
    std::cout << "Game started!" << std::endl;
    
    // Example of using components
    ball.move();
    paddle.move(10);
    
    // Check for collisions
    if (collision.detect(ball, paddle)) {
        std::cout << "Ball hit paddle!" << std::endl;
    }
    
    if (collision.detect(ball, brick)) {
        std::cout << "Ball hit brick!" << std::endl;
        brick.destroy();
        score.update(10);
    }
    
    std::cout << "Current score: " << score.getScore() << std::endl;
    std::cout << "Game ended!" << std::endl;
}