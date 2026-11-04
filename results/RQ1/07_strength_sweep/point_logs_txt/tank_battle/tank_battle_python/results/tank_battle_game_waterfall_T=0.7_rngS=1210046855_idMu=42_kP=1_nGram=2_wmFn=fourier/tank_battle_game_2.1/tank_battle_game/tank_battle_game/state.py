"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during each game cycle.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, health, and game progress."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up initial game state variables such as score, health, and game status.
        """
        self.score: int = 0
        self.tank_health: int = 100
        self.game_over: bool = False
        self.winner: str = ""

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs necessary state updates such as:
        - Checking if game is over
        - Updating score or health if needed
        - Determining winner if applicable
        
        In a more complex implementation, this could handle:
        - Score adjustments based on hits
        - Health reduction when tank is hit
        - Win/loss condition checks
        """
        # Example state update logic
        # In a real implementation, this might check:
        # - If tank health reaches zero
        # - If certain objectives are met
        # - Updating score based on hits
        
        # Placeholder for potential game over conditions
        if self.tank_health <= 0:
            self.game_over = True
            self.winner = "Enemy"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current state variables
        """
        return {
            "score": self.score,
            "tank_health": self.tank_health,
            "game_over": self.game_over,
            "winner": self.winner
        }

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all state information and resets to default starting conditions.
        """
        self.__init__()