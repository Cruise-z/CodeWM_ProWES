#include "Game.h"
#include <iostream>
#include <algorithm>

Game::Game() : ball(), paddle(), bricks(), collision(), score() {
    // Initialize bricks
    const int kBricksPerRow = 10;
    const int kBrickRows = 5;
    const float kBrickWidth = 75.0f;
    const float kBrickHeight = 20.0f;
    const float kHorizontalSpacing = 10.0f;
    const float kVerticalSpacing = 10.0f;
    const float kStartX = 50.0f;
    const float kStartY = 50.0f;

    bricks.clear();
    bricks.reserve(kBricksPerRow * kBrickRows);

    for (int row = 0; row < kBrickRows; ++row) {
        for (int col = 0; col < kBricksPerRow; ++col) {
            float x = kStartX + col * (kBrickWidth + kHorizontalSpacing);
            float y = kStartY + row * (kBrickHeight + kVerticalSpacing);
            bricks.emplace_back(x, y, kBrickWidth, kBrickHeight);
        }
    }
}

void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    while (true) {
        handleInput();
        update();
        render();
        
        // Simple frame rate limiting
        // In a real implementation, this would use proper timing
        // For now, just a small delay to make the game visible
        // This is just for demonstration purposes
        // In actual implementation, consider using std::this_thread::sleep_for
    }
}

void Game::update() {
    ball.move();
    checkCollisions();
    // Update score if needed
}

void Game::render() {
    // In a real implementation, this would draw the game elements
    // For now, just print some info
    std::cout << "Rendering game state...\n";
    std::cout << "Ball at (" << ball.get_x() << ", " << ball.get_y() << ")\n";
    std::cout << "Paddle at (" << paddle.get_x() << ", " << paddle.get_y() << ")\n";
    std::cout << "Score: " << score.get_points() << "\n";
    
    // Count remaining bricks
    int destroyed_count = std::count_if(bricks.begin(), bricks.end(),
        [](const Brick& b) { return b.is_destroyed(); });
    std::cout << "Bricks destroyed: " << destroyed_count << "/" << bricks.size() << "\n";
}

void Game::handleInput() {
    // In a real implementation, this would capture actual input
    // For now, just demonstrate the method exists
    static bool left_pressed = false;
    static bool right_pressed = false;
    
    if (!left_pressed && !right_pressed) {
        // Simulate some paddle movement for demo
        if (paddle.get_x() < 100.0f) {
            paddle.move_right();
        } else {
            paddle.move_left();
        }
        left_pressed = true;
        right_pressed = true;
    }
}

void Game::checkCollisions() {
    // Ball and paddle collision
    if (Collision::detectBallPaddle(ball, paddle)) {
        Collision::handleBallPaddleCollision(ball, paddle);
    }
    
    // Ball and wall collisions
    if (Collision::detectBallWalls(ball)) {
        // Reverse vertical velocity
        float current_dy = ball.get_y() < 0 ? -ball.get_y() : ball.get_y();
        ball.set_velocity(ball.get_x(), -current_dy);
    }
    
    // Ball and brick collisions
    for (auto& brick : bricks) {
        if (!brick.is_destroyed() && Collision::detectBallBrick(ball, brick)) {
            Collision::handleBallBrickCollision(ball, brick);
            score.update(10);
            brick.destroy();
        }
    }
}