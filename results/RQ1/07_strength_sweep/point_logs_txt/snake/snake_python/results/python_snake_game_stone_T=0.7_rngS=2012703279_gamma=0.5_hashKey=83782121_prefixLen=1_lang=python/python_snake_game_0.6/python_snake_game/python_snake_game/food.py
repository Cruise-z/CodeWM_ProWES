"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake game.
    
    The food is randomly positioned within the game area and
    can be eaten by the snake to grow.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The (width, height) of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._segment_size = segment_size
        self._grid_width, self._grid_height = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen randomly within the game grid boundaries
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            grid_x * self._segment_size,
            grid_y * self._segment_size
        )

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food in pixels
        """
        return self._position

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding snake segments.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if position overlaps with any snake segment
            if self._position not in snake_segments:
                break