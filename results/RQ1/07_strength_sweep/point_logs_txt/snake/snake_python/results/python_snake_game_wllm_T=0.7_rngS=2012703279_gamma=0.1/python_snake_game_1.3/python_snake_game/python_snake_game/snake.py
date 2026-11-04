"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The coordinates of the snake's head (x, y)
        """
        return self._segments[0]
    
    @property
    def length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake
        """
        return len(self._segments)
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's position.
        The head moves according to the current direction, and all other segments
        follow the previous segment.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Shift all segments to follow the previous one
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake's length by one.
        """
        # Add a new segment at the position of the current tail
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy are -1, 0, or 1
        """
        # Prevent 180-degree turns (can't reverse into yourself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            A list of tuples representing the positions of each segment
        """
        return self._segments.copy()
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: The position to check for collision
            
        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._segments
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any part of its body, False otherwise
        """
        return self.check_collision(self.head)