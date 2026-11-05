"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events like collisions and player actions.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates including score tracking and game over conditions."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._score = 0
        self._game_over = False
    
    def update(self, tank: Tank, projectile: Projectile, collision_detector: Collision) -> None:
        """Update the game state based on current game objects and their interactions.
        
        Args:
            tank: The tank object in the game
            projectile: The projectile object in the game
            collision_detector: Instance of Collision class for detecting collisions
        """
        # Check for collision between tank and projectile
        if collision_detector.detect(tank, projectile):
            # Handle collision - for now just deactivate the projectile
            projectile.is_active = False
            # Increase score when projectile hits tank
            self._score += 10
        
        # Check if game should end (simple example: if projectile is inactive)
        if not projectile.is_active:
            self._game_over = True
    
    @property
    def score(self) -> int:
        """Get the current game score.
        
        Returns:
            Current score as an integer
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._score = 0
        self._game_over = False