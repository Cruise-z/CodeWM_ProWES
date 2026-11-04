"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating and maintaining the overall game state,
    including tracking scores, game status, and other relevant information.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_running = True
        self._scores = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._game_over = False
        
    def update(self, tank: Tank = None, projectiles: List[Projectile] = None, 
               collision_result: tuple = None) -> None:
        """
        Update the game state based on current game conditions.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of active projectiles to check against
            collision_result: Result from collision detection (tank_index, projectile_index)
        """
        # Update game status based on collision results
        if collision_result is not None:
            # Simple scoring system: player hits enemy
            # In a more complex implementation, this would depend on the actual game rules
            self._scores["player"] += 1
            
        # Update round number (simple increment for demo purposes)
        # In a real implementation, this would depend on game progression rules
        self._round_number += 1
        
        # Check win/lose conditions (simplified)
        # In a real implementation, this would have proper game end conditions
        if self._round_number > 100:  # Arbitrary limit for demo
            self._game_over = True
            self._game_running = False
            
    @property
    def game_running(self) -> bool:
        """Check if the game is currently running."""
        return self._game_running
        
    @property
    def scores(self) -> Dict[str, int]:
        """Get current game scores."""
        return self._scores
        
    @property
    def round_number(self) -> int:
        """Get current round number."""
        return self._round_number
        
    @property
    def game_over(self) -> bool:
        """Check if the game has ended."""
        return self._game_over