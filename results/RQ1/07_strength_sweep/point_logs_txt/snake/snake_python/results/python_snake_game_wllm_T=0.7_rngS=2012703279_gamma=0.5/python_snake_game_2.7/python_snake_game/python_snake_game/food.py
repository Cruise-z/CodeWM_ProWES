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
    
    The food appears at random locations on the game grid and
    is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't collide with the snake.
        
        Args:
            snake_segments: List of (x, y) positions occupied by the snake
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            # Generate random position within the grid
            x = random.randint(0, self.grid_size[0] - 1)
            y = random.randint(0, self.grid_size[1] - 1)
            
            # Convert grid coordinates to pixel coordinates
            self.position = (x * self.segment_size, y * self.segment_size)
            
            # Check if this position is already occupied by the snake
            if self.position not in snake_segments:
                break
        
        # Mark food as not eaten
        self._is_eaten = False

    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten

    def reset_eaten(self) -> None:
        """
        Reset the eaten status of the food.
        """
        self._is_eaten = True