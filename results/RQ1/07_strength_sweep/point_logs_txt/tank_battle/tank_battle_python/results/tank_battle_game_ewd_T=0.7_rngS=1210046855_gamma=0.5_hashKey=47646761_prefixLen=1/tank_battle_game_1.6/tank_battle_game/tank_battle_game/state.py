"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Game state class for managing the overall game state.
    
    This class handles updating and maintaining the game's state information
    such as scores, round information, and game progress.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'round': 1,
            'game_over': False,
            'winner': None
        }

    def update(self) -> None:
        """
        Update the game state.
        
        This method should be called each frame to update game state information
        such as scores, round numbers, and game progress indicators.
        """
        # In a more complex game, this might:
        # - Update scores based on kills
        # - Increment round counters
        # - Check win/lose conditions
        # - Update UI elements
        
        # For now, we'll just ensure the state is updated
        # This placeholder can be expanded with actual game logic
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information
        """
        return self._game_data.copy()

    def set_state(self, data: Dict[str, Any]) -> None:
        """
        Set the game state with provided data.
        
        Args:
            data: Dictionary containing game state information to set
        """
        self._game_data.update(data)

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._game_data['score'] += points

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current game score
        """
        return self._game_data['score']

    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._game_data['round'] += 1

    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._game_data['round']

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True if game is over, False otherwise
        """
        self._game_data['game_over'] = game_over

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_data['game_over']

    def set_winner(self, winner: str) -> None:
        """
        Set the game winner.
        
        Args:
            winner: Name or identifier of the winning player/team
        """
        self._game_data['winner'] = winner

    def get_winner(self) -> str:
        """
        Get the game winner.
        
        Returns:
            Name or identifier of the winning player/team, or None if no winner
        """
        return self._game_data['winner']