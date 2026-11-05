"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling game states,
event processing, and coordinating between different game components.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, processes events, updates game objects,
    and handles the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._score = 0
        self._game_over = False
        self._running = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game ends or user quits.
        
        Returns:
            str: Game status message indicating the outcome
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for frame rate control
        clock = pygame.time.Clock()
        
        # Game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state if not game over
            if not self._game_over:
                self._update_game_state()
            
            # Render the game
            self._render(screen, cell_size)
            
            # Control frame rate
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game status
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game exited normally"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to change snake direction.
        
        Args:
            key: The pressed key
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_collision(self._snake, self._food):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Regenerate food at new position
            self._food.regenerate_food(self._snake.get_segments())
        
        # Check for game over conditions
        if self._collision.check_game_over(self._snake):
            self._game_over = True
    
    def _render(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
            cell_size: Size of each grid cell in pixels
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            x, y = segment
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (x * cell_size, y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_x * cell_size, food_y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()