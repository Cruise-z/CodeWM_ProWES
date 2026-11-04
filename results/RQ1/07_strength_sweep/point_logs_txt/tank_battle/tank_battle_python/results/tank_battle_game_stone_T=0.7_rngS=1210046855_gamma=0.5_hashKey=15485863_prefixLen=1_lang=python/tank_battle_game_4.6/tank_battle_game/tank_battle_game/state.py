"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on game events.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up any necessary parameters for game state management.
        """
        self.score: int = 0
        self.health: int = 100
        self.game_over: bool = False
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on the current game situation.
        
        Args:
            tank (Tank): The tank object in the game.
            projectile (Optional[Projectile]): The projectile object in the game.
        """
        # Example state update logic
        # In a more complex game, this might include:
        # - Updating scores
        # - Updating health
        # - Checking win/lose conditions
        # - Managing game timers
        
        # For now, we'll just increment score when a projectile hits
        # (this is a simplification - in reality, collision detection 
        # would determine when a hit occurs)
        if projectile and not projectile.is_active():
            self.score += 10
            
        # Simple health reduction example (would normally be tied to damage)
        # self.health -= 5
        
        # Check for game over condition
        if self.health <= 0:
            self.game_over = True