#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball(400, 300, 3, 3)),
               paddle_(new Paddle(350, 550, 100, 20)),
               brick_(new Brick(200, 100, 50, 20)),
               collision_(new Collision()),
               score_(new Score()) {}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Run method implementation
int Game::run() {
    std::cout << "Starting Pong game...\n";
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_->move();
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical direction
            ball_->set_dy(-ball_->get_dy());
            
            // Update score
            score_->update(10);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy brick
            brick_->destroy();
            
            // Reverse ball's vertical direction
            ball_->set_dy(-ball_->get_dy());
            
            // Update score
            score_->update(50);
        }
        
        // Print game state
        std::cout << "Ball at (" << ball_->get_x() << ", " << ball_->get_y() 
                  << "), Score: " << score_->get_points() << std::endl;
    }
    
    std::cout << "Game over! Final score: " << score_->get_points() << std::endl;
    return 0;
}