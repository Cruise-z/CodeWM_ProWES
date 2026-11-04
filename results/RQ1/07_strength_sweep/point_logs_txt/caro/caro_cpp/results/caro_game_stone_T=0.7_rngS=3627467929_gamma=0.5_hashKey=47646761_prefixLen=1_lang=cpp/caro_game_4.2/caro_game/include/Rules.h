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

// Forward declarations to avoid circular dependency
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if the specified player has won the game
  // @param player: The player to check for a win
  // @return: true if the player has won, false otherwise
  bool check_win(const Player& player) const;

  // Check if the game is a draw (board full, no winner)
  // @return: true if the game is a draw, false otherwise
  bool check_draw() const;

 private:
  // Internal representation of the board state
  // Using a boolean array to track which positions are occupied
  bool board_[9];
};

#endif  // INCLUDE_RULES_H_