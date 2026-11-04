"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and interactions.
"""

from typing import List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """Initialize the state manager."""
        self._score = 0
        self._game_over = False
        
    def update(self, tank: Tank, projectiles: List[Projectile], 
               collision_detector: Collision) -> None:
        """Update the game state based on current game objects and events.
        
        Args:
            tank: The main tank in the game.
            projectiles: List of active projectiles in the game.
            collision_detector: The collision detection system.
        """
        # Check for collisions between tank and projectiles
        collided_projectiles = collision_detector.detect(tank, projectiles)
        
        # Handle collisions (remove collided projectiles and update score)
        for projectile in collided_projectiles:
            if projectile.active:
                projectile.deactivate()
                self._score += 10  # Award points for hitting a projectile
                
        # Check if game should end (example condition: tank hit 5 times)
        if len(collided_projectiles) >= 5:
            self._game_over = True
            
    @property
    def score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score of the game.
        """
        return self._score
        
    @property
    def game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
        
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._score = 0
        self._game_over = False