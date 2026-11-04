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
    
    Provides methods to check collisions between the snake and various game elements.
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
        
    def check_collision(self, snake_positions: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_positions: List of all snake segment positions
            food_position: Position of the food
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if not snake_positions:
            return False
            
        head_position = snake_positions[0]
        return head_position == food_position
        
    def check_wall_collision(self, snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_positions: List of all snake segment positions
            
        Returns:
            True if snake head hits wall, False otherwise
        """
        if not snake_positions:
            return False
            
        head_x, head_y = snake_positions[0]
        screen_width, screen_height = self.screen_size
        
        # Check if head position is outside screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    def check_self_collision(self, snake_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_positions: List of all snake segment positions
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        if len(snake_positions) < 2:
            return False
            
        head_position = snake_positions[0]
        body_positions = snake_positions[1:]
        
        return head_position in body_positions