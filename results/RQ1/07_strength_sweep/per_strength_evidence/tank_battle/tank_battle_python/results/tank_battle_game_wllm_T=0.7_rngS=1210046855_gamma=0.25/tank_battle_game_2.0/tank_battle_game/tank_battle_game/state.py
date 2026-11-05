"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the game's state based on events.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the game state updates."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self.score: int = 0
        self.game_over: bool = False
        self.winner: Optional[str] = None
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method handles state transitions and updates such as scoring
        and determining game end conditions.
        """
        # Increment score when a collision occurs
        self.score += 10
        
        # Check for win condition (example: reach certain score)
        if self.score >= 100:
            self.game_over = True
            self.winner = "Player"
        
        # In a more complex game, this could handle:
        # - Health updates
        # - Ammo replenishment
        # - Level progression
        # - Power-up activations