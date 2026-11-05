#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s)
    : ball(b), paddle(p), brick(br), collision(c), score(s) {}

void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(350, 550);
    brick.setPosition(350, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            ball.reverseY();
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            brick.destroy();
            ball.reverseY();
            score.update(10);
        }
        
        // Check if ball hits top wall
        if (ball.getY() <= 0) {
            ball.reverseY();
        }
        
        // Check if ball hits side walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.reverseX();
        }
        
        // Check if ball falls below paddle
        if (ball.getY() > 600) {
            std::cout << "Game Over! Final score: " << score.getPoints() << std::endl;
            break;
        }
        
        // Move paddle (simple AI)
        if (ball.getX() < paddle.getX()) {
            paddle.moveLeft();
        } else {
            paddle.moveRight();
        }
    }
    
    std::cout << "Game ended. Final score: " << score.getPoints() << std::endl;
}