"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on tank and projectile information.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up initial game state parameters such as score, round number,
        and game status flags.
        """
        self.score: int = 0
        self.round: int = 1
        self.game_over: bool = False
        self.winner: Optional[str] = None
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current tank and projectile status.
        
        Args:
            tank: The current tank object
            projectile: The current projectile object, or None if no projectile exists
        """
        # Example state update logic
        # In a real implementation, this might:
        # - Check if projectile hit anything and update score
        # - Determine if game should end
        # - Update round information
        
        # Simple example: increment score if projectile is active
        if projectile and projectile.is_active():
            self.score += 1
            
        # Example: check if game should end based on some condition
        # This is a placeholder - real implementation would have more complex logic
        if self.score >= 10:
            self.game_over = True
            self.winner = "Player"
            
        # Update round if needed
        if self.game_over:
            self.round += 1