"""
Game state management module for the tank battle game.

This module implements the game state update logic which manages the overall
state of the game including scores, rounds, and game progress.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up default game state parameters including score, round count,
        and game status.
        """
        self._score: int = 0
        self._round: int = 1
        self._game_over: bool = False
        self._winner: str = ""
        
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method should be called each frame to update game state variables
        such as score, round progression, and game end conditions.
        """
        # Example update logic - in a real implementation this might:
        # - Check for win/lose conditions
        # - Update score based on kills
        # - Advance rounds
        # - Handle game over scenarios
        
        # For now, just increment round counter
        self._round += 1
        
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return {
            "score": self._score,
            "round": self._round,
            "game_over": self._game_over,
            "winner": self._winner
        }
        
    def set_score(self, score: int) -> None:
        """
        Set the current game score.
        
        Args:
            score (int): The new score value.
        """
        self._score = score
        
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): Whether the game is over.
        """
        self._game_over = game_over
        
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner (str): The name or identifier of the winning player/team.
        """
        self._winner = winner