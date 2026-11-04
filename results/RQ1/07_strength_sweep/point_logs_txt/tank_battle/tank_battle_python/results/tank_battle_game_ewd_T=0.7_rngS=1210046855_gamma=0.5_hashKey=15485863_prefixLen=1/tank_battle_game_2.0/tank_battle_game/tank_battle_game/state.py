"""
Game state management module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default values for game state variables.
        """
        self.score = 0
        self.round_number = 1
        self.game_over = False
        self.winner = None
    
    def update(self) -> Optional[bool]:
        """
        Update the game state based on current conditions.
        
        This method should be called regularly to maintain the game state
        and handle transitions between different game phases.
        
        Returns:
            True if the state was updated successfully, None otherwise
        """
        # Example state update logic
        # In a more complex implementation, this would:
        # - Check for win/lose conditions
        # - Update scores
        # - Manage round transitions
        # - Handle game over states
        
        if not self.game_over:
            # Increment score (example logic)
            self.score += 10
            
            # Check for win condition (example logic)
            if self.score >= 100:
                self.game_over = True
                self.winner = "Player"
        
        print(f"Game state updated. Score: {self.score}, Round: {self.round_number}")
        return True