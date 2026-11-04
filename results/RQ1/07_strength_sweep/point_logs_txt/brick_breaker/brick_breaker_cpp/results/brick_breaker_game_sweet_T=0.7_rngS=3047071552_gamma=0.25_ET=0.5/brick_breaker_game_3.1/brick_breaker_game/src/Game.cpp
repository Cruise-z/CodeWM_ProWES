#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game()
    : ball(100.0f, 100.0f, 2.0f, 2.0f),
      paddle(10.0f, 100.0f),
      brick(200.0f, 100.0f),
      collision(),
      score() {}

int Game::run() {
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        ball.move();
        
        // Simple collision detection with paddle
        if (collision.detect(ball, paddle)) {
            ball.reverseDX();
        }
        
        // Simple collision detection with brick
        if (!brick.isDestroyed() && collision.detect(ball, brick)) {
            brick.destroy();
            score.update(10);
            ball.reverseDY();
        }
        
        // Simple collision detection with walls
        if (collision.detectWallCollision(ball, 600.0f)) {
            ball.reverseDY();
        }
        
        // Print game state for debugging
        std::cout << "Ball position: (" << ball.getX() << ", " << ball.getY() << ")\n";
        std::cout << "Score: " << score.getScore() << "\n";
        std::cout << "Brick destroyed: " << (brick.isDestroyed() ? "yes" : "no") << "\n\n";
    }
    
    return 0;
}