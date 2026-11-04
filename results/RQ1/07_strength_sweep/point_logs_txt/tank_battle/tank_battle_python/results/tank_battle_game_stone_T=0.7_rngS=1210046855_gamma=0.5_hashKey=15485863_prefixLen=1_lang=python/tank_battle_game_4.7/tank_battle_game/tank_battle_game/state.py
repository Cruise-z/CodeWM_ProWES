"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on the current tank and projectile positions.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state parameters.
        """
        self.score: int = 0
        self.round: int = 1
        self.game_over: bool = False
        self.winner: Optional[str] = None
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current tank and projectile information.
        
        Args:
            tank: The current tank object
            projectile: The current projectile object, or None if no projectile exists
        """
        # Example state updates - in a real implementation this would be more complex
        # For now, we'll just increment the round number
        self.round += 1
        
        # Check if projectile is inactive and update score accordingly
        if projectile and not projectile.active:
            self.score += 10
            
        # Simple game over condition - could be extended
        if self.round > 100:
            self.game_over = True
            self.winner = "Player" if self.score > 0 else "None"