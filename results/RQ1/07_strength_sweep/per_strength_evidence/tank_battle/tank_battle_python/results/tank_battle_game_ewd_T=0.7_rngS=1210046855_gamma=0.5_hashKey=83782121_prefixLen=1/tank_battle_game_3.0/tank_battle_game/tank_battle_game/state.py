"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and conditions.
"""

from typing import Dict, Any, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """Initialize the game state manager with default settings."""
        self._game_over = False
        self._score = 0
        self._round_number = 1
    
    def update(self, tank: Optional[Tank] = None, projectile: Optional[Projectile] = None, 
               collision_detector: Optional[Collision] = None) -> Dict[str, Any]:
        """Update the game state based on current game conditions.
        
        Args:
            tank: The tank entity to consider in state updates.
            projectile: The projectile entity to consider in state updates.
            collision_detector: The collision detector to use for checking collisions.
            
        Returns:
            A dictionary containing updated game state information.
        """
        # Check for game over conditions
        if self._game_over:
            return {
                "game_over": True,
                "score": self._score,
                "round": self._round_number
            }
        
        # Check for collisions if collision detector is provided
        if collision_detector and tank and projectile:
            if collision_detector.detect(tank, projectile):
                # Handle collision - for example, increase score
                self._score += 100
                
                # Deactivate projectile after collision
                projectile.deactivate()
                
                # Check if game should end based on score or other criteria
                if self._score >= 1000:  # Simple win condition
                    self._game_over = True
        
        # Update round number (in a more complex game, this might be based on time or events)
        # For simplicity, we'll increment it every time update is called
        # In a real game, this would be more sophisticated
        self._round_number += 1
        
        # Return current game state
        return {
            "game_over": self._game_over,
            "score": self._score,
            "round": self._round_number
        }
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_over = False
        self._score = 0
        self._round_number = 1
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score.
        """
        return self._score
    
    def get_round(self) -> int:
        """Get the current round number.
        
        Returns:
            The current round number.
        """
        return self._round_number
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over