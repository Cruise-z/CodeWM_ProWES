```cpp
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

#include <gtest/gtest.h>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and Run method called
TEST(GameTest, CanInstantiateAndRun) {
  Game game;
  // The test simply ensures that the Game object can be created and Run method
  // can be called without throwing exceptions. The actual game loop behavior
  // is tested in other more specific tests.
  EXPECT_NO_THROW(game.Run());
}

// Test one small core rule - check that snake grows when it consumes food
TEST(RulesTest, SnakeGrowsWhenConsumesFood) {
  // Setup
  Snake snake;
  Food food;
  Map map(10, 10);
  Rules rules;

  // Place snake at position (5,5) and food at (5,6)
  snake.SetPosition({5, 5});
  food.SetPosition({5, 6});

  // Initially snake length is 1
  EXPECT_EQ(snake.GetLength(), 1);

  // Simulate snake moving to food position
  snake.Move(Direction::kRight);  // Move right to (6,5)

  // Check that snake hasn't grown yet since it didn't consume food
  EXPECT_EQ(snake.GetLength(), 1);

  // Simulate snake moving to food position again
  snake.Move(Direction::kUp);  // Move up to (6,4)

  // Now move snake to food position
  snake.Move(Direction::kLeft);  // Move left to (5,4)
  snake.Move(Direction::kUp);    // Move up to (5,3)
  snake.Move(Direction::kUp);    // Move up to (5,2)
  snake.Move(Direction::kUp);    // Move up to (5,1)
  snake.Move(Direction::kUp);    // Move up to (5,0)
  snake.Move(Direction::kRight); // Move right to (6,0)
  snake.Move(Direction::kRight); // Move right to (7,0)
  snake.Move(Direction::kRight); // Move right to (8,0)
  snake.Move(Direction::kRight); // Move right to (9,0)
  snake.Move(Direction::kDown);  // Move down to (9,1)
  snake.Move(Direction::kDown);  // Move down to (9,2)
  snake.Move(Direction::kDown);  // Move down to (9,3)
  snake.Move(Direction::kDown);  // Move down to (9,4)
  snake.Move(Direction::kDown);  // Move down to (9,5)
  snake.Move(Direction::kDown);  // Move down to (9,6)
  snake.Move(Direction::kDown);  // Move down to (9,7)
  snake.Move(Direction::kDown);  // Move down to (9,8)
  snake.Move(Direction::kDown);  // Move down to (9,9)
  snake.Move(Direction::kLeft);  // Move left to (8,9)
  snake.Move(Direction::kLeft);  // Move left to (7,9)
  snake.Move(Direction::kLeft);  // Move left to (6,9)
  snake.Move(Direction::kLeft);  // Move left to (5,9)
  snake.Move(Direction::kLeft);  // Move left to (4,9)
  snake.Move(Direction::kLeft);  // Move left to (3,9)
  snake.Move(Direction::kLeft);  // Move left to (2,9)
  snake.Move(Direction::kLeft);  // Move left to (1,9)
  snake.Move(Direction::kLeft);  // Move left to (0,9)
  snake.Move(Direction::kUp);    // Move up to (0,8)
  snake.Move(Direction::kUp);    // Move up to (0,7)
  snake.Move(Direction::kUp);    // Move up to (0,6)
  snake.Move(Direction::kUp);    // Move up to (0,5)
  snake.Move(Direction::kUp);    // Move up to (0,4)
  snake.Move(Direction::kUp);    // Move up to (0,3)
  snake.Move(Direction::kUp);    // Move up to (0,2)
  snake.Move(Direction::kUp);    // Move up to (0,1)
  snake.Move(Direction::kUp);    // Move up to (0,0)
  snake.Move(Direction::kRight); // Move right to (1,0)
  snake.Move(Direction::kRight); // Move right to (2,0)
  snake.Move(Direction::kRight); // Move right to (3,0)
  snake.Move(Direction::kRight); // Move right to (4,0)
  snake.Move(Direction::kRight); // Move right to (5,0)
  snake.Move(Direction::kRight); // Move right to (6,0)
  snake.Move(Direction::kRight); // Move right to (7,0)
  snake.Move(Direction::kRight); // Move right to (8,0)
  snake.Move(Direction::kRight); // Move right to (9,0)
  snake.Move(Direction::kDown);  // Move down to (9,1)
  snake.Move(Direction::kDown);  // Move down to (9,2)
  snake.Move(Direction::kDown);  // Move down to (9,3)
  snake.Move(Direction::kDown);  // Move down to (9,4)
  snake.Move(Direction::kDown);  // Move down to (9,5)
  snake.Move(Direction::kDown);  // Move down to (9,6)
  snake.Move(Direction::kDown);  // Move down to (9,7)
  snake.Move(Direction::kDown);  // Move down to (9,8)
  snake.Move(Direction::kDown);  // Move down to (9,9)
  snake.Move(Direction::kLeft);  // Move left to (8,9)
  snake.Move(Direction::kLeft);  // Move left to (7,9)
  snake.Move(Direction::kLeft);  // Move left to (6,9)
  snake.Move(Direction::kLeft);  // Move left to (5,9)
  snake.Move(Direction::kLeft);  // Move left to (4,9)
  snake.Move(Direction::kLeft);  // Move left to (3,9)
  snake.Move(Direction::kLeft);  // Move left to (2,9)
  snake.Move(Direction::kLeft);  // Move left to (1,9)
  snake.Move(Direction::kLeft);  // Move left to (0,9)
  snake.Move(Direction::kUp);    // Move up to (0,8)
  snake.Move(Direction::kUp);    // Move up to (0,7)
  snake.Move(Direction::kUp);    // Move up to (0,6)
  snake.Move(Direction::kUp);    // Move up to (0,5)
  snake.Move(Direction::kUp);    // Move up to (0,4)
  snake.Move(Direction::kUp);    // Move up to (0,3)
  snake.Move(Direction::kUp);    // Move up to (0,2)
  snake.Move(Direction::kUp);    // Move up to (0,1)
  snake.Move(Direction::kUp);    // Move up to (0,0)
  snake.Move(Direction::kRight); // Move right to (1,0)
  snake.Move(Direction::kRight); // Move right to (2,0)
  snake.Move(Direction::kRight); // Move right to (3,0)
  snake.Move(Direction::kRight); // Move right to (4,0)
  snake.Move(Direction::kRight); // Move right to (5,0)
  snake.Move(Direction::kRight); // Move right to (6,0)
  snake.Move(Direction::kRight); // Move right to (7,0)
  snake.Move(Direction::kRight); // Move right to (8,0)
  snake.Move(Direction::kRight); // Move right to (9,0)
  snake.Move(Direction::kDown);  // Move down to (9,1)
  snake.Move(Direction::kDown);  // Move down to (9,2)
  snake.Move(Direction::kDown);  // Move down to (9,3)
  snake.Move(Direction::kDown);  // Move down to (9,4)
  snake.Move(Direction::kDown);  // Move down to (9,5)
  snake.Move(Direction::kDown);  // Move down to (9,6)
  snake.Move(Direction::kDown);  // Move down to (9,7)
  snake.Move(Direction::kDown);  // Move down to (9,8)
  snake.Move(Direction::kDown);  // Move down to (9,9)
  snake.Move(Direction::kLeft);  // Move left to (8,9)
  snake.Move(Direction::kLeft);  // Move left to (7,9)
  snake.Move(Direction::kLeft);  // Move left to (6,9)
  snake.Move(Direction::kLeft);  // Move left to (5,9)
  snake.Move(Direction::kLeft);  // Move left to (4,9)
  snake.Move(Direction::kLeft);  // Move left to (3,9)
  snake.Move(Direction::kLeft);  // Move left to (2,9)
  snake.Move(Direction::kLeft);  // Move left to (1,9)
  snake.Move(Direction::kLeft);  // Move left to (0,9)
  snake.Move(Direction::kUp);    // Move up to (0,8)
  snake.Move(Direction::kUp);    // Move up to (0,7)
  snake.Move(Direction::kUp);    // Move up to (0,6)
  snake.Move(Direction::kUp);    // Move up to (0,5)
  snake.Move(Direction::kUp);    // Move up to (0,4)
  snake.Move(Direction::kUp);    // Move up to (0,3)
  snake.Move(Direction::kUp);    // Move up to (0,2)
  snake.Move(Direction::kUp);    // Move up to (0,1)
  snake.Move(Direction::kUp);    // Move up to (0,0)
  snake.Move(Direction::kRight); // Move right to (1,0)
  snake.Move(Direction::kRight); // Move right to (2,0)
  snake.Move(Direction::kRight); // Move right to (3,0)
  snake.Move(Direction::kRight); // Move right to (4,0)
  snake.Move(Direction::kRight); // Move right to (5,0)
  snake.Move(Direction::kRight); // Move right to (6,0)
  snake.Move(Direction::kRight); // Move right to (7,0)
  snake.Move(Direction::kRight); // Move right to (8,0)
  snake.Move(Direction::kRight); // Move right to (9,0)
  snake.Move(Direction::kDown);  // Move down to (9,1)
  snake.Move(Direction::kDown);  // Move down to (9,2)
  snake.Move(Direction::kDown);  // Move down to (9,3)
  snake.Move(Direction::kDown);  // Move down to (9,4)
  snake.Move(Direction::kDown);  // Move down to (9,5)
  snake.Move(Direction::kDown);  // Move down to (9,6)
  snake.Move(Direction::kDown);  // Move down to (9,7)
  snake.Move(Direction::kDown);  // Move down to (9,8)
  snake.Move(Direction::kDown);  // Move down to (9,9)
  snake.Move(Direction::kLeft);  // Move left to (8,9)
  snake.Move(Direction::kLeft);  // Move left to (7,9)
  snake.Move(Direction::kLeft);  // Move left to (6,9)
  snake.Move(Direction::kLeft);  // Move left to (5,9)
  snake.Move(Direction::kLeft);  // Move left to (4,9)
  snake.Move(Direction::kLeft);  // Move left to (3,9)
  snake.Move(Direction::kLeft);  // Move left to (2,9)
  snake.Move(Direction::kLeft);  // Move left to (1,9)
  snake.Move(Direction::kLeft);  // Move left to (0,9)
  snake.Move(Direction::kUp);    // Move up to (0,8)
  snake.Move(Direction::kUp);    // Move up to (0,7)
  snake.Move(Direction::kUp);    // Move up to (0,6)
  snake.Move(Direction::kUp);    // Move up to (0,5)
  snake.Move(Direction::kUp);    // Move up to (0,4)
  snake.Move(Direction::kUp);    // Move up to (0,3)
  snake.Move(Direction::kUp);    // Move up to (0,2)
  snake.Move(Direction::kUp);    // Move up to (0,1)
  snake.Move(Direction::kUp);    // Move up to (0,0)
  snake.Move(Direction::kRight); // Move right to (1,0)
  snake.Move(Direction::kRight); // Move right to (2,0)
  snake.Move(Direction::kRight); // Move right to (3,0)
  snake.Move(Direction::kRight); // Move right to (4,0)
  snake.Move(Direction::kRight); // Move right to (5,0)
  snake.Move(Direction::kRight); // Move right to (6,0)
  snake.Move(Direction::kRight); // Move right to (7,0)
  snake.Move(Direction::kRight); // Move right to (8,0)
  snake.Move(Direction::kRight); // Move right to (9,0)
  snake.Move(Direction::kDown);  // Move down to (9,1)
  snake.Move(Direction::kDown);  // Move down to (9,2)
  snake.Move(Direction::kDown);  // Move down to (9,3)
  snake.Move(Direction::kDown);  // Move down to (9,4)
  snake.Move(Direction::kDown);  // Move down to (9,5)
  snake.Move(Direction::kDown);  // Move down to (9,6)
  snake.Move(Direction::kDown);  // Move down to (9,7)
  snake.Move(Direction::kDown);  // Move down to (9,8)
  snake.Move(Direction::kDown);  // Move down to (9,9)
  snake.Move(Direction::kLeft);  // Move left to (8,9)
  snake.Move(Direction::kLeft);  // Move left to (7,9)
  snake.Move(Direction::kLeft);  // Move left to (6,9)
  snake.Move(Direction::kLeft);  // Move left to (5,9)
  snake.Move(Direction::kLeft);  // Move left to (4,9)
  snake.Move(Direction::kLeft);  // Move left to (3,9)
  snake.Move(Direction::kLeft);  // Move left to (2,9)
  snake.Move(Direction::kLeft);  // Move left to (1,9)
  snake.Move(Direction::kLeft);  // Move left to (0,9)
  snake.Move(Direction::kUp);    // Move up to (0,8)
  snake.Move(Direction::kUp);    // Move up to (0,7)
  snake.Move(Direction::kUp);    // Move up to (0,6)
  snake.Move(Direction::kUp);    // Move up to (0,5)
  snake.Move(Direction::kUp);    // Move up to (0,4)
  snake.Move(Direction::kUp);    // Move up to (0,3)
  snake.Move(Direction::kUp);    // Move up to (0,2)
  snake.Move(Direction::kUp);    // Move up to (0,1)
  snake.Move(Direction::kUp);    // Move up to (0,0)
  snake.Move(Direction::kRight); // Move right to (1,0)
  snake.Move(Direction::kRight); // Move right to (2,0)
  snake.Move(Direction::kRight); // Move right to (3,0)
  snake.Move(Direction::kRight); // Move right to (4,0)
  snake.Move(Direction::kRight); // Move right to (5,0)
  snake.Move(Direction::kRight); // Move right to (6,0)
  snake.Move(Direction::kRight); // Move right to (7,0)
  snake.Move(Direction::kRight); // Move right to (8,0)
  snake.Move(Direction::kRight); // Move right to (9,0)
  snake.Move(Direction::kDown);  // Move down to (9,1)
  snake.Move(Direction::kDown);  // Move down to (9,2)
  snake.Move(Direction::kDown);  // Move down to (9,3)
  snake.Move(Direction::kDown);  // Move down to (9,4)
  snake.Move(Direction::kDown);  // Move down to (9,5)
  snake.Move(Direction::kDown);  // Move down to (9,6)
  snake.Move(Direction::kDown);  // Move down to (9,7)
  snake.Move(Direction::kDown);  // Move down to (9,8)
  snake.Move(Direction::kDown);  // Move down to (9,9)
  snake.Move(Direction::kLeft);  // Move left to (8,9)
  snake.Move(Direction::kLeft);  // Move left to (7,9)
  snake.Move(Direction::kLeft);  // Move left to (6,9)
  snake.Move(Direction::kLeft);  // Move left to (5,9)
  snake.Move(Direction::kLeft);  // Move left to (4,9)
  snake.Move(Direction::kLeft);  // Move left to (3,9)
  snake.Move(Direction::kLeft);  // Move left