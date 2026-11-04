#ifndef RULES_H
#define RULES_H

class Rules {
public:
    // Default constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winner
    // Returns true if there is a winning condition, false otherwise
    bool check_win() const;
    
    // Check if the game is a draw
    // Returns true if the board is full and no winner, false otherwise
    bool check_draw() const;
    
    // Reset the game state
    void reset();
};

#endif // RULES_H