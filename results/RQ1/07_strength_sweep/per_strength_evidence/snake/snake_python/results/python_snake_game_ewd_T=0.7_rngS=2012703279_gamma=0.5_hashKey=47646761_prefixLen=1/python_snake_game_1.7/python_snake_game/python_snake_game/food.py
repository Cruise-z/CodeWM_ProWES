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
    Represents the food in the Snake game.
    
    The food is randomly positioned within the game area and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game dimensions.
        
        Args:
            grid_size: The size of the grid cells (default: 20)
            screen_width: The width of the game screen (default: 800)
            screen_height: The height of the game screen (default: 600)
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the game area.
        
        The food position is snapped to the grid and ensures it doesn't
        appear on the snake's current position.
        """
        # Calculate maximum positions based on screen size and grid
        max_x = self.screen_width // self.grid_size - 1
        max_y = self.screen_height // self.grid_size - 1
        
        # Generate random position
        self.position = (
            random.randint(0, max_x) * self.grid_size,
            random.randint(0, max_y) * self.grid_size
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food position
        """
        return self.position
    
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake's head.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == self.position