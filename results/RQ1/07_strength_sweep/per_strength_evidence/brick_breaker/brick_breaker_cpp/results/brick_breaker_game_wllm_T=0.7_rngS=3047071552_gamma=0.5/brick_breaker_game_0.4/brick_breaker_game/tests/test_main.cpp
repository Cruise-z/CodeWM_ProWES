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
/// This file tests basic runtime wiring and one small core rule.

#include <cassert>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/// @brief Test basic runtime wiring by creating objects and calling methods.
void test_runtime_wiring() {
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create other core objects
  Ball ball;
  Paddle paddle;
  Brick brick;
  Collision collision;
  Score score;
  
  // Verify that objects can be constructed without throwing exceptions
  assert(true); // If we reach here, construction was successful
}

/// @brief Test one small core rule: collision detection between ball and paddle.
void test_collision_rule() {
  // Create objects for testing
  Ball ball;
  Paddle paddle;
  Collision collision;
  
  // Set up initial positions for testing
  ball.setPosition(100, 100);
  paddle.setPosition(100, 150);
  
  // Test collision detection
  bool collided = collision.detect(ball, paddle);
  
  // Since ball is at (100,100) and paddle at (100,150), they should not collide
  assert(collided == false);
  
  // Move paddle closer to ball
  paddle.setPosition(100, 110);
  
  // Now they should collide
  collided = collision.detect(ball, paddle);
  assert(collided == true);
}

/// @brief Main test function to run all tests.
int main() {
  try {
    // Run runtime wiring test
    test_runtime_wiring();
    
    // Run core rule test
    test_collision_rule();
    
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with error: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}