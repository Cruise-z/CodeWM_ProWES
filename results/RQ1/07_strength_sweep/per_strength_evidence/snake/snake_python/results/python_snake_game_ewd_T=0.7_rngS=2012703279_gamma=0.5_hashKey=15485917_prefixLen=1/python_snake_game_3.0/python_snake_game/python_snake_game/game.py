"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
various components of the snake game including the snake, food,
and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 grid_width: int = 20, 
                 grid_height: int = 15,
                 initial_snake_position: Tuple[int, int] = (10, 7),
                 initial_snake_length: int = 3,
                 game_speed: int = 100) -> None:
        """
        Initialize the Game with default parameters.
        
        Args:
            grid_width: Width of the game grid (default: 20)
            grid_height: Height of the game grid (default: 15)
            initial_snake_position: Starting position of the snake (default: (10, 7))
            initial_snake_length: Initial length of the snake (default: 3)
            game_speed: Speed of the game loop in milliseconds (default: 100)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._game_speed = game_speed
        
        # Initialize game components
        self._snake = Snake(initial_snake_position, initial_snake_length)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the outcome of the game ("game_over" or "quit")
        """
        # Initialize pygame display
        pygame.display.set_caption("Snake Game")
        screen = pygame.display.set_mode(
            (self._grid_width * 20, self._grid_height * 20)
        )
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                    return "quit"
                
                # Handle keyboard input for direction changes
                if event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            head_position = self._snake.head
            snake_body = self._snake.body
            
            # Check wall collision
            if self._collision.check_wall_collision(head_position):
                self._game_over = True
                return "game_over"
            
            # Check self collision
            if self._collision.check_self_collision(head_position, snake_body):
                self._game_over = True
                return "game_over"
            
            # Check food collision
            food_position = self._food.position
            if self._collision.check_food_collision(head_position, food_position):
                # Grow the snake and generate new food
                self._snake.grow()
                self._score += 1
                self._food.generate_food(snake_body)
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in snake_body:
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
                )
            
            # Draw food
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_position[0] * 20, food_position[1] * 20, 20, 20)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(1000 // self._game_speed)
        
        return "game_over"
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over