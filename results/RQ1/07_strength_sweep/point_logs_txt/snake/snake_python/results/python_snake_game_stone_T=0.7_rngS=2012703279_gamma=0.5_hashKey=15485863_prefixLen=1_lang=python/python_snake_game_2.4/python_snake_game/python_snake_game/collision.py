"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-wall collisions, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The width and height of each grid segment
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision occurs, False otherwise
        """
        return snake_head == food_position
    
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            
        Returns:
            True if collision occurs with wall, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside grid bounds
        return (head_x < 0 or head_x >= self._grid_width * self._segment_size or
                head_y < 0 or head_y >= self._grid_height * self._segment_size)
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            snake_body: List of (x, y) coordinates representing snake segments
            
        Returns:
            True if collision occurs with self, False otherwise
        """
        # Check if head collides with any body segment except the head itself
        body_without_head = snake_body[1:]
        return snake_head in body_without_head