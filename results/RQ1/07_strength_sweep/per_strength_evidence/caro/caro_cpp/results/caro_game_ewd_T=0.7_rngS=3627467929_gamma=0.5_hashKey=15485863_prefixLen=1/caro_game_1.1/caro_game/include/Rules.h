#ifndef RULES_H
#define RULES_H

#include <vector>

class Rules {
private:
    // 3x3 board represented as a vector of 9 elements
    // Each element can be 0 (empty), 1 (player1), or 2 (player2)
    std::vector<int> board;

public:
    Rules();
    ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there's a winner on the board
     * @return true if there's a winner, false otherwise
     */
    bool check_win() const;
    
    /**
     * Check if the board is full (tie condition)
     * @return true if the board is full, false otherwise
     */
    bool is_board_full() const;
    
    /**
     * Get the current state of a specific position on the board
     * @param position The position (0-8) to check
     * @return 0 if empty, 1 if player1, 2 if player2
     */
    int get_position_state(int position) const;
    
    /**
     * Place a mark at the specified position
     * @param position The position where the mark should be placed (0-8)
     * @param player_id The player ID (1 or 2) placing the mark
     * @return true if the mark was placed successfully, false otherwise
     */
    bool place_mark(int position, int player_id);
};

#endif // RULES_H