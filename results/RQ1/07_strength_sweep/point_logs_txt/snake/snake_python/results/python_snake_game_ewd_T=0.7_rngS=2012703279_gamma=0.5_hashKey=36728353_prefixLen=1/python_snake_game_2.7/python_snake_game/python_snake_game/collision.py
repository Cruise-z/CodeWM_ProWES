"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    that occur during gameplay such as snake-food, snake-boundary, and 
    snake-self collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: Current position of the snake head (x, y)
            food_position: Current position of the food (x, y)
            
        Returns:
            True if snake head and food positions match, False otherwise
        """
        return snake_head == food_position
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundary.
        
        Args:
            snake_head: Current position of the snake head (x, y)
            
        Returns:
            True if head is outside the grid boundaries, False otherwise
        """
        head_x, head_y = snake_head
        grid_width, grid_height = self._grid_size
        
        # Check if head position is outside the grid
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                            snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head has collided with its own body.
        
        Args:
            snake_head: Current position of the snake head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if head collides with any body segment, False otherwise
        """
        # Exclude the head from the body segments check
        body_segments = snake_segments[1:]
        
        # Check if head position matches any body segment position
        return snake_head in body_segments