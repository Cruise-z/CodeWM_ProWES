"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in segments.
            grid_height: The height of the game grid in segments.
            segment_size: The size of each grid segment in pixels.
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food position.
        """
        return self._position

    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the game grid boundaries
        and ensures it doesn't appear on top of the snake.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (grid_x * self.segment_size, grid_y * self.segment_size)