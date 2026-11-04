"""
Game state management module for the tank battle game.

This module implements the State class with methods to update game state
based on the current tank and projectile positions.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state including scores, rounds, etc."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        This constructor sets up the initial game state with default values.
        """
        self.score: int = 0
        self.round: int = 1
        self.game_over: bool = False
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current tank and projectile.
        
        Args:
            tank: The current tank object
            projectile: The current projectile object (can be None)
        """
        # Example state updates - in a real implementation this would be more complex
        # For example, checking if projectile hit anything and updating score
        
        # Simple example: increment round number
        self.round += 1
        
        # In a real implementation, this might check if projectile hit something
        # and update score accordingly
        # For now, we just ensure the state is updated with the latest game objects
        pass