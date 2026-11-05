"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is a single item that appears randomly in the game world
    and is consumed by the snake to grow.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The width and height of each grid segment
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it does not overlap with
        the snake's current body segments.
        """
        # Generate random grid coordinates
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (
            grid_x * self._segment_size,
            grid_y * self._segment_size
        )
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position, ensuring it doesn't collide with snake.
        
        Args:
            snake_body: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break