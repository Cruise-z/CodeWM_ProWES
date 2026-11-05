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
        
        Updates the positions of all segments based on the current direction.
        """
        # Get the current head position
        head_x, head_y = self.head
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head position at the beginning of the segments list
        self._segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless we're growing)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position.
        """
        # Get the current tail position
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def check_collision(self, other_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any given positions.
        
        Args:
            other_positions: List of positions to check against
            
        Returns:
            True if the snake's head collides with any position, False otherwise
        """
        head = self.head
        return head in other_positions
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake's head collides with any of its own segments.
        
        Returns:
            True if the snake's head collides with itself, False otherwise
        """
        head = self.head
        # Skip checking the head against itself
        segments_without_head = self._segments[1:]
        return head in segments_without_head
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The x, y coordinates of the snake's head
        """
        self.direction = (1, 0)  # Start moving right
        self._segments = [initial_position]