#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    void place_mark(int position);

private:
    // Player's marks storage (could be a vector or array)
    // For simplicity, we'll use a fixed-size array to represent the board
    // In a real implementation, this might be more complex
    static const int BOARD_SIZE = 9;
    bool marks[BOARD_SIZE];
};

#endif // PLAYER_H