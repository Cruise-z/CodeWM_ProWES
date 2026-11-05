"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game components.
    
    This class handles game initialization, the main game loop, user input processing,
    game state updates, and rendering.
    """
    
    def __init__(self, board_width: int = 20, board_height: int = 15, 
                 initial_snake_length: int = 3, cell_size: int = 30):
        """
        Initialize the game with specified parameters.
        
        Args:
            board_width: Number of cells horizontally (default: 20)
            board_height: Number of cells vertically (default: 15)
            initial_snake_length: Initial length of the snake (default: 3)
            cell_size: Size of each game cell in pixels (default: 30)
        """
        # Game board dimensions
        self._board_width = board_width
        self._board_height = board_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(board_width // 2, board_height // 2),
            initial_length=initial_snake_length
        )
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        
        # Pygame window setup
        self._screen = None
        
    def _initialize_pygame(self) -> None:
        """Initialize Pygame and create the game window."""
        pygame.init()
        window_width = self._board_width * self._cell_size
        window_height = self._board_height * self._cell_size
        self._screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")
        
    def _handle_input(self) -> None:
        """Process user input for snake direction changes."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key presses to change snake direction
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
                    
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checking."""
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_self(self._snake) or
            self._collision.check_collision_with_boundaries(self._snake)):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
    def _render(self) -> None:
        """Render the current game state to the screen."""
        if not self._screen:
            return
            
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.get_segments():
            x, y = segment
            rect = pygame.Rect(
                x * self._cell_size,
                y * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
            
        # Draw the food
        food_x, food_y = self._food.get_position()
        food_rect = pygame.Rect(
            food_x * self._cell_size,
            food_y * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        self._initialize_pygame()
        
        # Game loop
        while not self._game_over:
            # Handle input events
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        return "game_over"