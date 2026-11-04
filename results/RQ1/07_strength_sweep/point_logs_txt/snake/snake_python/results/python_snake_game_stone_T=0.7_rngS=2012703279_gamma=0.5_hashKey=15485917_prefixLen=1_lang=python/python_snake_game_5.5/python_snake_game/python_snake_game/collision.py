"""
Collision detection module for the Snake game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-wall, and snake-self collisions.
    """

    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_segments: List[Tuple[int, int]]) -> dict:
        """
        Check for all types of collisions.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            snake_segments: List of all snake segment positions
            
        Returns:
            Dictionary containing collision status for different scenarios:
            - 'with_food': boolean indicating if snake ate food
            - 'with_wall': boolean indicating if snake hit wall
            - 'with_self': boolean indicating if snake hit itself
        """
        # Check if snake ate food
        with_food = snake_head == food_position
        
        # Check if snake hit wall
        with_wall = self._check_wall_collision(snake_head)
        
        # Check if snake hit itself
        with_self = self._check_self_collision(snake_head, snake_segments)
        
        return {
            'with_food': with_food,
            'with_wall': with_wall,
            'with_self': with_self
        }
        
    def _check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundary.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if head is outside game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self._screen_width or 
            head_y < 0 or head_y >= self._screen_height):
            return True
            
        return False
        
    def _check_self_collision(self, head_position: Tuple[int, int], 
                             snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head has collided with any of its own segments.
        
        Args:
            head_position: The current position of the snake's head
            snake_segments: List of all snake segment positions
            
        Returns:
            True if head collides with any body segment, False otherwise
        """
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head_position == segment:
                return True
        return False