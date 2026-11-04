"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collision,
    snake-wall collision, and snake-self collision.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
    
    def check_food_collision(self, snake_segments: List[Tuple[int, int]], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_segments: List of snake segment positions
            food_position: Current position of the food
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_segments:
            return False
            
        head_position = snake_segments[0]
        return head_position == food_position
    
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has hit any wall boundary.
        
        Args:
            snake_head: Position of the snake's head
            
        Returns:
            True if head collides with any wall boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width * self._segment_size or
            head_y < 0 or head_y >= self._grid_height * self._segment_size):
            return True
            
        return False
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of snake segment positions
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False