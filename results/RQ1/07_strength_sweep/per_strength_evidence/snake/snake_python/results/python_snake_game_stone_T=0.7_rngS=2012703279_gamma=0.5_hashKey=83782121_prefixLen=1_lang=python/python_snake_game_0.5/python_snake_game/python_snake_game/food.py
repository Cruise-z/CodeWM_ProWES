"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation and
positioning of food items that the snake can eat to grow.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    Food items appear randomly on the game board and can be eaten by the snake
    to increase its length and score.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The (width, height) of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    def _generate_food(self) -> None:
        """
        Generate a new food position randomly on the grid.
        
        The food position is chosen such that it does not overlap with
        the snake's current segments.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        self._position = (
            random.randint(0, grid_width - 1) * self._segment_size,
            random.randint(0, grid_height - 1) * self._segment_size
        )

    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self._position

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if food position overlaps with any snake segment
            if self._position not in snake_segments:
                break