"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
scenarios including snake-wall collisions and snake-food collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Python Snake Game.
    
    This class provides methods to check for various types of collisions
    that can occur during gameplay, such as wall collisions, self-collisions,
    and food collisions.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the collision detector with screen dimensions.
        
        Args:
            screen_size: Tuple of (width, height) representing the game screen dimensions
        """
        self._screen_size = screen_size

    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: Tuple of (x, y) coordinates for the snake's head
            
        Returns:
            True if the head is outside the screen boundaries, False otherwise
        """
        head_x, head_y = head_position
        screen_width, screen_height = self._screen_size
        
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)

    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of (x, y) tuples representing all snake segments
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        if len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False

    def check_food_collision(self, food_position: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            food_position: Tuple of (x, y) coordinates for the food position
            snake_segments: List of (x, y) tuples representing all snake segments
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        if not snake_segments:
            return False
            
        return snake_segments[0] == food_position