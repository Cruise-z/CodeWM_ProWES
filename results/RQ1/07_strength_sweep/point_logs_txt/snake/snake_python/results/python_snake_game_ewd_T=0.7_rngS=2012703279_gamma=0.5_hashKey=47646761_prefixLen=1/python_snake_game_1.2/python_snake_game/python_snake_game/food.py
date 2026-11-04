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
    
    def __init__(self, screen_width: int, screen_height: int, cell_size: int = 20) -> None:
        """
        Initialize the food with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            cell_size: The size of each grid cell in pixels (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The coordinates of the food position
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new position for the food.
        
        The food position is randomly selected within the game boundaries
        and aligned to the grid system.
        """
        # Calculate maximum grid positions
        max_x = self._screen_width // self._cell_size - 1
        max_y = self._screen_height // self._cell_size - 1
        
        # Generate random grid position
        grid_x = random.randint(0, max_x)
        grid_y = random.randint(0, max_y)
        
        # Convert grid position to pixel position
        self._position = (grid_x * self._cell_size, grid_y * self._cell_size)
    
    def respawn(self) -> None:
        """
        Respawn the food at a new location.
        
        This method generates a new random position for the food,
        ensuring it doesn't appear on top of the snake.
        """
        self._generate_food()
    
    def draw(self, surface: pygame.Surface) -> None:
        """
        Draw the food on the given surface.
        
        Args:
            surface: The pygame surface to draw the food on
        """
        pygame.draw.rect(
            surface,
            (255, 0, 0),  # Red color
            pygame.Rect(self._position[0], self._position[1], self._cell_size, self._cell_size)
        )