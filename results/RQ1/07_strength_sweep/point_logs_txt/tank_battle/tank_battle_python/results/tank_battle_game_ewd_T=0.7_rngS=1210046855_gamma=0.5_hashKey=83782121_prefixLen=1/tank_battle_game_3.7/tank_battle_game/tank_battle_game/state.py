"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on
the current positions and statuses of game entities.
"""

from typing import Dict, Any, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_data: Dict[str, Any] = {}
        self._is_game_over: bool = False
    
    def update(self, tank: Optional[Tank] = None, 
               projectile: Optional[Projectile] = None,
               collision_detector: Optional[Collision] = None) -> Dict[str, Any]:
        """Update the game state based on current game entities.
        
        Args:
            tank: The tank entity in the game.
            projectile: The projectile entity in the game.
            collision_detector: The collision detector instance.
            
        Returns:
            A dictionary containing the updated game state information.
        """
        # Initialize game data structure if not already done
        if not self._game_data:
            self._game_data = {
                'tank': {},
                'projectile': {},
                'collision': False,
                'game_over': False
            }
        
        # Update tank state
        if tank is not None:
            self._game_data['tank'] = {
                'position': tank._position,
                'direction': tank._direction
            }
        
        # Update projectile state
        if projectile is not None:
            self._game_data['projectile'] = {
                'position': projectile._position,
                'velocity': projectile._velocity
            }
        
        # Check for collisions if detector is provided
        if collision_detector is not None and tank is not None and projectile is not None:
            self._game_data['collision'] = collision_detector.detect(tank, projectile)
        
        # Update game over status based on collision
        if self._game_data.get('collision', False):
            self._is_game_over = True
            self._game_data['game_over'] = True
        
        return self._game_data
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing the current game state information.
        """
        return self._game_data
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {}
        self._is_game_over = False