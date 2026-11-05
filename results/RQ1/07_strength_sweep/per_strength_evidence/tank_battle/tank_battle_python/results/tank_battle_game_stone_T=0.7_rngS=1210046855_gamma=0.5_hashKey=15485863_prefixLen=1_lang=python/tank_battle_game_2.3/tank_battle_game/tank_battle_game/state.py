"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on the current positions and statuses of game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Handles updating the game state based on game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the game state handler.
        
        Sets up default state parameters.
        """
        self.game_over: bool = False
        self.score: int = 0
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The tank object in the game
            projectile: The projectile object in the game, or None if not active
        """
        # In a more complex game, this would update score, health, etc.
        # For now, we'll just increment the score each time this is called
        self.score += 1
        
        # Check if game should end (example condition)
        if self.score > 100:
            self.game_over = True
            
        # Reset fire flag when projectile is no longer active
        if not projectile:
            # Assuming we have access to the tank's fire flag through some mechanism
            # This is a simplification - in reality this would be handled differently
            pass