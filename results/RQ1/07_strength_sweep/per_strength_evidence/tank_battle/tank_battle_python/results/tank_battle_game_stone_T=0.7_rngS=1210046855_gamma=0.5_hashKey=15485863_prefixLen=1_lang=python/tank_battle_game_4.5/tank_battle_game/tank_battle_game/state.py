"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on game events and object interactions.
"""

class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the game state with default values.
        """
        self.score: int = 0
        self.health: int = 100
        self.game_over: bool = False
        self.round_number: int = 1
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method should be called regularly to maintain the game state
        and handle transitions between different game states.
        """
        # Example state updates - in a real game this would be more complex
        # and would depend on game events and object interactions
        
        # Simple example: decrease health if game over condition is met
        if self.health <= 0:
            self.game_over = True
        
        # Example: increment round number (this could be triggered by events)
        # For now, we'll just increment it each time update is called
        # In practice, this would be updated based on game progression
        self.round_number += 1