/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick()),
               collision_(new Collision()), score_(new Score()) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop that:
 * - Updates game objects
 * - Checks for collisions
 * - Updates the score
 * - Handles game state transitions
 * 
 * @return int Exit code of the game
 */
int Game::run() {
    // Initialize game components
    ball_->setPosition(400, 300);
    ball_->setVelocity(2, 2);
    paddle_->setPosition(50, 270);
    brick_->setPosition(300, 100);
    
    const int screenWidth = 800;
    const int screenHeight = 600;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 frames
        // Move game objects
        ball_->move();
        paddle_->moveDown();  // Simple movement for demo
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, screenWidth, screenHeight)) {
            // Handle wall collision
            if (ball_->getY() <= 0 || ball_->getY() >= screenHeight - 10) {
                ball_->reverseY();
            }
            if (ball_->getX() <= 0 || ball_->getX() >= screenWidth - 10) {
                ball_->reverseX();
            }
        }
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseX();
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            score_->update(10);
            ball_->reverseY();
        }
    }
    
    std::cout << "Final score: " << score_->getScore() << std::endl;
    return 0;
}