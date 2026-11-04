"""
Game orchestration module for the Snake Game.

This module implements the main game loop and manages the overall game state,
including snake movement, food generation, and collision detection.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the integration of game components including the snake,
    food, and collision detection, and controls the main game loop.
    """
    
    def __init__(self, 
                 grid_width: int = 20, 
                 grid_height: int = 15,
                 cell_size: int = 30) -> None:
        """
        Initialize the Game with specified grid dimensions and cell size.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
            cell_size: The size of each cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
    @property
    def game_over(self) -> bool:
        """
        Get the current game over status.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles user input, updates game state,
        and renders the game display until the game ends.
        """
        # Initialize pygame display
        screen = pygame.display.set_mode(
            (self._grid_width * self._cell_size, 
             self._grid_height * self._cell_size)
        )
        pygame.display.set_caption("Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # Adjust for desired game speed
            
        pygame.display.flip()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pygame key constant representing the pressed key
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_walls(
                self._snake, self._grid_width, self._grid_height) or
            self._collision.check_collision_with_self(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_collision_with_food(self._snake, self._food):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Generate new food
            self._food.generate_food()
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Clear screen
        screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            x, y = segment
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (x * self._cell_size, y * self._cell_size, 
                 self._cell_size, self._cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.position
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_x * self._cell_size, food_y * self._cell_size, 
             self._cell_size, self._cell_size)
        )
        
        # Update display
        pygame.display.flip()