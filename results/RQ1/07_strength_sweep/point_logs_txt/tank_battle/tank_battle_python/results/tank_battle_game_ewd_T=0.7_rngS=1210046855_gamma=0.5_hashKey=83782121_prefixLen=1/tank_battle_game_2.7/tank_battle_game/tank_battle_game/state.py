"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and conditions.
"""

from typing import Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """Initialize the state manager."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'round': 1,
            'game_over': False
        }
        
    def update(self, tank: Tank, projectiles: list[Projectile], 
               collision_detector: Collision) -> None:
        """Update the game state based on current game conditions.
        
        Args:
            tank: The main tank in the game.
            projectiles: A list of active projectiles in the game.
            collision_detector: The collision detection system.
        """
        # Check for collisions between tank and projectiles
        collided_projectiles = collision_detector.detect(tank, projectiles)
        
        # Handle collisions
        for projectile in collided_projectiles:
            # Decrease health when hit by projectile
            self._game_data['health'] -= 10
            # Deactivate the projectile that hit the tank
            projectile.deactivate()
            
        # Check if game over condition is met
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
            
        # Update score based on number of active projectiles
        active_projectiles = [p for p in projectiles if p.active]
        self._game_data['score'] = len(active_projectiles) * 10
        
        # Increment round counter
        self._game_data['round'] += 1
        
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing the current game state data.
        """
        return self._game_data.copy()
        
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            'score': 0,
            'health': 100,
            'round': 1,
            'game_over': False
        }
        
    @property
    def score(self) -> int:
        """Get the current score.
        
        Returns:
            The current game score.
        """
        return self._game_data['score']
        
    @property
    def health(self) -> int:
        """Get the current health.
        
        Returns:
            The current tank health.
        """
        return self._game_data['health']
        
    @property
    def round(self) -> int:
        """Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._game_data['round']
        
    @property
    def game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data['game_over']