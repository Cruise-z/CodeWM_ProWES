"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection logic.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the coordination between the snake, food, and 
    collision detection components to provide a complete gaming experience.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), cell_size: int = 20):
        """
        Initialize the game with default settings.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
            cell_size: The size of each grid cell in pixels.
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        self._game_over = False
        self._score = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score of the game.
        """
        return self._score

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen_width = self._grid_size[0] * self._cell_size
        screen_height = self._grid_size[1] * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game exited normally"

    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collision with food
        if self._collision.check_collision(self._snake.head, [self._food.position]):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for collision with itself
        if self._collision.check_collision(self._snake.head, self._snake.body[1:]):
            self._game_over = True

    def _draw(self, screen) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()