"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the snake game.
    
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
        
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        screen_width, screen_height = self.screen_size
        
        # Check if head position is outside screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with any part of its body.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            segments: List of all current snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking against the head itself (index 0)
        for i, segment in enumerate(segments):
            if i > 0 and segment == head_position:
                return True
        return False
        
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with food.
        
        Args:
            head_position: The x, y coordinates of the snake's head
            food_position: The x, y coordinates of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position