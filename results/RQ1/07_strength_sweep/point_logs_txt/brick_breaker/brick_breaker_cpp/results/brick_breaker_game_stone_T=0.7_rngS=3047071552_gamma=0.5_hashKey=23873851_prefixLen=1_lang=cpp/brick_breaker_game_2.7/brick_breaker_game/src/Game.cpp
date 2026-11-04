#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

// Destructor implementation
Game::~Game() = default;

// Game run implementation
void Game::run() {
    // Initialize game state
    ball.setPosition(50, 50);
    paddle.setPosition(50, 90);
    brick.setPosition(10, 10);
    
    // Simple game loop
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse vertical direction on paddle hit
            ball.setDY(-ball.getDY());
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick on hit
            brick.destroy();
            
            // Update score
            score.update(10);
            
            // Reverse vertical direction on brick hit
            ball.setDY(-ball.getDY());
        }
        
        // Move the paddle (simple AI - follow ball)
        int paddle_center = paddle.getX() + paddle.getWidth() / 2;
        int ball_x = ball.getX();
        if (paddle_center < ball_x) {
            paddle.move(2);  // Move right
        } else if (paddle_center > ball_x) {
            paddle.move(-2); // Move left
        }
        
        // Display simple game state
        std::cout << "Ball: (" << ball.getX() << ", " << ball.getY() << ")\n";
        std::cout << "Paddle: (" << paddle.getX() << ", " << paddle.getY() << ")\n";
        std::cout << "Brick: " << (brick.isAlive() ? "Alive" : "Destroyed") << "\n";
        std::cout << "Score: " << score.getScore() << "\n\n";
    }
}