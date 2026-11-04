"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on game events and collisions.
"""

from typing import Optional, Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """
    Manages the overall game state and updates it based on game events.
    
    This class encapsulates the logic for updating game state,
    including handling collisions and maintaining game progress.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters.
        """
        self.score: int = 0
        self.game_over: bool = False
        
    def update(self, collision_result: Optional[Tuple[Tank, Projectile]] = None) -> None:
        """
        Update the game state based on the current game situation.
        
        Args:
            collision_result: Optional tuple containing tank and projectile involved in collision
        """
        # If there's a collision, handle it
        if collision_result:
            tank, projectile = collision_result
            # Increase score when a projectile hits a tank
            self.score += projectile.damage
            # For simplicity, we'll just mark the game as over after one hit
            # In a real game, this might be more complex
            self.game_over = True
        else:
            # If no collision, continue with normal state updates
            # For now, we don't do anything special
            pass