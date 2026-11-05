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
        
        Sets up initial game state variables.
        """
        self.score: int = 0
        self.health: int = 100
        self.game_over: bool = False
    
    def update(self, collision_detected: Optional[bool]) -> None:
        """
        Update the game state based on events.
        
        Args:
            collision_detected (Optional[bool]): Indicates if a collision occurred.
        """
        # Handle collision event
        if collision_detected:
            self.health -= 10
            self.score += 10
        
        # Check if game should end
        if self.health <= 0:
            self.game_over = True
        
        # Print current state for debugging
        print(f"Score: {self.score}, Health: {self.health}, Game Over: {self.game_over}")