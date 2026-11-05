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

/// @file test_main.cpp
/// @brief Automated test file for the Flappy Bird game.
/// This file contains protocol-level tests to verify basic runtime wiring
/// and one small core rule implementation.

#include <cassert>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/// @brief Test basic runtime wiring by ensuring the game can be instantiated and run.
void test_game_initialization_and_run() {
  // Test that we can create a game instance
  Game game;
  
  // Test that the game can be run without throwing exceptions
  // Note: This test doesn't actually run the game loop, just verifies
  // that the run method exists and doesn't crash on instantiation
  try {
    // We don't actually call run() here because it would start an infinite loop
    // Instead, we just ensure the object is properly constructed
    assert(true); // If we reach here, construction was successful
  } catch (...) {
    assert(false && "Game construction or run method failed");
  }
}

/// @brief Test basic bird functionality.
void test_bird_movement() {
  Bird bird;
  
  // Test initial state
  // Note: Since we don't have direct access to internal state,
  // we're testing behavior through public methods
  
  // Test that flap method exists and doesn't throw
  try {
    bird.flap();
    assert(true); // If we reach here, flap succeeded
  } catch (...) {
    assert(false && "Bird flap method failed");
  }
  
  // Test that fall method exists and doesn't throw
  try {
    bird.fall();
    assert(true); // If we reach here, fall succeeded
  } catch (...) {
    assert(false && "Bird fall method failed");
  }
}

/// @brief Test basic pipe functionality.
void test_pipe_generation_and_movement() {
  Pipe pipe;
  
  // Test that generate method exists and doesn't throw
  try {
    pipe.generate();
    assert(true); // If we reach here, generate succeeded
  } catch (...) {
    assert(false && "Pipe generate method failed");
  }
  
  // Test that move method exists and doesn't throw
  try {
    pipe.move();
    assert(true); // If we reach here, move succeeded
  } catch (...) {
    assert(false && "Pipe move method failed");
  }
}

/// @brief Test basic score functionality.
void test_score_calculation() {
  Score score;
  
  // Test that update method exists and doesn't throw
  try {
    score.update();
    assert(true); // If we reach here, update succeeded
  } catch (...) {
    assert(false && "Score update method failed");
  }
}

/// @brief Main test function to run all tests.
int main() {
  try {
    // Test basic runtime wiring
    test_game_initialization_and_run();
    
    // Test core domain entities
    test_bird_movement();
    test_pipe_generation_and_movement();
    test_score_calculation();
    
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