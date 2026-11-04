"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from python_snake_game.collision import Collision


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of body segments, each with a position.
    It can move in four directions and grow when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head.
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: str = "RIGHT"
        self._growth_pending: int = 0
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) positions representing each segment.
        """
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Position of the snake's head as (x, y).
        """
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The snake's head moves according to the current direction,
        and the tail is removed unless growth is pending.
        """
        if not self._body:
            return
            
        # Get current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        if self._direction == "UP":
            new_head = (head_x, head_y - 1)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 1)
        elif self._direction == "LEFT":
            new_head = (head_x - 1, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 1, head_y)
        else:
            # Invalid direction, don't move
            return
            
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._body.pop()
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction ("UP", "DOWN", "LEFT", or "RIGHT").
        """
        # Prevent 180-degree turns
        if (
            (new_direction == "UP" and self._direction != "DOWN") or
            (new_direction == "DOWN" and self._direction != "UP") or
            (new_direction == "LEFT" and self._direction != "RIGHT") or
            (new_direction == "RIGHT" and self._direction != "LEFT")
        ):
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow when it eats food. This increases the number
        of segments that won't be removed during the next move.
        """
        self._growth_pending += 1
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        if len(self._body) < 2:
            return False
            
        head = self._body[0]
        # Check if head collides with any body segment (excluding head itself)
        for segment in self._body[1:]:
            if head == segment:
                return True
        return False
    
    def check_collision_with_bounds(
        self, 
        width: int, 
        height: int
    ) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            width: The width of the game area.
            height: The height of the game area.
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise.
        """
        head_x, head_y = self._body[0]
        return (
            head_x < 0 or 
            head_x >= width or 
            head_y < 0 or 
            head_y >= height
        )
    
    def reset(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The position to reset the snake's head to.
        """
        self._body = [initial_position]
        self._direction = "RIGHT"
        self._growth_pending = 0