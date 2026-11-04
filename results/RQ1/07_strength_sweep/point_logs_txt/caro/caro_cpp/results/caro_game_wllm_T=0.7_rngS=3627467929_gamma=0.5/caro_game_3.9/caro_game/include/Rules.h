#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules();
    ~Rules();
    
    // Check if there is a winner on the board
    bool check_win() const;
    
    // Check if the game is a draw
    bool check_draw() const;
    
    // Reset the game state
    void reset();
};

#endif // RULES_H