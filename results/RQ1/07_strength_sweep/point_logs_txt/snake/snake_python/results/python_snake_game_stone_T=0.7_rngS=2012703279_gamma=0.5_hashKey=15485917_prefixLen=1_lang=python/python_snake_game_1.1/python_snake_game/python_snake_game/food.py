"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items that the snake can eat.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food is a single item that appears randomly on the game board
    and can be eaten by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it does not overlap with
        the snake's current segments.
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
        
    def generate_food(self, snake_positions: list) -> None:
        """
        Generate new food at a random position that doesn't collide with snake.
        
        Args:
            snake_positions: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self.position not in snake_positions:
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position