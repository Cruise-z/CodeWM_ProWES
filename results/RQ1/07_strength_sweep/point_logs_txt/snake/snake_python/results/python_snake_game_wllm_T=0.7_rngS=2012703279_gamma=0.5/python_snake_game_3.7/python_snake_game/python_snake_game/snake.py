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
        Initialize the snake with a starting position and segment size.
        
        Args:
            initial_position: The x, y coordinates of the snake's head
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.direction = (1, 0)  # Start moving right
        self._segments: List[Tuple[int, int]] = [initial_position]
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of x, y coordinates representing each segment
        """
        return self._segments.copy()
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and 
        subsequent segments follow the previous segment's previous position.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Insert new head at the beginning of the segments list
        self._segments.insert(0, new_head)
        
        # Remove the tail segment (unless we're growing)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method is typically called when the snake eats food.
        """
        # Add a new segment at the same position as the tail
        tail = self._segments[-1]
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns (can't go backwards)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The new starting position for the snake
        """
        self.direction = (1, 0)  # Reset to moving right
        self._segments = [initial_position]