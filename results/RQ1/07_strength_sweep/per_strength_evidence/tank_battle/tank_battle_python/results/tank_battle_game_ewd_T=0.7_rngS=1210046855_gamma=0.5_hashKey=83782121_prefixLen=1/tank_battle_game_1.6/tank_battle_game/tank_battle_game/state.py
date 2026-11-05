"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and interactions.
"""

from typing import List, Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state parameters.
        """
        self._game_time = 0.0
        self._scores = {}
        self._game_over = False
    
    def update(self, tanks: List[Tank], projectiles: List[Projectile], 
               collisions: List[tuple]) -> None:
        """
        Update the game state based on current game objects and collisions.
        
        Args:
            tanks: List of Tank objects in the game
            projectiles: List of Projectile objects in the game
            collisions: List of collision pairs (tank_index, projectile_index)
        """
        # Increment game time
        self._game_time += 1.0
        
        # Process collisions
        self._handle_collisions(collisions)
        
        # Update scores (example logic)
        self._update_scores(tanks, projectiles, collisions)
        
        # Check if game should end (example condition)
        if len(tanks) == 0 or self._game_time > 1000.0:
            self._game_over = True
    
    def _handle_collisions(self, collisions: List[tuple]) -> None:
        """
        Handle the effects of collisions in the game.
        
        Args:
            collisions: List of collision pairs (tank_index, projectile_index)
        """
        # In a real implementation, this would remove collided objects
        # or apply damage/death mechanics
        pass
    
    def _update_scores(self, tanks: List[Tank], projectiles: List[Projectile], 
                       collisions: List[tuple]) -> None:
        """
        Update player scores based on game events.
        
        Args:
            tanks: List of Tank objects in the game
            projectiles: List of Projectile objects in the game
            collisions: List of collision pairs (tank_index, projectile_index)
        """
        # Example scoring logic - increment score for each collision
        for tank_idx, proj_idx in collisions:
            if tank_idx not in self._scores:
                self._scores[tank_idx] = 0
            self._scores[tank_idx] += 1
    
    def get_game_time(self) -> float:
        """
        Get the current game time.
        
        Returns:
            Current game time as a float
        """
        return self._game_time
    
    def get_scores(self) -> Dict[int, int]:
        """
        Get the current scores of all players.
        
        Returns:
            Dictionary mapping player indices to their scores
        """
        return self._scores.copy()
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_time = 0.0
        self._scores.clear()
        self._game_over = False