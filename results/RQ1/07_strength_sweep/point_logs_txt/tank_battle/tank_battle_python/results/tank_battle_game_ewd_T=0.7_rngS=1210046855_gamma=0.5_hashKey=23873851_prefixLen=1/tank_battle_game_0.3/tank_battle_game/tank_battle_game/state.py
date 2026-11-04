"""
Game state update module for the tank battle game.

This module implements the State class which handles updating
the game state based on events and interactions.
"""

from typing import Optional


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values.
        """
        self.score = 0
        self.health = 100
        self.game_over = False
    
    def update(self) -> Optional[str]:
        """
        Update the game state based on recent events.
        
        Returns:
            A string describing the state update result or None if no update occurred
        """
        # In a real implementation, this would update scores, health,
        # check win/lose conditions, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
        return "state_updated"