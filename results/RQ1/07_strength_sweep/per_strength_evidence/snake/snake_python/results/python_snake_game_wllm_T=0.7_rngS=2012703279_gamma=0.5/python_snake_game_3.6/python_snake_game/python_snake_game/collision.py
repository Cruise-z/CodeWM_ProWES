"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the snake game.
    
    Provides methods to check collisions between the snake and food,
    as well as collisions with game boundaries.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with screen and segment sizes.
        
        Args:
            screen_size: The dimensions of the game screen (width, height)
            segment_size: The width and height of each snake/food segment
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_segments: List of current snake segment positions
            food_position: Position of the food
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        return head == food_position
        
    def check_boundary_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with the game boundaries.
        
        Args:
            snake_segments: List of current snake segment positions
            
        Returns:
            True if the snake's head hits a boundary, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        head_x, head_y = head
        screen_width, screen_height = self.screen_size
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_segments: List of current snake segment positions
            
        Returns:
            True if the snake's head collides with any part of its body, False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding head itself)
        return head in snake_segments[1:]