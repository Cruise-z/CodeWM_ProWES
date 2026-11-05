#include "Game.h"
#include <iostream>
#include <algorithm>

Game::Game() : ball(400, 300, 2, 2, 10), 
               paddle(350, 550, 100, 20, 5),
               collision(),
               score() {
    // Initialize bricks
    for (int row = 0; row < 5; ++row) {
        for (int col = 0; col < 10; ++col) {
            bricks.emplace_back(col * 60 + 30, row * 30 + 50, 50, 20);
        }
    }
}

void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    while (!isGameOver() && !isLevelComplete()) {
        handleInput();
        updateGame();
        render();
    }
    
    if (isGameOver()) {
        std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
    } else if (isLevelComplete()) {
        std::cout << "Level Complete! Final Score: " << score.getPoints() << std::endl;
    }
}

void Game::updateGame() {
    ball.move();
    checkCollisions();
    updateScore();
}

void Game::handleInput() {
    // In a real implementation, this would read actual input
    // For now, we'll just move the paddle left and right
    static bool moving_right = true;
    
    if (moving_right) {
        paddle.moveRight();
        if (paddle.getX() + paddle.getWidth() >= 800) {
            moving_right = false;
        }
    } else {
        paddle.moveLeft();
        if (paddle.getX() <= 0) {
            moving_right = true;
        }
    }
}

void Game::render() {
    // In a real implementation, this would draw the game state
    // For now, we'll just print some debug info
    std::cout << "Ball at (" << ball.getX() << ", " << ball.getY() << ")" << std::endl;
    std::cout << "Paddle at (" << paddle.getX() << ", " << paddle.getY() << ")" << std::endl;
    std::cout << "Score: " << score.getPoints() << std::endl;
    std::cout << "---" << std::endl;
}

void Game::checkCollisions() {
    // Ball-Paddle collision
    if (collision.detect(ball, paddle)) {
        ball.reverseY();
        // Add some variation to the ball's horizontal direction
        if (ball.getDx() > 0) {
            ball.setVelocity(3, -ball.getDy());
        } else {
            ball.setVelocity(-3, -ball.getDy());
        }
    }
    
    // Ball-Brick collisions
    auto it = bricks.begin();
    while (it != bricks.end()) {
        if (!it->isDestroyed() && collision.detect(ball, *it)) {
            it->destroy();
            ball.reverseY();
            updateScore();
            it = bricks.erase(it);
        } else {
            ++it;
        }
    }
    
    // Wall collisions
    if (ball.getX() <= 0 || ball.getX() >= 800) {
        ball.reverseX();
    }
    if (ball.getY() <= 0) {
        ball.reverseY();
    }
    if (ball.getY() >= 600) {
        // Game over condition
        // For simplicity, we'll just end the game here
    }
}

void Game::updateScore() {
    // In a more complex implementation, this might be called more frequently
    // For now, we're just checking if any bricks were destroyed
    // This method exists for consistency with the interface
}

void Game::resetLevel() {
    // Reset ball position
    ball.setPosition(400, 300);
    ball.setVelocity(2, 2);
    
    // Reset paddle position
    paddle.setPosition(350, 550);
    
    // Reset bricks
    bricks.clear();
    for (int row = 0; row < 5; ++row) {
        for (int col = 0; col < 10; ++col) {
            bricks.emplace_back(col * 60 + 30, row * 30 + 50, 50, 20);
        }
    }
    
    // Reset score
    score = Score();
}

bool Game::isGameOver() const {
    // Game over when ball goes below screen
    return ball.getY() >= 600;
}

bool Game::isLevelComplete() const {
    // Level complete when all bricks are destroyed
    return std::all_of(bricks.begin(), bricks.end(), 
                       [](const Brick& b) { return b.isDestroyed(); });
}