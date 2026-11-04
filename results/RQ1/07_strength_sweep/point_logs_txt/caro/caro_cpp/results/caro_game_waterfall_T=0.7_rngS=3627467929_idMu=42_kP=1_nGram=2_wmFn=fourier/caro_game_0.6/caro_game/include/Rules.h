#ifndef RULES_H
#define RULES_H

#include <vector>
#include <array>

class Rules {
private:
    // 3x3 board represented as a vector of vectors
    std::vector<std::vector<char>> board;
    
    // Track the current player ('X' or 'O')
    char current_player;

public:
    Rules();
    ~Rules() = default;
    
    // Initialize the board
    void initialize_board();
    
    // Check if a move is valid
    bool is_valid_move(int position) const;
    
    // Place a mark on the board
    bool place_mark(int position, char mark);
    
    // Check if the current player has won
    bool check_win() const;
    
    // Check if the game is a draw
    bool check_draw() const;
    
    // Switch the current player
    void switch_player();
    
    // Get the current player
    char get_current_player() const;
    
    // Get the board state
    const std::vector<std::vector<char>>& get_board() const;
};

#endif // RULES_H