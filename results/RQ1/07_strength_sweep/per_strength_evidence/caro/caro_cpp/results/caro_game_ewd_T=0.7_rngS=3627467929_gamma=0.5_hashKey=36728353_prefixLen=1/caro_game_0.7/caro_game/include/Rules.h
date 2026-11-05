#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules();
    ~Rules();
    
    bool check_win() const;
    
private:
    // Board state tracking
    // Using a simple array to track positions marked by players
    // Assuming a 3x3 board, positions 0-8
    // 0 = empty, 1 = player1 mark, 2 = player2 mark
    int board_[9] = {0}; // Initialize all positions as empty
    
    // Helper method to check if a player has won
    bool check_line(int a, int b, int c) const;
};

#endif // RULES_H