"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake
    and food, as well as between the snake and the boundaries or itself.
    """

    @staticmethod
    def check_collision(snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int],
                       segment_size: int) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_segments: List of snake segment positions
            food_position: Position of the food
            segment_size: Size of each snake segment
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        head_position = snake_segments[0]
        return head_position == food_position
    
    @staticmethod
    def check_wall_collision(head_position: Tuple[int, int], 
                           grid_dimensions: Tuple[int, int],
                           segment_size: int) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            head_position: Position of the snake's head
            grid_dimensions: Dimensions of the game grid (width, height)
            segment_size: Size of each snake segment
            
        Returns:
            True if the snake hits a wall, False otherwise
        """
        head_x, head_y = head_position
        grid_width, grid_height = grid_dimensions
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= grid_width * segment_size or
                head_y < 0 or head_y >= grid_height * segment_size)
    
    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_segments: List of snake segment positions
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        head_position = snake_segments[0]
        # Check if head position matches any other segment position
        return head_position in snake_segments[1:]