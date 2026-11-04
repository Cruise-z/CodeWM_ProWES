"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, segment_size: int = 20) -> None:
        """
        Initialize the food with a segment size.
        
        Args:
            segment_size: The width and height of each food segment
        """
        self.segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it gets generated on first call

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food
        """
        return self._position

    def generate_food(self, bounds: Tuple[int, int], 
                      snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            bounds: The (width, height) of the game area
            snake_segments: List of tuples representing snake segment positions
        """
        if not self._is_eaten:
            return
            
        width, height = bounds
        grid_width = width // self.segment_size
        grid_height = height // self.segment_size
        
        # Create a set of all snake positions for quick lookup
        snake_positions = set(snake_segments)
        
        # Keep generating until we find a non-overlapping position
        while True:
            # Generate random position in grid coordinates
            grid_x = random.randint(0, grid_width - 1)
            grid_y = random.randint(0, grid_height - 1)
            
            # Convert back to pixel coordinates
            pixel_x = grid_x * self.segment_size
            pixel_y = grid_y * self.segment_size
            
            # Check if this position is not occupied by the snake
            if (pixel_x, pixel_y) not in snake_positions:
                self._position = (pixel_x, pixel_y)
                self._is_eaten = False
                break

    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def consume(self) -> None:
        """
        Mark the food as eaten.
        """
        self._is_eaten = True

    def reset(self) -> None:
        """
        Reset the food to an eaten state.
        """
        self._is_eaten = True