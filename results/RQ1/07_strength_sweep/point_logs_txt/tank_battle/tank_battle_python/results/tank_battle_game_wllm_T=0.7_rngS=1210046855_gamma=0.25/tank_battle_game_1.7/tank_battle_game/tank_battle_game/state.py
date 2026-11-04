"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""

    def __init__(self, score: int = 0, round_number: int = 1, game_over: bool = False) -> None:
        """
        Initialize the game state with default values.

        Args:
            score: The current game score.
            round_number: The current round number.
            game_over: Flag indicating if the game has ended.
        """
        self._score = score
        self._round_number = round_number
        self._game_over = game_over

    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method processes any changes to the game state that occurred
        during the last game cycle, such as scoring points or advancing rounds.
        """
        # In a real implementation, this would update the game state based
        # on recent events like projectile hits, tank movements, etc.
        # For this minimal example, we'll just print a message indicating
        # that the state has been updated
        
        # Example state update logic:
        # - Check if any projectiles hit targets
        # - Update score accordingly
        # - Check win/lose conditions
        # - Advance round if needed
        
        print(f"Game state updated. Score: {self._score}, Round: {self._round_number}, Game Over: {self._game_over}")

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.

        Returns:
            A dictionary containing all relevant game state information.
        """
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over
        }

    def set_score(self, score: int) -> None:
        """
        Set the current game score.

        Args:
            score: The new score to set.
        """
        self._score = score

    def set_round_number(self, round_number: int) -> None:
        """
        Set the current round number.

        Args:
            round_number: The new round number to set.
        """
        self._round_number = round_number

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over flag.

        Args:
            game_over: The new game over state to set.
        """
        self._game_over = game_over