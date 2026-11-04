"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Optional


class State:
    """Handles game state updates for the tank battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state including score, health, and round information.
        """
        self.score = 0
        self.health = 100
        self.round = 1
        self.game_over = False
    
    def update(self) -> Optional[bool]:
        """
        Update the game state based on recent events.
        
        This method processes any changes to the game state such as scoring,
        health adjustments, or game progression.
        
        Returns:
            True if the state was updated successfully, None otherwise
        """
        # In a more complex implementation, this would:
        # - Process scoring from hits
        # - Update health based on damage
        # - Handle round transitions
        # - Check for game over conditions
        
        # For now, we'll simulate a basic state update
        if self.health <= 0:
            self.game_over = True
            
        return True