#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winner on the board
    // Returns true if a player has won, false otherwise
    bool check_win() const;

private:
    // Board state storage - could be extended to support different board sizes
    // For simplicity, we'll assume a 3x3 board with positions 0-8
    // 0 = empty, 1 = player1 mark, 2 = player2 mark
    int board_[9];
    
    // Initialize the board to empty state
    void initialize_board();
};

#endif // RULES_H