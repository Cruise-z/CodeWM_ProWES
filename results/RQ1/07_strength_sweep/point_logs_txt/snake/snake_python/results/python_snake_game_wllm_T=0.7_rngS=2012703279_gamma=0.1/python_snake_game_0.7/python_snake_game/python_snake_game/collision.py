"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including boundary collisions,
    self-collision, and food collection.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_boundary_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            
        Returns:
            True if the head is outside the game boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False
    
    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The x, y coordinates of the snake's head
            food_position: The x, y coordinates of the food
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position