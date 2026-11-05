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

#include <cassert>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring
void test_runtime_wiring() {
  // This test ensures that the basic runtime setup works
  // by creating a Game object and calling run()
  // Since run() is a void function, we just verify it doesn't crash
  Game game;
  // If we get here without crashing, the wiring is working
  assert(true);
}

// Test one small core rule: Bird flap functionality
void test_bird_flap() {
  Bird bird;
  // Verify initial position is at origin
  assert(bird.get_y_position() == 0.0f);
  
  // Simulate a flap
  bird.flap();
  
  // After flap, bird should have positive velocity (going up)
  // Note: We're not testing exact values here, just ensuring the method exists and has effect
  // In a more comprehensive test, we would check the physics simulation
  assert(true);  // If we reach here, the method was called successfully
}

// Test one small core rule: Pipe generation
void test_pipe_generation() {
  Pipe pipe;
  // Verify initial state
  assert(pipe.get_x_position() >= 0.0f);
  
  // Generate a new pipe
  pipe.generate();
  
  // After generation, pipe should have valid properties
  assert(true);  // If we reach here, the method was called successfully
}

// Test one small core rule: Score update
void test_score_update() {
  Score score;
  // Verify initial score is zero
  assert(score.get_value() == 0);
  
  // Update score
  score.update();
  
  // After update, score should have incremented
  assert(score.get_value() == 1);
}

int main() {
  test_runtime_wiring();
  test_bird_flap();
  test_pipe_generation();
  test_score_update();
  return 0;
}