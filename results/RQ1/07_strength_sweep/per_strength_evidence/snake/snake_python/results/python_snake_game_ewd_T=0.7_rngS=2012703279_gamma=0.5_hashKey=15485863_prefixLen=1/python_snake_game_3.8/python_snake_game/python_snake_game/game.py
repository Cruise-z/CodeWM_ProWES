"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Manages the overall game state and execution."""
    
    def __init__(self, 
                 grid_width: int = 20,
                 grid_height: int = 15,
                 cell_size: int = 30,
                 initial_snake_position: Tuple[int, int] = (10, 7),
                 initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            cell_size: Size of each cell in pixels
            initial_snake_position: Starting position of the snake (x, y)
            initial_direction: Initial movement direction of the snake (dx, dy)
        """
        # Game configuration
        self._grid_width: int = grid_width
        self._grid_height: int = grid_height
        self._cell_size: int = cell_size
        
        # Create game objects
        self._snake: Snake = Snake(initial_snake_position, initial_direction)
        self._food: Food = Food(grid_width, grid_height)
        
        # Game state
        self._game_over: bool = False
        self._score: int = 0
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        renders the display, and manages game flow until termination.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen_width: int = self._grid_width * self._cell_size
        screen_height: int = self._grid_height * self._cell_size
        screen: pygame.Surface = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock: pygame.time.Clock = pygame.time.Clock()
        
        # Main game loop
        running: bool = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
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
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 frames per second
        
        # Clean up
        pygame.quit()
    
    def _update_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        
        This method moves the snake, checks for collisions, and handles
        food consumption and growth.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_results = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle game over conditions
        if collision_results["head_collision"] or collision_results["wall_collision"]:
            self._game_over = True
            return
        
        # Handle food collision
        if collision_results["food_collision"]:
            # Grow the snake
            self._snake.grow()
            
            # Generate new food
            self._food.generate_food()
            
            # Increase score
            self._score += 1
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            x, y = segment
            rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                              self._cell_size, self._cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw the food
        food_pos = self._food.get_position()
        x, y = food_pos
        rect = pygame.Rect(x * self._cell_size, y * self._cell_size, 
                          self._cell_size, self._cell_size)
        pygame.draw.rect(screen, (255, 0, 0), rect)
        
        # Update the display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is currently over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        This resets the snake position, food placement, score, and game over state.
        """
        # Reset game objects
        self._snake = Snake((10, 7), (1, 0))
        self._food = Food(self._grid_width, self._grid_height)
        
        # Reset game state
        self._game_over = False
        self._score = 0