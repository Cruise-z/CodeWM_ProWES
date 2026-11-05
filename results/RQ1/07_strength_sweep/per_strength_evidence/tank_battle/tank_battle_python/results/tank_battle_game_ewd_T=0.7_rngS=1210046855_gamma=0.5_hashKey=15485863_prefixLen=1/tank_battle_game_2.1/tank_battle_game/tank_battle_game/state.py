"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on the current positions and statuses of game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state including scores, health, and round information."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including scores and round information.
        """
        self.score = 0
        self.health = 100
        self.round = 1
        self.game_over = False
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The current tank object
            projectile: The current projectile object or None
        """
        # In a more complex game, this would handle scoring, health changes,
        # and other state updates based on game events
        # For now, we'll just increment the score slightly as an example
        self.score += 1
        
        # Example health reduction when projectile hits
        if projectile is not None:
            # In a real implementation, this would be based on collision results
            # and actual game mechanics
            self.health -= 0.1
            
        # Check if game should end
        if self.health <= 0:
            self.game_over = True