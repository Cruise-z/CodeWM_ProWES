"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (segment_size, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head segment moves according to the current direction,
        and all other segments follow the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0]
        new_head_y = head_y + self.direction[1]
        
        # Insert new head at the beginning of the segments list
        self.segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment to maintain snake length
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self.segments[-1]
        
        # Add a new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self.segments[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake body segments except the head.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self.segments[1:]
        
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments including head and body.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments[:]
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any body segment, False otherwise
        """
        head = self.get_head_position()
        body = self.get_body_positions()
        
        return head in body
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self.segments = [initial_position]
        self.direction = (self.segment_size, 0)