#include "Game.h"
#include <iostream>
#include <SFML/Graphics.hpp>

Game::Game() : ball(), paddle(), bricks(), collision(), score() {
    // Initialize bricks
    for (int row = 0; row < 5; ++row) {
        for (int col = 0; col < 10; ++col) {
            bricks.emplace_back(col * 80 + 50, row * 30 + 50);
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
    
    // Ball-Wall collision
    if (collision.detectBallWall(ball)) {
        // Reverse ball direction
        sf::Vector2f currentVelocity = ball.getVelocity();
        ball.setVelocity(sf::Vector2f(-currentVelocity.x, -currentVelocity.y));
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