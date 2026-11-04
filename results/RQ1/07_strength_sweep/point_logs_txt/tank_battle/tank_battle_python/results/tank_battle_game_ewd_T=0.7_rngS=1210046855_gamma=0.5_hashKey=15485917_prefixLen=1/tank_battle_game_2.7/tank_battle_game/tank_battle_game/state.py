"""
Game state management module for the tank battle game.

This module implements the logic for updating game state based on events
such as collisions and player actions.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values including score, health, and game status.
        """
        self.score: int = 0
        self.health: int = 100
        self.is_game_over: bool = False
        self.round_number: int = 1
    
    def update(self, collision_detected: Optional[bool]) -> None:
        """
        Update the game state based on events.
        
        Args:
            collision_detected: Boolean indicating if a collision occurred.
                                None if collision detection is not applicable.
        """
        # Handle collision event
        if collision_detected:
            self.health -= 10
            self.score += 10
        
        # Check if game should end
        if self.health <= 0:
            self.is_game_over = True
        
        # Increment round number
        self.round_number += 1