"""
Game state management module for the tank battle game.

This module implements the State class responsible for updating
the game state based on events and conditions.
"""

from typing import Optional, Tuple


class State:
    """Manages the overall game state and updates it based on events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters including score, health, and game status.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._winner: Optional[str] = None

    def update(self, collision_result: Optional[Tuple[bool, str]]) -> None:
        """
        Update the game state based on events such as collisions.
        
        Args:
            collision_result: Optional tuple containing collision information
                             (bool indicating if collision occurred, str describing type).
        """
        # Handle collision results to update game state
        if collision_result is not None:
            collision_occurred, collision_type = collision_result
            
            if collision_occurred:
                # Update score based on collision type
                if collision_type == "projectile_tank":
                    self._score += 10
                elif collision_type == "projectile_wall":
                    self._score += 5
                elif collision_type == "tank_wall":
                    self._score += 2
                    
                # Check for game over conditions
                if self._score >= 100:
                    self._game_over = True
                    self._winner = "Player"
                    
        # Additional state updates can be added here
        # such as updating health, level progression, etc.