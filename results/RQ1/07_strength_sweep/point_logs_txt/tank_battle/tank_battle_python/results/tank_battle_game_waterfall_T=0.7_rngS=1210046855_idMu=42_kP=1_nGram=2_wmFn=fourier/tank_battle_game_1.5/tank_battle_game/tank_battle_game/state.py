"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the game state including win/lose conditions and score tracking."""
    
    def __init__(self, max_score: int = 1000, game_over_threshold: int = 0) -> None:
        """
        Initialize the game state with default parameters.
        
        Args:
            max_score (int): Maximum score allowed before game ends.
            game_over_threshold (int): Minimum health threshold for game over.
        """
        self.max_score = max_score
        self.game_over_threshold = game_over_threshold
        self.score = 0
        self.game_over = False
    
    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Resets score and game over status.
        """
        self.score = 0
        self.game_over = False
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self.game_over
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game entities.
        
        Args:
            tank (Tank): The main tank in the game.
            projectile (Optional[Projectile]): The current projectile, if any.
        """
        # Check if tank health is below threshold
        if tank.health <= self.game_over_threshold:
            self.game_over = True
            return
        
        # Check if we have a valid projectile and it's been destroyed
        if projectile and not projectile.is_active():
            # Increase score when a projectile hits something
            self.score += 10
            
            # Check if max score reached
            if self.score >= self.max_score:
                self.game_over = True