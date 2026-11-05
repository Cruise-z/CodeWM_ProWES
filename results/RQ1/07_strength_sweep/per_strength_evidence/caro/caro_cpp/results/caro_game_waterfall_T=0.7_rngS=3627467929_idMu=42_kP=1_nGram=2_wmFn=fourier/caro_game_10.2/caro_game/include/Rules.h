#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if the specified player has won the game
    // Returns true if the player has won, false otherwise
    bool check_win(const std::vector<int>& board, int player_id) const;
    
    // Check if the game is a draw (board is full and no winner)
    // Returns true if the game is a draw, false otherwise
    bool is_draw(const std::vector<int>& board) const;
    
    // Check if a position on the board is valid (within bounds and empty)
    // Returns true if the position is valid, false otherwise
    bool is_valid_position(const std::vector<int>& board, int position) const;
};

#endif // RULES_H