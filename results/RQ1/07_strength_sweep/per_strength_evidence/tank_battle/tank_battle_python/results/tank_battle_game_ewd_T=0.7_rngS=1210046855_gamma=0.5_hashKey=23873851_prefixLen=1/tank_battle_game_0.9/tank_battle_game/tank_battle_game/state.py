"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of game information such as scores, rounds, and game status.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self, initial_score: int = 0, initial_round: int = 1) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            initial_score: Starting score for the game
            initial_round: Starting round number
        """
        self._score = initial_score
        self._round = initial_round
        self._game_over = False
    
    def update(self) -> None:
        """
        Update the game state.
        
        This method would typically handle state transitions,
        score updates, round progression, and game end conditions.
        """
        # In a real implementation, this would contain logic to
        # update game state based on events and game rules
        pass
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score
        """
        return self._score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_over
    
    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score: New score value
        """
        self._score = score
    
    def set_round(self, round_num: int) -> None:
        """
        Set the current round number.
        
        Args:
            round_num: New round number
        """
        self._round = round_num
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True if game should end, False otherwise
        """
        self._game_over = game_over
    
    def to_dict(self) -> Dict[str, Any]:
        """
        Convert the game state to a dictionary representation.
        
        Returns:
            Dict[str, Any]: Dictionary containing current game state
        """
        return {
            "score": self._score,
            "round": self._round,
            "game_over": self._game_over
        }