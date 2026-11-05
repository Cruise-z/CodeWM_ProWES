"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles game events and updates the game state.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 20, initial_speed: int = 100):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            cell_size: Size of each cell in pixels
            initial_speed: Initial game speed in milliseconds per move
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state variables
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        self._last_move_time = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score
        """
        return self._score
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state, and manages
        rendering. Continues until game over condition is met.
        
        Returns:
            str: Game status message
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for frame rate control
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(60)  # Cap at 60 FPS
            
        # Clean up
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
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
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions, and handling
        food consumption.
        """
        # Get current time
        current_time = pygame.time.get_ticks()
        
        # Control snake movement speed
        if current_time - self._last_move_time > self._speed:
            # Move the snake
            self._snake.move()
            
            # Check for collision with food
            if self._collision.check_collision(self._snake, self._food):
                # Grow the snake and increase score
                self._snake.grow()
                self._score += 10
                
                # Generate new food
                self._food.generate_food()
                
                # Increase speed slightly
                self._speed = max(50, self._speed - 2)
            
            # Check for game over conditions
            if self._collision.check_game_over(self._snake, self._food):
                self._game_over = True
                
            # Update last move time
            self._last_move_time = current_time
            
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            x, y = segment
            rect = pygame.Rect(
                x * self._cell_size,
                y * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
            
        # Draw the food
        food_x, food_y = self._food.position
        food_rect = pygame.Rect(
            food_x * self._cell_size,
            food_y * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset()
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed