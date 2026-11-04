"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import List, Tuple, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating the game state based on the current positions
    of game entities and collision results.
    """

    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._score = 0
        self._game_over = False
        self._round_number = 1

    def update(self, tank: Tank, projectiles: List[Projectile], 
               collision_results: List[bool]) -> None:
        """
        Update the game state based on current game entities and collision results.
        
        Args:
            tank: The main tank object
            projectiles: List of active projectile objects
            collision_results: List of boolean values indicating which projectiles hit the tank
        """
        # Update score based on collisions
        for hit in collision_results:
            if hit:
                self._score += 10
                
        # Check if game should end (e.g., tank destroyed or time limit)
        # For simplicity, we'll just increment round number
        # In a full implementation, this would check for game over conditions
        self._round_number += 1
        
        # Update projectile states
        for projectile in projectiles:
            if not projectile.active:
                # Remove inactive projectiles from the list
                # This would typically be handled by the game orchestration layer
                pass

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as an integer
        """
        return self._score

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number as an integer
        """
        return self._round_number

    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._score = 0
        self._game_over = False
        self._round_number = 1