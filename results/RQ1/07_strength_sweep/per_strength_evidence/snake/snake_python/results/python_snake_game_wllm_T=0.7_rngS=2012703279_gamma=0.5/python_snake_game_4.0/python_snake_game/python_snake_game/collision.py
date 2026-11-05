"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the game.
    
    Provides methods to check collisions between the snake and food,
    as well as between the snake and game boundaries or itself.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with screen and segment dimensions.
        
        Args:
            screen_size: The width and height of the game screen
            segment_size: The width and height of each snake/food segment
        """
        self.screen_size = screen_size
        self.segment_size = segment_size
        
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the snake head and food positions match, False otherwise
        """
        return snake_head == food_position
        
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        screen_width, screen_height = self.screen_size
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    def check_self_collision(self, snake_head: Tuple[int, int], 
                            snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head collides with any part of its body.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all current snake segment positions
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        # Skip checking the head against itself
        body_segments = snake_segments[1:]
        
        return snake_head in body_segments