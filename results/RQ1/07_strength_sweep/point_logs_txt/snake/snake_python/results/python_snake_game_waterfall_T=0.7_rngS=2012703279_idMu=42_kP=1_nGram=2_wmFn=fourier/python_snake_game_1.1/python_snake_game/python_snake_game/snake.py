"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake's head
            initial_direction: The initial direction of movement (dx, dy)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments = [initial_position]
        self._direction = initial_direction
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            A list of tuples representing the positions of each segment
        """
        return self._segments.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            A tuple representing the head position (x, y)
        """
        return self._segments[0]
    
    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current direction of the snake.
        
        Returns:
            A tuple representing the direction (dx, dy)
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment to follow the previous one,
        and moves the head according to the current direction.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Update segments - shift all positions one step forward
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        # Add a new segment at the position of the last segment
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as a tuple (dx, dy)
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self._direction = new_direction
    
    def get_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get a pygame.Rect object for a given position.
        
        Args:
            position: The position (x, y) to create a rectangle for
            
        Returns:
            A pygame.Rect object representing the segment at that position
        """
        x, y = position
        return pygame.Rect(x, y, self._segment_size, self._segment_size)