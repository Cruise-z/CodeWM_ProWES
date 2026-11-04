"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the overall game state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically check for win/lose conditions,
        update scores, manage round progression, etc.
        """
        # In a more complex implementation, this might:
        # - Check if any tank has been destroyed
        # - Update score based on hits
        # - Advance to next round if needed
        # - Determine game over conditions
        
        # For now, we'll just increment the round counter
        self._game_state["round"] += 1

    @property
    def game_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state information.
        """
        return self._game_state

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score value.
        """
        return self._game_state["score"]

    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score: New score value to set.
        """
        self._game_state["score"] = score

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_state["game_over"]

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: New game over status (True or False).
        """
        self._game_state["game_over"] = game_over

    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            The winner identifier, or None if no winner yet.
        """
        return self._game_state["winner"]

    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: Identifier of the winning player/team.
        """
        self._game_state["winner"] = winner