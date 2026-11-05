"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on the current game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """
    Handles game state updates and management.
    
    This class provides methods to update the overall game state
    based on the current positions and statuses of game objects.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up any necessary internal state for tracking game progress.
        """
        self.score = 0
        self.game_over = False
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The main tank in the game
            projectile: The current projectile, if any
        """
        # Check if game should end (simple example condition)
        if self.game_over:
            return
            
        # Example state update logic - increment score if projectile is active
        if projectile and projectile.active:
            self.score += 1
            
        # Additional state updates can be added here
        # For example: check win conditions, update timers, etc.