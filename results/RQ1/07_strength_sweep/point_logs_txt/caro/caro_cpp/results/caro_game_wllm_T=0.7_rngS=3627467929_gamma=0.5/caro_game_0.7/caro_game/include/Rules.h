#ifndef RULES_H
#define RULES_H

#include <vector>
#include <cstdint>

class Rules {
private:
    // 3x3 board represented as a vector of integers
    // 0 = empty, 1 = player1, 2 = player2
    std::vector<std::vector<int>> board_;

public:
    Rules();
    ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if there's a winner
    bool check_win() const;
    
    // Check if the game is a draw
    bool check_draw() const;
    
    // Make a move at the specified position for the specified player
    // Returns true if the move was valid, false otherwise
    bool make_move(int position, int player_id);
    
    // Get the current state of the board
    const std::vector<std::vector<int>>& get_board() const;
    
    // Reset the board to initial state
    void reset_board();
};

#endif // RULES_H