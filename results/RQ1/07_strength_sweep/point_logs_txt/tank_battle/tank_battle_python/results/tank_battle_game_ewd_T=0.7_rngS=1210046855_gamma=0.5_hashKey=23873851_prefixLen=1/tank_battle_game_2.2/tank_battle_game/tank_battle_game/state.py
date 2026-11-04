"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during gameplay.
"""

class State:
    """Manages the overall game state including scores, rounds, and game status."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, round number,
        and game status flags.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None

    def update(self) -> None:
        """
        Update the game state based on current game events.
        
        This method would typically be called each frame or game cycle to
        update scores, check win conditions, and manage game progression.
        """
        # In a real implementation, this would update the game state
        # based on recent actions, collisions, or game events
        # For now, we'll just ensure the state is consistent
        pass

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The winner of the game, or None if no winner yet.
        """
        return self._winner

    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score (int): The new score to set.
        """
        self._score = score

    def increment_round(self) -> None:
        """
        Increment the round number.
        """
        self._round_number += 1

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over

    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner (str): The name or identifier of the winning player/team.
        """
        self._winner = winner