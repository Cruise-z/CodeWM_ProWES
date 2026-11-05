"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game controller that manages the game state and flow.
    
    This class coordinates the snake movement, food generation, and collision
    detection to create the complete Snake game experience.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake([(grid_width // 2, grid_height // 2)])
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution
        """
        # For now, just initialize the food and return success
        # In a full implementation, this would contain the main game loop
        self._food.generate_food(self._snake.segments)
        return "success"
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_position = self._snake.head
        
        # Check wall collision
        if self._collision.check_wall_collision(head_position):
            self._game_over = True
            return
        
        # Check self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
        
        # Check food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 10
            self._food.generate_food(self._snake.segments)
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction
        """
        self._snake.change_direction(direction)
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake([(self._grid_width // 2, self._grid_height // 2)])
        self._food = Food(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0