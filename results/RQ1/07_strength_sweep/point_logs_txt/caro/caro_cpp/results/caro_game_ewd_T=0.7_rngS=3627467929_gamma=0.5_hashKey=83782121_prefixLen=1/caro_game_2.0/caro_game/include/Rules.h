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

// Forward declarations to avoid including unnecessary headers
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner
  // Returns: true if there is a winner, false otherwise
  bool check_win() const;
  
  // Check if the game is a draw
  // Returns: true if the game is a draw, false otherwise
  bool check_draw() const;
  
  // Reset the game state
  void reset_game();
  
  // Set the current player
  // Parameter: player - reference to the current player
  void set_current_player(const Player& player);
  
  // Get the current player
  // Returns: reference to the current player
  const Player& get_current_player() const;
  
  // Place a mark at the specified position
  // Parameter: position - the position where the mark should be placed (0-8)
  // Parameter: player - reference to the player placing the mark
  // Returns: true if the mark was placed successfully, false otherwise
  bool place_mark(int position, const Player& player);

 private:
  // Board state represented as an array of 9 positions
  // Each position can be 0 (empty), 1 (player1), or 2 (player2)
  int board_[9];
  
  // Current player (1 or 2)
  int current_player_;
};

#endif  // INCLUDE_RULES_H_