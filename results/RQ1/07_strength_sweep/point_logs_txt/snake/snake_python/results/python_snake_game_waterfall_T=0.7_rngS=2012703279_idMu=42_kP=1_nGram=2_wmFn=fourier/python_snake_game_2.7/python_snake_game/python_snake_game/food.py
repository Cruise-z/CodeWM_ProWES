"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation and
positioning of food items for the snake to consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly positioned on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The width and height of each grid cell
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.is_eaten: bool = True
        
    def generate_food(self, snake_positions: list) -> None:
        """
        Generate a new food position that doesn't overlap with the snake.
        
        Args:
            snake_positions: List of (x, y) positions occupied by the snake
        """
        if not snake_positions:
            # If no snake positions, place food anywhere
            self.position = (
                random.randint(0, self.grid_width - 1) * self.segment_size,
                random.randint(0, self.grid_height - 1) * self.segment_size
            )
            self.is_eaten = False
            return
            
        # Keep generating new positions until we find one not occupied by snake
        while True:
            new_x = random.randint(0, self.grid_width - 1) * self.segment_size
            new_y = random.randint(0, self.grid_height - 1) * self.segment_size
            new_position = (new_x, new_y)
            
            # Check if this position overlaps with any snake segment
            if new_position not in snake_positions:
                self.position = new_position
                self.is_eaten = False
                break
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position
    
    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten so that a new one will be generated.
        """
        self.is_eaten = True
    
    def is_food_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self.is_eaten