"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class State:
    """Manages the overall game state including game over conditions and updates."""
    
    def __init__(self, max_rounds: int = 100, win_condition: str = "kill") -> None:
        """
        Initialize the game state with default parameters.
        
        Args:
            max_rounds (int): Maximum number of rounds before game ends.
            win_condition (str): Condition for winning the game.
        """
        self.max_rounds = max_rounds
        self.win_condition = win_condition
        self.current_round = 0
        self.game_over = False
        self.winner = None
    
    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of the game.
        
        Resets round counter and game over status.
        """
        self.current_round = 0
        self.game_over = False
        self.winner = None
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def update(self, tank: Tank, projectile: Optional[Projectile]) -> None:
        """
        Update the game state based on current game entities.
        
        Args:
            tank (Tank): The tank in the game.
            projectile (Optional[Projectile]): The projectile in the game.
        """
        # Increment the round counter
        self.current_round += 1
        
        # Check if maximum rounds have been reached
        if self.current_round >= self.max_rounds:
            self.game_over = True
            self.winner = "Draw"
            return
        
        # Check if tank is destroyed (health <= 0)
        if tank.health <= 0:
            self.game_over = True
            self.winner = "Enemy"
            return
        
        # Check if projectile has hit something (is inactive)
        if projectile and not projectile.is_active():
            # In a more complex game, this could trigger different behaviors
            # For now, we simply continue the game
            pass
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Optional[str]: The winner of the game, or None if game is not over.
        """
        return self.winner
    
    def get_current_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number.
        """
        return self.current_round