"""
Game state update module for the tank battle game.

This module implements the game state management logic.
"""

from typing import Dict, Any


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.lives: int = 3
        self.level: int = 1
        self.game_over: bool = False
        self.won: bool = False
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method modifies the game state variables such as score,
        lives, level, and game status based on game events like collisions.
        """
        # Increment score when a collision occurs
        self.score += 10
        
        # Decrease lives when a collision occurs
        self.lives -= 1
        
        # Check if game is over
        if self.lives <= 0:
            self.game_over = True
        else:
            # Check if player has won (example condition)
            if self.score >= 100:
                self.won = True
                self.game_over = True
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing all game state variables.
        """
        return {
            "score": self.score,
            "lives": self.lives,
            "level": self.level,
            "game_over": self.game_over,
            "won": self.won
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values
        to start a new game.
        """
        self.score = 0
        self.lives = 3
        self.level = 1
        self.game_over = False
        self.won = False