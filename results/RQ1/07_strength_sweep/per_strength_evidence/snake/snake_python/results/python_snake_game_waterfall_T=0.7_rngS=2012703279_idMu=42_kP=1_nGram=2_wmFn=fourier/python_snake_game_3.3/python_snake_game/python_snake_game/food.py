"""
Food entity implementation for the Snake Game.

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
                 segment_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with grid and screen dimensions.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The width and height of each grid cell
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Calculate the maximum valid x and y positions based on screen size
        self.max_x = screen_width - segment_size
        self.max_y = screen_height - segment_size
        
        # Initialize food position
        self.position: Tuple[int, int] = (0, 0)
        self.randomize_position()
        
    def randomize_position(self) -> None:
        """
        Generate a new random position for the food within the game bounds.
        
        The position is constrained to be within the screen boundaries
        and aligned to the grid system.
        """
        # Calculate max grid positions
        max_grid_x = self.grid_width - 1
        max_grid_y = self.grid_height - 1
        
        # Generate random grid coordinates
        grid_x = random.randint(0, max_grid_x)
        grid_y = random.randint(0, max_grid_y)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food
        """
        return self.position
        
    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the food on the given Pygame surface.
        
        Args:
            screen: The Pygame surface to draw the food on
        """
        # Create a rectangle for the food
        food_rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.segment_size,
            self.segment_size
        )
        
        # Draw the food as a red square
        pygame.draw.rect(screen, (255, 0, 0), food_rect)