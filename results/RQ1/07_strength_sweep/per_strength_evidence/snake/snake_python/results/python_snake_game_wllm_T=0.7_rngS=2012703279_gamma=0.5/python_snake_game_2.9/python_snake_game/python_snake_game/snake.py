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
        self.next_direction = self.direction
        self.segments: List[Tuple[int, int]] = [initial_position]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the positions of all segments based on the current direction.
        """
        # Update direction to next direction
        self.direction = self.next_direction
        
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head position at the beginning of the segments list
        self.segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless we're growing)
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position.
        """
        # Get the current tail position
        tail_x, tail_y = self.segments[-1]
        
        # Add a new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction if it's not opposite to current direction.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.next_direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the head segment
        """
        return self.segments[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all body segments except the head.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self.segments[1:]
        
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all segments (head and body).
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments[:]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        head = self.get_head_position()
        body_segments = self.get_body_positions()
        
        return head in body_segments
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position for the reset snake
        """
        self.direction = (1, 0)
        self.next_direction = self.direction
        self.segments = [initial_position]