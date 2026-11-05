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

// Forward declaration to avoid circular dependency
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner
  // @return true if there is a winner, false otherwise
  bool check_win() const;
  
  // Check if the game is a draw
  // @return true if the game is a draw, false otherwise
  bool check_draw() const;
  
  // Reset the game state
  void reset();
  
  // Place a mark for the given player at the specified position
  // @param player: the player placing the mark
  // @param position: the position where the mark should be placed (0-8)
  void place_mark(const Player& player, int position);

 private:
  // 3x3 game board represented as a flat array
  // 0 = empty, 1 = player1, 2 = player2
  int board_[9];
  
  // Current player (1 or 2)
  int current_player_;
  
  // Number of moves played
  int move_count_;
};

#endif  // INCLUDE_RULES_H_