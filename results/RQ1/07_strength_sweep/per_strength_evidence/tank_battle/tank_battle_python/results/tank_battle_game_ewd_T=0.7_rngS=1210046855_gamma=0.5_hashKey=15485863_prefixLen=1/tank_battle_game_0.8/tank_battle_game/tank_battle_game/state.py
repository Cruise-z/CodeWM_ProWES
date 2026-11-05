"""
Game state management module for the tank battle game.

This module implements the game state updates and tracking logic.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up initial game parameters like score, round count, and game status.
        """
        self._score: int = 0
        self._round: int = 1
        self._game_over: bool = False
        self._winner: str = ""
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method handles state transitions and updates like:
        - Increasing score when a projectile hits something
        - Advancing rounds
        - Checking win/lose conditions
        """
        # Increment score (in a real implementation, this would depend on what was hit)
        self._score += 10
        
        # Check win condition (example: reach 100 points)
        if self._score >= 100:
            self._game_over = True
            self._winner = "Player"
        
        # Advance round if needed (example: after certain number of hits)
        # This is a simple implementation - in practice, rounds might be based on time
        # or other game mechanics
        if self._score % 50 == 0 and self._score > 0:
            self._round += 1
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The name of the winner, empty string if no winner yet.
        """
        return self._winner
    
    def get_state_dict(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dict[str, Any]: Dictionary containing all relevant game state information.
        """
        return {
            "score": self._score,
            "round": self._round,
            "game_over": self._game_over,
            "winner": self._winner
        }