"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the
transition of game state based on collision events and other game conditions.
"""

from typing import Optional, Tuple


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1
    
    def update(self, collision_result: Optional[Tuple[bool, str]]) -> None:
        """
        Update the game state based on the latest event.
        
        Args:
            collision_result: Result from collision detection, 
                              containing whether a collision occurred 
                              and the type of collision, or None if no collision
        """
        # Handle collision events
        if collision_result is not None:
            collision_detected, collision_type = collision_result
            
            if collision_detected:
                # Handle different types of collisions
                if collision_type == "tank_projectile_collision":
                    # Increase score when a projectile hits a tank
                    self._score += 10
                    print(f"Score updated: {self._score}")
        
        # Check win/lose conditions (simplified)
        if self._score >= 100:
            self._game_over = True
            print("Game Over! Player won!")
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score
        """
        return self._score
    
    @property
    def round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1
        print("Game state reset")