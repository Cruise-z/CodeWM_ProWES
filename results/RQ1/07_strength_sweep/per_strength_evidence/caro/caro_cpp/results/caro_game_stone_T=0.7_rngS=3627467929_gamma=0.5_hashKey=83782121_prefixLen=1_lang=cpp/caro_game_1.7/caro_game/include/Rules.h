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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner in the current game state
  // Returns true if there is a win condition met, false otherwise
  bool check_win() const;

 private:
  // Internal representation of the game board
  // Using a simple array to represent positions 0-8
  // 0 represents empty, 1 represents player1's mark, 2 represents player2's mark
  int board_[9] = {0};
};

#endif  // INCLUDE_RULES_H_