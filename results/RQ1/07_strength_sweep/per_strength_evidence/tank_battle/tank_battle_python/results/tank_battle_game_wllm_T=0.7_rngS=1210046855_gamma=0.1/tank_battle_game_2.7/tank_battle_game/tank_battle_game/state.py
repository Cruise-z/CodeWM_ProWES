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
        
        This method handles state changes such as scoring, life loss,
        level progression, and game end conditions.
        """
        # Increment score when a collision occurs
        self.score += 10
        
        # Decrease lives when projectile hits tank
        self.lives -= 1
        
        # Check if game over condition is met
        if self.lives <= 0:
            self.game_over = True
            self.won = False
        elif self.score >= 100:  # Simple win condition
            self.game_over = True
            self.won = True
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary representing the current game state.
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
        
        This method is useful for restarting the game.
        """
        self.score = 0
        self.lives = 3
        self.level = 1
        self.game_over = False
        self.won = False