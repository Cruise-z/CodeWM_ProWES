#include "Game.h"
#include <iostream>
#include <SFML/Window/Event.hpp>
#include <SFML/Window/Keyboard.hpp>

Game::Game() : ball(), paddle(), bricks(), collision(), score() {
    // Initialize bricks
    const int rows = 5;
    const int cols = 10;
    const float brickWidth = 75.0f;
    const float brickHeight = 20.0f;
    const float padding = 5.0f;
    const float startX = padding;
    const float startY = 50.0f;

    bricks.reserve(rows * cols);
    for (int row = 0; row < rows; ++row) {
        for (int col = 0; col < cols; ++col) {
            float x = startX + col * (brickWidth + padding);
            float y = startY + row * (brickHeight + padding);
            bricks.emplace_back(x, y, brickWidth, brickHeight);
        }
    }
}

void Game::run() {
    sf::RenderWindow window(sf::VideoMode(800, 600), "Pong Game");
    
    while (window.isOpen()) {
        sf::Event event;
        while (window.pollEvent(event)) {
            if (event.type == sf::Event::Closed) {
                window.close();
            }
        }
        
        handleInput();
        update();
        render();
    }
}

void Game::handleInput() {
    if (sf::Keyboard::isKeyPressed(sf::Keyboard::Left)) {
        paddle.moveLeft();
    }
    if (sf::Keyboard::isKeyPressed(sf::Keyboard::Right)) {
        paddle.moveRight();
    }
}

void Game::update() {
    ball.move();
    paddle.update();
    
    checkCollisions();
}

void Game::checkCollisions() {
    // Ball-Paddle collision
    if (collision.detectBallPaddle(ball, paddle)) {
        collision.handleBallPaddleCollision(ball, paddle);
    }
    
    // Ball-Brick collisions
    for (auto& brick : bricks) {
        if (!brick.isDestroyed() && collision.detectBallBrick(ball, brick)) {
            collision.handleBallBrickCollision(ball, brick);
            score.update(10);
        }
    }
    
    // Ball-Wall collisions
    if (collision.detectBallWall(ball)) {
        // Simple wall bounce logic - just reverse Y velocity
        sf::Vector2f currentVelocity = ball.getVelocity();
        ball.setVelocity(sf::Vector2f(currentVelocity.x, -currentVelocity.y));
    }
}

void Game::render() {
    sf::RenderWindow& window = *reinterpret_cast<sf::RenderWindow*>(nullptr); // Placeholder
    
    window.clear();
    
    ball.draw(window);
    paddle.draw(window);
    
    for (const auto& brick : bricks) {
        if (!brick.isDestroyed()) {
            brick.draw(window);
        }
    }
    
    window.display();
}