#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(false) {}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

std::string Game::run() {
    // Initialize game state
    is_running_ = true;
    
    // Main game loop
    while (is_running_) {
        // Move ball
        std::string ball_move_result = ball_->move();
        
        // Move paddle (in a real implementation, this would be based on user input)
        std::string paddle_move_result = paddle_->move(0);
        
        // Check collisions
        std::string collision_result = collision_->detect_ball_paddle_collision(*ball_, *paddle_);
        
        // Check brick collision
        std::string brick_collision_result = collision_->detect_ball_brick_collision(*ball_, *brick_);
        
        // Check wall collision
        std::string wall_collision_result = collision_->detect_ball_wall_collision(*ball_);
        
        // Update score if needed
        if (brick_collision_result.find("destroyed") != std::string::npos) {
            score_->update(10);
        }
        
        // Break condition for demo purposes
        // In a real game, this would be based on game rules
        if (wall_collision_result.find("wall") != std::string::npos) {
            is_running_ = false;
        }
        
        // For demonstration, break after one iteration
        is_running_ = false;
    }
    
    return "Game ended successfully";
}