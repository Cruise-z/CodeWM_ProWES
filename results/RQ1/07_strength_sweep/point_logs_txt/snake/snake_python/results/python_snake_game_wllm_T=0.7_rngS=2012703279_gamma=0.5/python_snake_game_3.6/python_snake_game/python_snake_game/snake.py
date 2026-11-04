"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and direction management.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake consists of a series of segments that move together.
    It can grow when it eats food and changes direction based on user input.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake's head
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.direction = (1, 0)  # Start moving right
        self._segments: List[Tuple[int, int]] = [initial_position]
        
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
            A list of tuples representing the positions of all snake segments
        """
        return self._segments.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        follows by removing the last segment.
        """
        if not self._segments:
            return
            
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position to the beginning of the segments list
        self._segments.insert(0, new_head)
        
        # Remove the tail segment (last element) to maintain snake length
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake's length.
        """
        if not self._segments:
            return
            
        # Add a new segment at the position of the current tail
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns (can't move opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: The position to check for collision
            
        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._segments
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position for the reset snake
        """
        self.direction = (1, 0)
        self._segments = [initial_position]