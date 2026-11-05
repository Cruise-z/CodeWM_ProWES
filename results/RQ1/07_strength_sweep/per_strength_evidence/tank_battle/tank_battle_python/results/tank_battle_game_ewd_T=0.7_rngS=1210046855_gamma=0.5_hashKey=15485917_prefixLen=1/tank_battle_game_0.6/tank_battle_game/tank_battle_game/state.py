"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of game information such as scores, rounds, and game status.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state in the tank battle game.
    
    This class handles updating and maintaining game state information
    including scores, round counts, and game status flags.
    """

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up default game state parameters including score, round count,
        and game status indicators.
        """
        self._score = 0
        self._round = 1
        self._game_over = False
        self._winner = None

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs necessary state transitions and updates
        including score adjustments, round progression, and game end conditions.
        """
        # In a more complex implementation, this would contain logic
        # for updating scores, checking win/lose conditions, etc.
        # For now, we'll just print a message to indicate state update
        print(f"Updating game state - Score: {self._score}, Round: {self._round}, Game Over: {self._game_over}")

    def get_state(self) -> Dict[str, Any]:
        """
        Retrieve the current game state as a dictionary.
        
        Returns:
            A dictionary containing all current game state information.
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
            score: The new score value to set.
        """
        self._score = score

    def set_round(self, round_num: int) -> None:
        """
        Set the current round number.
        
        Args:
            round_num: The new round number to set.
        """
        self._round = round_num

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: Boolean indicating if the game is over.
        """
        self._game_over = game_over

    def set_winner(self, winner: str) -> None:
        """
        Set the game winner.
        
        Args:
            winner: The name or identifier of the winning player/team.
        """
        self._winner = winner