"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the game state including initialization and updates."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up default game state parameters.
        """
        self.game_over = False
        self.score = 0
    
    def initialize(self) -> None:
        """
        Initialize the game state.
        
        Resets game state to initial conditions.
        """
        self.game_over = False
        self.score = 0
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self.game_over
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game entities.
        
        Args:
            tank (Tank): The tank entity.
            projectile (Optional[Projectile]): The projectile entity.
        """
        # In this simple implementation, we just increment score
        # when a projectile is active and moves beyond bounds
        if projectile and not projectile.active:
            self.score += 1
        
        # Simple game over condition: if tank health reaches zero
        if tank.health <= 0:
            self.game_over = True