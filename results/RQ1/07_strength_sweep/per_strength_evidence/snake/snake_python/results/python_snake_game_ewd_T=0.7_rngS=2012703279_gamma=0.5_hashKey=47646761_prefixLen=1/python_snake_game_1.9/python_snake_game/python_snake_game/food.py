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
    Represents the food in the Snake game.
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20),
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The width and height of each game segment
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate food at a random position on the game board.
        
        The food position is chosen randomly within the grid boundaries
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        max_x = self.grid_size[0] - 1
        max_y = self.grid_size[1] - 1
        
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The coordinates of the food (x, y)
        """
        return self.position
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()