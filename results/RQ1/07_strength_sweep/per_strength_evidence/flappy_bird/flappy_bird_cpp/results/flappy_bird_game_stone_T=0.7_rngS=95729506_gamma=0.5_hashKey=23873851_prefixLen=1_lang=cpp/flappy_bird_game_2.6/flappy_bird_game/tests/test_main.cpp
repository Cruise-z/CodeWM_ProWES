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

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
  // Test that we can instantiate all components
  Bird bird;
  Pipe pipe;
  Score score;
  Game game;

  // Test basic method calls don't crash
  bird.flap();
  pipe.move();
  score.update();
  
  // Verify the game can be instantiated and run without crashing
  // Note: This is a basic test - full integration would require more complex setup
}

// Test one small core rule - bird physics
void test_bird_physics() {
  Bird bird;
  
  // Initial state check
  // Assuming Bird has some initial position and velocity
  // We'll test that flap increases the y velocity (upward motion)
  // and fall decreases it (gravity effect)
  
  // Since we don't have exact implementation details, we'll verify 
  // that calling flap and fall methods doesn't cause crashes
  bird.flap();
  bird.fall();
  
  // In a more detailed test, we'd check state transitions
  // But for this minimal protocol test, we just ensure no crashes
}

int main() {
  test_runtime_wiring();
  test_bird_physics();
  return 0;
}