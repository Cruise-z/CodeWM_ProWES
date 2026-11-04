"""
Game state update module for the tank battle game.

This module implements the game state management logic,
including updating the game state based on events like collisions.
"""

from typing import Optional


class State:
    """Manages the game state updates."""
    
    def __init__(self) -> None:
        """Initialize the game state."""
        self.score: int = 0
        self.lives: int = 3
        self.game_over: bool = False
    
    def update(self) -> None:
        """Update the game state.
        
        This method handles state changes that occur during the game,
        such as scoring points or reducing lives when collisions happen.
        """
        # In a more complex implementation, this could handle various game events
        # For now, we'll simply increase the score
        self.score += 10
        
        # Example: reduce lives when collision occurs
        # This is just a basic example - in a real game this would be more complex
        if self.lives > 0:
            self.lives -= 1
        
        # Check if game over condition is met
        if self.lives <= 0:
            self.game_over = True