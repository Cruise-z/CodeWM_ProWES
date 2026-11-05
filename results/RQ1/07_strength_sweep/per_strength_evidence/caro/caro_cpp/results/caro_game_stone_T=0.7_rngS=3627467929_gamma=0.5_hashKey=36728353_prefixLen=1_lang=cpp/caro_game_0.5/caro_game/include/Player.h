#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependency
class Rules;

class Player {
public:
    // Place a mark at the specified position
    void place_mark(int position);
    
    // Get the player's marks (for testing purposes)
    const std::vector<int>& get_marks() const;
    
private:
    // Store the positions where the player has placed marks
    std::vector<int> marks_;
};

#endif // PLAYER_H