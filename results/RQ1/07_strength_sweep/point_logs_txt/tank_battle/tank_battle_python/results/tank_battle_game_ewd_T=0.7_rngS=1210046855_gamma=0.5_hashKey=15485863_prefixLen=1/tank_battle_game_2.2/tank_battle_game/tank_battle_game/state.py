"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on the current positions and statuses of game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up default game state parameters including score, round count,
        and game status flags.
        """
        self.score = 0
        self.round = 1
        self.game_over = False
        self.winner = None
        
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game objects.
        
        Args:
            tank: The main tank object in the game
            projectile: The current projectile object (can be None)
        """
        # In a more complex game, this would handle scoring, round progression,
        # and game over conditions based on projectile interactions
        # For now, we'll just increment the score if a projectile exists
        if projectile is not None:
            self.score += 1
            
        # Simple round progression logic
        if self.score >= 10:
            self.round += 1
            self.score = 0  # Reset score for next round
            
        # Check for game over condition (example: max rounds reached)
        if self.round > 5:
            self.game_over = True
            self.winner = "Player" if self.score > 0 else "Computer"