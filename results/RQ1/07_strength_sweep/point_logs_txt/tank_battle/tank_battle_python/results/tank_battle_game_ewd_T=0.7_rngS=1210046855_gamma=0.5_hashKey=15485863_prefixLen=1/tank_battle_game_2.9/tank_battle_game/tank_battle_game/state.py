"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class provides methods to update and manage the overall game state
    including scores, round information, and game status.
    """
    
    def __init__(self, initial_score: int = 0, round_number: int = 1) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            initial_score: Initial score for the game (default: 0)
            round_number: Starting round number (default: 1)
        """
        self._score: int = initial_score
        self._round_number: int = round_number
        self._game_over: bool = False
        self._winner: str = ""
        
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method should be called regularly during the game loop to
        handle state transitions and updates.
        """
        # In a more complex implementation, this would contain logic
        # for updating scores, checking win conditions, etc.
        pass
        
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score
        """
        return self._score
        
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
        
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
        
    def set_game_over(self, winner: str = "") -> None:
        """
        Set the game as over with an optional winner.
        
        Args:
            winner: Name or identifier of the winning player/team (default: "")
        """
        self._game_over = True
        self._winner = winner
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_over
        
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: Winner of the game, empty string if no winner
        """
        return self._winner
        
    def get_state_dict(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dict[str, Any]: Dictionary containing current game state
        """
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over,
            "winner": self._winner
        }