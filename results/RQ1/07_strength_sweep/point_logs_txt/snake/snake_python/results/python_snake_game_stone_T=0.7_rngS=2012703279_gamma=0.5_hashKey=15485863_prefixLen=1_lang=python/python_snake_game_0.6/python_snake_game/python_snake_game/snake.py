"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]], 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake segments
            segment_size: Size of each snake segment in pixels
        """
        self._segments = initial_position
        self._segment_size = segment_size
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing snake segments
        """
        return self._segments.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position
        """
        return self._segments[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Update segments: remove tail and add new head
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake length by one segment.
        """
        # Add a new segment at the position of the current tail
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new movement direction
            
        Note:
            The snake cannot reverse direction (e.g., from right to left).
        """
        # Prevent reversing direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def get_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get the pygame rectangle representation of a segment at given position.
        
        Args:
            position: Tuple (x, y) representing the segment position
            
        Returns:
            pygame.Rect object representing the segment
        """
        x, y = position
        return pygame.Rect(x, y, self._segment_size, self._segment_size)
    
    def get_body_rects(self) -> List[pygame.Rect]:
        """
        Get pygame rectangle representations for all snake segments.
        
        Returns:
            List of pygame.Rect objects for each segment
        """
        return [self.get_rect(segment) for segment in self._segments]