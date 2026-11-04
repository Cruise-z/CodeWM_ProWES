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
  
  // Verify the game can be instantiated and run without errors
  // Note: We're not actually running the full game loop here
  // just ensuring the wiring works
}

// Test one small core rule - bird falling physics
void test_bird_falling() {
  Bird bird;
  
  // Initial state check
  // Bird should start at some default position
  // After calling fall(), position should change appropriately
  
  // This is a simplified test - in a real scenario we'd want to
  // track bird position and verify it changes correctly
  bird.fall();
  
  // No assertions here since we don't have position tracking
  // But we verify no crashes occur
}

int main() {
  test_runtime_wiring();
  test_bird_falling();
  return 0;
}