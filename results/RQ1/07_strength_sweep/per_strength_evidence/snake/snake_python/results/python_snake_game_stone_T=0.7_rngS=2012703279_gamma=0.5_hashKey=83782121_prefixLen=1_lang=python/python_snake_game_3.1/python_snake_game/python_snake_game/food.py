"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the game.
    
    The food is a single point that appears randomly on the game board.
    When the snake eats the food, it grows and new food is generated.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the food with board dimensions.
        
        Args:
            board_width: The width of the game board in pixels
            board_height: The height of the game board in pixels
        """
        self._board_width = board_width
        self._board_height = board_height
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten: bool = True

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) position of the food
        """
        return self._position

    @property
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't collide with the snake.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within board boundaries
            x = random.randint(0, (self._board_width // 10) - 1) * 10
            y = random.randint(0, (self._board_height // 10) - 1) * 10
            
            # Check if this position collides with any snake segment
            collision = False
            for segment in snake_segments:
                if segment == (x, y):
                    collision = True
                    break
            
            # If no collision, set this as our food position
            if not collision:
                self._position = (x, y)
                self._is_eaten = False
                break

    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This indicates that a new food item should be generated.
        """
        self._is_eaten = True