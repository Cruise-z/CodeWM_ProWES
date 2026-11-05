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
  // Returns true if there is a winner, false otherwise
  bool check_win() const;
  
  // Check if the game is a draw (board full with no winner)
  // Returns true if the game is a draw, false otherwise
  bool check_draw() const;
  
  // Place a mark for the specified player at the given position
  // Args:
  //   player: The player placing the mark
  //   position: The position where the mark should be placed (0-8 for a 3x3 board)
  void place_mark(const Player& player, int position);
  
  // Get the current game state (board configuration)
  // Returns a reference to the internal board representation
  const int* get_board() const;
  
  // Reset the game board to initial empty state
  void reset_board();

 private:
  // Internal representation of the game board
  // 0 represents empty, 1 represents player1, 2 represents player2
  int board_[9];
  
  // Current player turn (1 for player1, 2 for player2)
  int current_player_;
};

#endif  // INCLUDE_RULES_H_