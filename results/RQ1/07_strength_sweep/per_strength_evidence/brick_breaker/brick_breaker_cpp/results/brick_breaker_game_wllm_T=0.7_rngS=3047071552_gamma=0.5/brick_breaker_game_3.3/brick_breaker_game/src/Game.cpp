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

/// @brief Constructs a new Game instance
Game::Game() {}

/// @brief Runs the main game loop
void Game::run() {
  // Initialize game objects
  ball_.setPosition({400, 300});  // Center the ball
  ball_.setVelocity({2, 2});      // Set initial velocity
  
  paddle_.setPosition({350, 550}); // Position paddle at bottom
  
  brick_.setPosition({200, 100});  // Position brick at top
  
  // Simple game loop
  // In a real implementation, this would be more complex
  // and handle input, timing, rendering, etc.
  while (true) {
    // Move the ball
    ball_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
      // Reverse vertical direction on paddle hit
      auto velocity = ball_.getVelocity();
      ball_.setVelocity({velocity.first, -velocity.second});
      
      // Update score
      score_.update(10);
    }
    
    if (collision_.detect(ball_, brick_)) {
      // Destroy brick on hit
      brick_.destroy();
      
      // Reverse vertical direction on brick hit
      auto velocity = ball_.getVelocity();
      ball_.setVelocity({velocity.first, -velocity.second});
      
      // Update score
      score_.update(50);
    }
    
    // Break condition for demo purposes
    // In a full implementation, this would check game state
    break;
  }
}