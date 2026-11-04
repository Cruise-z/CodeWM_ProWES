"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food (x, y)
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position within the grid.
        
        The position is chosen randomly such that it doesn't overlap
        with the snake's current segments.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, ensuring it doesn't overlap with snake.
        
        Args:
            snake_segments: List of tuples representing snake segments
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break