"""
Game state management module for the tank battle game.

This module implements the State class which handles updates to the game state
based on game events and conditions.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, round information, and game status."""

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_over = False
        self._round_number = 1
        self._scores: Dict[str, int] = {"player": 0, "enemy": 0}
        self._winner = None

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method handles state transitions and updates such as:
        - Incrementing round numbers
        - Updating scores
        - Checking for game over conditions
        """
        # In a more complex implementation, this could handle:
        # - Score updates
        # - Round progression
        # - Win/lose conditions
        # For now, it's a placeholder that can be extended
        
        # Example: increment round number
        self._round_number += 1
        
        # Example: reset game over flag (would be set elsewhere)
        self._game_over = False
        
        # Example: simple score tracking (would be updated based on events)
        # self._scores["player"] += 10  # Example scoring
        
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            A dictionary containing the current game state information
        """
        return {
            "game_over": self._game_over,
            "round_number": self._round_number,
            "scores": self._scores.copy(),  # Return a copy to prevent external modification
            "winner": self._winner
        }
        
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: The name or identifier of the winning player/team
        """
        self._winner = winner
        self._game_over = True
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number
        """
        return self._round_number
        
    def get_scores(self) -> Dict[str, int]:
        """
        Get the current scores.
        
        Returns:
            A copy of the current scores dictionary
        """
        return self._scores.copy()
        
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: The player identifier
            points: The number of points to add
        """
        if player in self._scores:
            self._scores[player] += points
        else:
            self._scores[player] = points