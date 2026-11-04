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
    // Board state storage - 3x3 grid represented as array
    // 0 = empty, 1 = player1, 2 = player2
    int board_[3][3];
    
    // Initialize the board to empty state
    void initialize_board();
};

#endif // RULES_H