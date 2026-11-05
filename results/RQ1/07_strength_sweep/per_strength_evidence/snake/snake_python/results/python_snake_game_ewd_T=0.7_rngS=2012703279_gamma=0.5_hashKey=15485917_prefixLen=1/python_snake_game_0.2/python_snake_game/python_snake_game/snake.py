"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to player input.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self._segments.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Update segments: remove tail and add new head
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment,
        effectively increasing the snake's length by one.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add a new segment at the same position as the tail
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if the given position collides with any part of the snake.
        
        Args:
            position: The position to check for collision
            
        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._segments
    
    def is_out_of_bounds(self, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake's head is outside the game boundaries.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if the snake's head is out of bounds, False otherwise
        """
        head_x, head_y = self.head
        
        return (
            head_x < 0 or 
            head_x >= screen_width or 
            head_y < 0 or 
            head_y >= screen_height
        )