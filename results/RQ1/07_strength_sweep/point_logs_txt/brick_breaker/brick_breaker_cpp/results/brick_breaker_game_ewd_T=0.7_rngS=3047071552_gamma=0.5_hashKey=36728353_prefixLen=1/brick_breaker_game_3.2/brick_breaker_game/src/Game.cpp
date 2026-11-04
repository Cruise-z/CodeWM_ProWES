#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game()
    : ball(new Ball()),
      paddle(new Paddle()),
      brick(new Brick()),
      collision(new Collision()),
      score(new Score()) {}

Game::~Game() {
    delete ball;
    delete paddle;
    delete brick;
    delete collision;
    delete score;
}

void Game::run() {
    // Basic game loop
    while (true) {
        // Move ball
        ball->move();
        
        // Move paddle (in a real game this would be controlled by user input)
        paddle->move();
        
        // Check for collisions
        if (collision->detect(*ball, *paddle)) {
            // Handle paddle collision
            // In a real implementation, this might change ball direction
        }
        
        if (collision->detect(*ball, *brick)) {
            // Handle brick collision
            brick->destroy();
            score->update(10);
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced by proper game state checking
        break;
    }
}