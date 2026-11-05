"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on events and interactions within the game.
"""

from typing import List, Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1
    
    def update(self, tanks: List[Tank], projectiles: List[Projectile], 
               collisions: List[tuple]) -> None:
        """
        Update the game state based on current game objects and collisions.
        
        Args:
            tanks: List of Tank objects in the game.
            projectiles: List of Projectile objects in the game.
            collisions: List of collision tuples (tank_index, projectile_index).
        """
        # Update score based on collisions
        self._update_score(collisions)
        
        # Check if game should end
        self._check_game_over(tanks)
        
        # Update round number if needed
        self._update_round_number(tanks, projectiles)
    
    def _update_score(self, collisions: List[tuple]) -> None:
        """
        Update the game score based on detected collisions.
        
        Args:
            collisions: List of collision tuples (tank_index, projectile_index).
        """
        # For each collision, increase score
        self._score += len(collisions) * 10
    
    def _check_game_over(self, tanks: List[Tank]) -> None:
        """
        Check if the game should end based on tank health.
        
        Args:
            tanks: List of Tank objects in the game.
        """
        # Game ends if all tanks are destroyed
        all_destroyed = all(tank.health <= 0 for tank in tanks)
        if all_destroyed:
            self._game_over = True
    
    def _update_round_number(self, tanks: List[Tank], projectiles: List[Projectile]) -> None:
        """
        Update the round number based on game progress.
        
        Args:
            tanks: List of Tank objects in the game.
            projectiles: List of Projectile objects in the game.
        """
        # Simple round update logic - could be more complex
        # For example, increment round when all projectiles are inactive
        if not any(p.active for p in projectiles):
            self._round_number += 1
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score.
        """
        return self._score
    
    @property
    def round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._round_number