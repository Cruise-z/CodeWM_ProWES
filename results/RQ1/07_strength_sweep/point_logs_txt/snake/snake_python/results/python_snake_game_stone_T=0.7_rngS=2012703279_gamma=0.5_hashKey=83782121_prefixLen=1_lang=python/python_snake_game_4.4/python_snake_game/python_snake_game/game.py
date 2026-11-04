"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game loop and interactions.
    
    This class orchestrates the snake movement, food generation,
    and collision detection to create a complete game experience.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 20, fps: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            cell_size: Size of each grid cell in pixels
            fps: Frames per second for the game loop
        """
        # Store game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._fps = fps
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Initialize pygame display
        self._screen = None
        self._clock = None
        
        # Game state
        self._game_over = False
        self._score = 0

    def _initialize_display(self) -> None:
        """
        Initialize the pygame display window.
        """
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode(
            (self._grid_width * self._cell_size, 
             self._grid_height * self._cell_size)
        )
        self._clock = pygame.time.Clock()

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)
        
        # Check for boundary collision
        if self._collision.check_boundary_collision(self._snake):
            self._game_over = True
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        if not self._screen:
            return
            
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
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
            A string indicating the outcome of the game ('game_over' or 'quit')
        """
        # Initialize display
        self._initialize_display()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(self._fps)
            
            # Check for quit
            if self._game_over:
                running = False
                
        # Clean up
        pygame.display.quit()
        
        # Return appropriate status
        if self._game_over:
            return "game_over"
        else:
            return "quit"

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score