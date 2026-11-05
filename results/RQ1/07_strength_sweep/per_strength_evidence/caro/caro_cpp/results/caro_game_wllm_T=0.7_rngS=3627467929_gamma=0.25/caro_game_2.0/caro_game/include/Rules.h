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

  // Check if there is a winner in the current game state
  // Returns:
  //   true if there is a winner, false otherwise
  bool check_win() const;
  
  // Check if the game is a draw
  // Returns:
  //   true if the game is a draw, false otherwise
  bool check_draw() const;
  
  // Get the current game state
  // Returns:
  //   0 if the game is ongoing, 1 if player 1 wins, 2 if player 2 wins, -1 if draw
  int get_game_state() const;
  
  // Reset the game state
  void reset_game();
  
  // Set the game state
  // Parameters:
  //   state: the new game state (0 = ongoing, 1 = player 1 wins, 2 = player 2 wins, -1 = draw)
  void set_game_state(int state);
  
  // Place a mark for a player at the specified position
  // Parameters:
  //   player: the player placing the mark (1 or 2)
  //   position: the position where the mark should be placed (1-9)
  // Returns:
  //   true if the mark was placed successfully, false otherwise
  bool place_mark(int player, int position);
  
  // Check if a position is valid (between 1 and 9)
  // Parameters:
  //   position: the position to validate
  // Returns:
  //   true if the position is valid, false otherwise
  bool is_valid_position(int position) const;
  
  // Check if a position is already occupied
  // Parameters:
  //   position: the position to check
  // Returns:
  //   true if the position is occupied, false otherwise
  bool is_position_occupied(int position) const;

 private:
  // Game board state (positions 1-9)
  // 0 = empty, 1 = player 1, 2 = player 2
  int board_[9];
  
  // Current game state
  // 0 = ongoing, 1 = player 1 wins, 2 = player 2 wins, -1 = draw
  int game_state_;
};

#endif  // INCLUDE_RULES_H_