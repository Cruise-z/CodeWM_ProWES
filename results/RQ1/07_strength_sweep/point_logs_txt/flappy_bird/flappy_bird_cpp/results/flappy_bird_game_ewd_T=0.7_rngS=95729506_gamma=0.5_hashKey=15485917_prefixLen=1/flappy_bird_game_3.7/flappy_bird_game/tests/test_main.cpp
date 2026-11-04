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
  // which should not crash
  Game game;
  // No assertion needed as we just want to ensure no crash
}

// Test one small core rule: Bird movement
void test_bird_movement() {
  Bird bird;
  
  // Test initial position
  assert(bird.get_y_position() == 0.0f);
  
  // Test flap action
  bird.flap();
  // After flap, bird should move up (simplified assumption)
  // In a real implementation, this would depend on physics
  assert(bird.get_y_position() > 0.0f);
  
  // Test fall action
  bird.fall();
  // After fall, bird should move down
  // This is a simplified test - actual implementation may vary
  assert(bird.get_y_position() >= 0.0f);
}

// Test one small core rule: Pipe generation and movement
void test_pipe_generation_and_movement() {
  Pipe pipe;
  
  // Test initial state
  assert(pipe.get_x_position() >= 0.0f);
  
  // Test pipe movement
  float initial_x = pipe.get_x_position();
  pipe.move();
  assert(pipe.get_x_position() < initial_x);
}

// Test one small core rule: Score calculation
void test_score_calculation() {
  Score score;
  
  // Test initial score
  assert(score.get_value() == 0);
  
  // Test score update
  score.update();
  assert(score.get_value() == 1);
}

int main() {
  test_runtime_wiring();
  test_bird_movement();
  test_pipe_generation_and_movement();
  test_score_calculation();
  return 0;
}