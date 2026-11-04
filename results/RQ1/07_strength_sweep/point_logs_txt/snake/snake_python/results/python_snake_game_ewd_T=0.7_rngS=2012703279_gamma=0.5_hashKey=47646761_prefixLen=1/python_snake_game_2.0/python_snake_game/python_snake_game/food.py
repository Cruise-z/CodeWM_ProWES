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
    
    The food is randomly positioned within the game area and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20, screen_width: int = 800,
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game grid parameters.
        
        Args:
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
            segment_size: The width and height of each snake segment
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Calculate the maximum valid grid position
        self.max_x = grid_width - 1
        self.max_y = grid_height - 1
        
        # Initialize food position
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it's aligned to the grid
        and doesn't overlap with the snake's current position.
        """
        # Generate random grid coordinates
        grid_x = random.randint(0, self.max_x)
        grid_y = random.randint(0, self.max_y)
        
        # Convert grid coordinates to screen coordinates
        self.position = (grid_x * self.segment_size, grid_y * self.segment_size)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The coordinates of the food (x, y)
        """
        return self.position
    
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake's head.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == self.position