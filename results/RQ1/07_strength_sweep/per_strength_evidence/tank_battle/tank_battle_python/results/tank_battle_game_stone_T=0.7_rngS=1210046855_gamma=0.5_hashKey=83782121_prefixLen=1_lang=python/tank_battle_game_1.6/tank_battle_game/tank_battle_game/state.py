"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and rules.
"""

from typing import List, Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values and tracking mechanisms.
        """
        self._game_over = False
        self._scores = {}
        self._round_number = 1
    
    def update(self, tanks: List[Tank], projectiles: List[Projectile], 
               collisions: List[tuple]) -> Dict[str, Any]:
        """
        Update the game state based on current game objects and collisions.
        
        Args:
            tanks: List of Tank objects in the game
            projectiles: List of Projectile objects in the game
            collisions: List of collision tuples (tank_index, projectile_index)
            
        Returns:
            Dictionary containing updated game state information
        """
        # Process collisions
        self._process_collisions(collisions, tanks, projectiles)
        
        # Update scores (example logic)
        self._update_scores(tanks, collisions)
        
        # Check if game should end (example condition)
        self._check_game_end(tanks)
        
        # Return current state
        return {
            "game_over": self._game_over,
            "scores": self._scores.copy(),
            "round_number": self._round_number
        }
    
    def _process_collisions(self, collisions: List[tuple], tanks: List[Tank], 
                           projectiles: List[Projectile]) -> None:
        """
        Process detected collisions between tanks and projectiles.
        
        Args:
            collisions: List of collision tuples (tank_index, projectile_index)
            tanks: List of Tank objects
            projectiles: List of Projectile objects
        """
        # In a more complex implementation, this could remove destroyed tanks/projectiles
        # or trigger visual effects, sounds, etc.
        pass
    
    def _update_scores(self, tanks: List[Tank], collisions: List[tuple]) -> None:
        """
        Update player scores based on game events.
        
        Args:
            tanks: List of Tank objects
            collisions: List of collision tuples (tank_index, projectile_index)
        """
        # Example scoring logic - increment score for each collision
        for tank_idx, proj_idx in collisions:
            if tank_idx not in self._scores:
                self._scores[tank_idx] = 0
            self._scores[tank_idx] += 1
    
    def _check_game_end(self, tanks: List[Tank]) -> None:
        """
        Check if the game should end based on current conditions.
        
        Args:
            tanks: List of Tank objects
        """
        # Example end condition: if no tanks remain
        if len(tanks) == 0:
            self._game_over = True
        
        # Example end condition: if round limit reached
        if self._round_number > 10:
            self._game_over = True