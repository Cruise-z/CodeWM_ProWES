"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the game state including win/lose conditions and score tracking."""
    
    def __init__(self, max_score: int = 100, health_threshold: int = 0) -> None:
        """
        Initialize the game state.
        
        Args:
            max_score (int): Maximum score to win the game.
            health_threshold (int): Health threshold below which game ends.
        """
        self.max_score = max_score
        self.health_threshold = health_threshold
        self.score = 0
        self.game_over = False
        self.winner = None
    
    def initialize(self) -> None:
        """
        Initialize or reset the game state.
        
        Resets score, game over status, and winner information.
        """
        self.score = 0
        self.game_over = False
        self.winner = None
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self.game_over
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on game events.
        
        Args:
            tank (Tank): The tank entity.
            projectile (Optional[Projectile]): The projectile entity.
        """
        # Check if tank health is below threshold
        if tank.health <= self.health_threshold:
            self.game_over = True
            self.winner = "Enemy"
            return
        
        # Check if score reached maximum
        if self.score >= self.max_score:
            self.game_over = True
            self.winner = "Player"
            return
        
        # If projectile was destroyed and hit something, increase score
        if projectile and not projectile.is_active():
            self.score += 10