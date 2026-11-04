"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles updating and managing the game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with empty tracking structures.
        """
        self.game_data: Dict[str, Any] = {}
        self.score: int = 0
        self.is_game_over: bool = False
    
    def update(self, tank: Optional[Tank] = None, projectile: Optional[Projectile] = None, 
               collision_detector: Optional[Collision] = None) -> None:
        """
        Update the game state based on the current game situation.
        
        Args:
            tank: The tank object involved in the state update
            projectile: The projectile object involved in the state update
            collision_detector: The collision detector to use for checking collisions
        """
        # Increment score for each update cycle (simplified scoring)
        self.score += 1
        
        # Check for game over conditions
        if tank and projectile and collision_detector:
            if collision_detector.detect(tank, projectile):
                self.is_game_over = True
                self.game_data['winner'] = 'projectile'
        
        # Store current positions in game data
        if tank:
            self.game_data['tank_position'] = {'x': tank.x, 'y': tank.y, 'direction': tank.direction}
        
        if projectile:
            self.game_data['projectile_position'] = {'x': projectile.x, 'y': projectile.y, 'direction': projectile.direction}
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state information
        """
        return {
            'score': self.score,
            'is_game_over': self.is_game_over,
            'game_data': self.game_data.copy()
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.score = 0
        self.is_game_over = False
        self.game_data.clear()