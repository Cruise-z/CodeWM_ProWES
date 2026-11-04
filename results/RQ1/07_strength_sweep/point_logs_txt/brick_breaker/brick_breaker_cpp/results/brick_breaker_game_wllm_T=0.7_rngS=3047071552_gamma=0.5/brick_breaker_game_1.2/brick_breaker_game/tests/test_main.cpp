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

/// @file tests/test_main.cpp
/// @brief Automated test file for the Pong game protocol.
/// This file contains tests for basic runtime wiring and one small core rule.

#include <cassert>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/// @brief Test basic runtime wiring by ensuring the game can be instantiated and run without exceptions.
void test_game_initialization() {
  try {
    Game game;
    // If we get here without exception, initialization is successful
    assert(true); // Placeholder assertion
  } catch (...) {
    assert(false && "Game initialization failed");
  }
}

/// @brief Test one small core rule: collision detection between ball and paddle.
void test_collision_detection() {
  Ball ball;
  Paddle paddle;
  Collision collision;

  // Set initial positions for testing
  ball.setPosition(100, 100);
  paddle.setPosition(100, 150);

  // Test collision detection
  bool collided = collision.detect(ball, paddle);
  
  // Since ball is below paddle, no collision expected
  assert(!collided && "Ball and paddle should not collide in this setup");

  // Move ball to be above paddle
  ball.setPosition(100, 140);
  collided = collision.detect(ball, paddle);
  
  // Now they should collide
  assert(collided && "Ball and paddle should collide when ball is above paddle");
}

/// @brief Test score updates
void test_score_update() {
  Score score;
  
  // Initial score should be zero
  assert(score.getPoints() == 0 && "Initial score should be zero");
  
  // Update score
  score.update(10);
  
  // Score should now be 10
  assert(score.getPoints() == 10 && "Score should be updated to 10");
}

/// @brief Main test function to run all tests.
int main() {
  try {
    test_game_initialization();
    test_collision_detection();
    test_score_update();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  } catch (...) {
    std::cerr << "Test failed with unknown exception" << std::endl;
    return 1;
  }
}