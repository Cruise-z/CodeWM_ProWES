"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game grid.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the game.
    
    The food appears at random positions within the game grid
    and is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()

    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location.
        
        The food position is chosen such that it does not appear
        on top of the snake's current segments.
        """
        # Generate random position within the grid
        grid_width, grid_height = self.grid_size
        max_x = grid_width // self.segment_size - 1
        max_y = grid_height // self.segment_size - 1
        
        # Generate a random position
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self.position not in snake_segments:
                break

    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        x, y = self.position
        return pygame.Rect(x, y, self.segment_size, self.segment_size)