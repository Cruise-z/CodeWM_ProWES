"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation and positioning
of food items that the snake can consume to grow.
"""

import random
from typing import Tuple
from pygame import Vector2


class Food:
    """
    Represents a food item in the Snake Game.
    
    The food item appears at random positions on the game grid and can be eaten
    by the snake to increase its size and score.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Food with a given grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_size = grid_size
        self._position: Vector2 = Vector2(0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Vector2:
        """
        Get the current position of the food.
        
        Returns:
            Vector2: The position of the food item.
        """
        return self._position.copy()
    
    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location within the grid.
        
        The food position is chosen such that it does not overlap with the
        snake's current segments.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self._grid_size[0] - 1)
        y = random.randint(0, self._grid_size[1] - 1)
        self._position = Vector2(x, y)
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, ensuring it doesn't overlap with snake.
        
        Args:
            snake_segments: List of Vector2 positions representing snake segments.
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            # Check if generated position overlaps with any snake segment
            if self._position not in snake_segments:
                break