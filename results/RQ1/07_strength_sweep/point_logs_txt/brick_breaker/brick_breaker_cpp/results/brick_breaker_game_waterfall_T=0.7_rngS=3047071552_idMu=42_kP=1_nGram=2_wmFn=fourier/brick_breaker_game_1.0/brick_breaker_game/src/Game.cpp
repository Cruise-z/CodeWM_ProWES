#include "Game.h"
#include <iostream>
#include <algorithm>

Game::Game() : is_running(false) {
    // Initialize bricks in a grid pattern
    const int rows = 5;
    const int cols = 10;
    const float brick_width = 75.0f;
    const float brick_height = 20.0f;
    const float padding = 5.0f;
    const float offset_x = 50.0f;
    const float offset_y = 50.0f;
    
    bricks.clear();
    bricks.reserve(rows * cols);
    
    for (int row = 0; row < rows; ++row) {
        for (int col = 0; col < cols; ++col) {
            auto brick = std::make_unique<Brick>();
            brick->setPosition(
                offset_x + col * (brick_width + padding),
                offset_y + row * (brick_height + padding)
            );
            brick->setSize(brick_width, brick_height);
            bricks.push_back(std::move(brick));
        }
    }
}

void Game::run() {
    is_running = true;
    std::cout << "Game started!\n";
    
    while (is_running) {
        handle_input();
        update();
        render();
        
        // Simple frame rate control
        usleep(16000); // ~60 FPS
    }
    
    std::cout << "Game ended.\n";
}

void Game::update() {
    ball.move();
    paddle.move();
    check_collisions();
}

void Game::render() {
    // In a real implementation, this would render the game state
    // For now, just print some debug info
    std::cout << "Rendering...\n";
    std::cout << "Ball position: (" << ball.getX() << ", " << ball.getY() << ")\n";
    std::cout << "Paddle position: (" << paddle.getX() << ", " << paddle.getY() << ")\n";
    std::cout << "Score: " << score.getPoints() << "\n";
}

void Game::handle_input() {
    // In a real implementation, this would handle user input
    // For now, we'll just move the paddle horizontally
    static bool moving_right = true;
    float paddle_x = paddle.getX();
    
    if (moving_right) {
        paddle_x += 5.0f;
        if (paddle_x > 800 - paddle.getWidth()) {
            moving_right = false;
        }
    } else {
        paddle_x -= 5.0f;
        if (paddle_x < 0) {
            moving_right = true;
        }
    }
    
    paddle.setPosition(paddle_x, paddle.getY());
}

void Game::check_collisions() {
    // Ball-Paddle collision
    if (collision.detect(ball, paddle)) {
        // Reverse ball's vertical velocity when hitting paddle
        float current_velocity_y = ball.getVelocityY();
        ball.setVelocity(ball.getVelocityX(), -current_velocity_y);
        
        // Add some horizontal velocity based on where the ball hits the paddle
        float paddle_center = paddle.getX() + paddle.getWidth() / 2;
        float ball_center = ball.getX();
        float diff = ball_center - paddle_center;
        ball.setVelocity(diff * 0.1f, ball.getVelocityY());
        
        // Update score
        score.update(10);
    }
    
    // Ball-Brick collisions
    for (auto& brick : bricks) {
        if (!brick->getIsDestroyed() && collision.detect(ball, *brick)) {
            brick->destroy();
            // Reverse ball's vertical velocity when hitting brick
            float current_velocity_y = ball.getVelocityY();
            ball.setVelocity(ball.getVelocityX(), -current_velocity_y);
            
            // Update score
            score.update(50);
            break; // Only process one collision per frame
        }
    }
    
    // Ball-Wall collisions (left/right)
    if (ball.getX() - ball.getRadius() <= 0 || 
        ball.getX() + ball.getRadius() >= 800) {
        float current_velocity_x = ball.getVelocityX();
        ball.setVelocity(-current_velocity_x, ball.getVelocityY());
    }
    
    // Ball-Wall collisions (top)
    if (ball.getY() - ball.getRadius() <= 0) {
        float current_velocity_y = ball.getVelocityY();
        ball.setVelocity(ball.getVelocityX(), -current_velocity_y);
    }
    
    // Ball falls below paddle (game over condition)
    if (ball.getY() - ball.getRadius() > 600) {
        reset_game();
    }
}

void Game::reset_game() {
    // Reset ball position
    ball.setPosition(400, 300);
    ball.setVelocity(3.0f, -3.0f);
    
    // Reset paddle position
    paddle.setPosition(350, 550);
    
    // Reset bricks
    for (auto& brick : bricks) {
        brick->setPosition(brick->getX(), brick->getY()); // Reset to original position
        brick->destroy(); // Reset destroyed state if needed
    }
    
    // Reset score
    score.update(-score.getPoints()); // Reset to zero
    
    std::cout << "Game reset!\n";
}