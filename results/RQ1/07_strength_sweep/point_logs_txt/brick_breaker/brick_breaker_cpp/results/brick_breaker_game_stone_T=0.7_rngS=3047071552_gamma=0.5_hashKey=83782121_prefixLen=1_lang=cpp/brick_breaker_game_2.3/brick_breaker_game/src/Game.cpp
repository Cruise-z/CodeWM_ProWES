#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

void Game::run() {
    // Initialize game objects
    ball_.move();
    paddle_.move_right();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        // Reverse ball direction when hitting paddle
        ball_.set_dy(-ball_.get_dy());
        score_.update(10); // Award points for hitting paddle
    }
    
    if (collision_.detect(ball_, brick_)) {
        // Destroy brick and update score when ball hits it
        brick_.destroy();
        score_.update(50); // Award more points for breaking brick
    }
    
    // Move ball and paddle for next frame
    ball_.move();
    paddle_.move_left();
}