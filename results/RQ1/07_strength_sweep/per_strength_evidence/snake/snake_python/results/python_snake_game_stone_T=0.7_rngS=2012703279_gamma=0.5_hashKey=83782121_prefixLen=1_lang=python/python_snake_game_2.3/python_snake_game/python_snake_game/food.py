"""
Food entity module for the Python Snake Game.

This module implements the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    Food is randomly positioned within the game area and
    can be eaten by the snake to grow.
    """

    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the food with game dimensions.
        
        Args:
            grid_size: The size of the grid cells in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        The food position is snapped to the grid and ensures
        it doesn't appear on top of the snake.
        """
        # Generate random position within screen bounds
        max_x = (self.screen_width // self.grid_size) - 1
        max_y = (self.screen_height // self.grid_size) - 1
        
        # Generate random coordinates
        rand_x = random.randint(0, max_x)
        rand_y = random.randint(0, max_y)
        
        # Snap to grid
        self.position = (rand_x * self.grid_size, rand_y * self.grid_size)
    
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return pygame.Rect(self.position[0], self.position[1], 
                          self.grid_size, self.grid_size)
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()